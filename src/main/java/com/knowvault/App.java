package com.knowvault;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.knowvault.database.Database;
import com.knowvault.exception.ValidationException;
import com.knowvault.repository.*;
import com.knowvault.service.*;
import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;

public class App {
    private final Database db;private final AuthService auth;private final Gson gson=new Gson();private HttpServer server;
    private final ExecutorService requests=Executors.newFixedThreadPool(12);
    private final ScheduledExecutorService reminders=Executors.newSingleThreadScheduledExecutor(r->{Thread t=new Thread(r,"deadline-reminders");t.setDaemon(true);return t;});
    public App(Database db){this.db=db;auth=new AuthService(db);}
    public static void main(String[] args) throws Exception {
        Database db=new Database();App app=new App(db);app.start();System.out.println("KnowVault running at http://localhost:"+db.port());
    }
    public void start() throws Exception {
        try(Connection ignored=db.connect()){ auth.prepareDemo(); }
        server=HttpServer.create(new InetSocketAddress("127.0.0.1",db.port()),0);server.createContext("/",this::handle);server.setExecutor(requests);server.start();
        reminders.scheduleAtFixedRate(()->{try(Connection c=db.connect();PreparedStatement p=c.prepareStatement("SELECT COUNT(*) FROM study_tasks WHERE completed=FALSE AND due_at BETWEEN ? AND ?")){LocalDateTime now=LocalDateTime.now();p.setTimestamp(1,Timestamp.valueOf(now));p.setTimestamp(2,Timestamp.valueOf(now.plusDays(1)));try(ResultSet r=p.executeQuery()){if(r.next()&&r.getInt(1)>0)System.out.println("Upcoming study deadlines: "+r.getInt(1));}}catch(SQLException e){System.err.println("Reminder check: "+e.getMessage());}},0,1,TimeUnit.HOURS);
        Runtime.getRuntime().addShutdownHook(new Thread(this::stop));
    }
    public void stop(){if(server!=null)server.stop(0);requests.shutdown();reminders.shutdownNow();}
    public int boundPort(){return server.getAddress().getPort();}
    private void handle(HttpExchange exchange) throws IOException {
        try {if(exchange.getRequestURI().getPath().startsWith("/api/")) api(exchange);else staticFile(exchange);}
        catch(ValidationException|IllegalArgumentException e){json(exchange,400,Map.of("error",e.getMessage()));}
        catch(SQLException e){json(exchange,500,Map.of("error","Database operation failed: "+e.getMessage()));}
        catch(Exception e){e.printStackTrace();json(exchange,500,Map.of("error","Unexpected server error"));}
        finally {exchange.close();}
    }
    private void staticFile(HttpExchange x) throws IOException {
        String path=x.getRequestURI().getPath();if(path.equals("/"))path="/index.html";
        if(!Set.of("/index.html","/styles.css","/editorial.css","/app.js","/vendor/three.module.js","/vendor/chart.umd.min.js","/vendor/lucide.min.js").contains(path)){bytes(x,404,"text/plain",new byte[0]);return;}
        try(InputStream in=App.class.getResourceAsStream("/web"+path)){
            if(in==null){bytes(x,404,"text/plain",new byte[0]);return;}
            String mime=path.endsWith("css")?"text/css":path.endsWith("js")?"text/javascript":"text/html";
            bytes(x,200,mime,in.readAllBytes());
        }
    }
    private void api(HttpExchange x) throws Exception {
        String method=x.getRequestMethod();String[] bits=x.getRequestURI().getPath().substring(5).split("/");String route=bits[0];
        if(route.equals("login")){Map<String,Object> v=body(x);String token=auth.login(str(v,"email"),str(v,"password"));if(token==null){json(x,401,Map.of("error","Incorrect email or password"));return;}json(x,200,Map.of("token",token,"name","Demo Student"));return;}
        String token=x.getRequestHeaders().getFirst("Authorization");Long user=auth.user(token==null?"":token.replace("Bearer ",""));if(user==null){json(x,401,Map.of("error","Please sign in"));return;}
        if(route.equals("logout")){auth.logout(token.replace("Bearer ",""));json(x,200,Map.of("ok",true));return;}
        if(route.equals("analytics")){json(x,200,new AnalyticsService(db,user).report());return;}
        if(route.equals("queue")){json(x,200,new StudyService(db,user).priorityQueue());return;}
        if(route.equals("lab")){if(bits.length<2)throw new ValidationException("Choose a lab");json(x,200,new LabService(db,user).run(bits[1]));return;}
        if(route.equals("export")){String table=bits.length>1?bits[1]:"";if(!Set.of("notes","resources").contains(table))throw new ValidationException("Choose notes or resources");String format=query(x,"format","csv");FileService f=new FileService(db,user);String text=format.equals("txt")?f.exportTxt(table):f.exportCsv(table);x.getResponseHeaders().set("Content-Disposition","attachment; filename=knowvault-"+table+"."+(format.equals("txt")?"txt":"csv"));bytes(x,200,"text/plain",text.getBytes(StandardCharsets.UTF_8));return;}
        if(route.equals("import")){String table=bits.length>1?bits[1]:"";int count=new FileService(db,user).importCsv(table,new String(x.getRequestBody().readAllBytes(),StandardCharsets.UTF_8));activity(user,"import",table,0,count+" records");json(x,200,Map.of("imported",count));return;}
        if(route.equals("quiz")){quiz(x,user);return;}
        if(!TableSpec.publicTables().contains(route)){json(x,404,Map.of("error","Unknown route"));return;}
        JdbcDao dao=new JdbcDao(db,route,user);long id=bits.length>1?Long.parseLong(bits[1]):0;
        switch(method){
            case "GET" -> {if(id>0){Map<String,Object> item=dao.find(id);if(item==null){json(x,404,Map.of("error","Not found"));return;}if(route.equals("resources")||route.equals("notes"))item.put("tags",dao.tags(id));json(x,200,item);}else {List<Map<String,Object>> rows=dao.all(query(x,"q",""),query(x,"sort",""));if(route.equals("resources")||route.equals("notes"))for(Map<String,Object> item:rows)item.put("tags",dao.tags(((Number)item.get("id")).longValue()));json(x,200,rows);} }
            case "POST" -> {Map<String,Object> values=body(x);if(route.equals("quiz_attempts"))throw new ValidationException("Use quiz submission");long created=dao.create(values);activity(user,"created",route,created,String.valueOf(values.getOrDefault("title",values.getOrDefault("question",""))));json(x,201,dao.find(created));}
            case "PUT" -> {if(id==0)throw new ValidationException("Missing ID");Map<String,Object> values=body(x);if(!dao.update(id,values)){json(x,404,Map.of("error","Not found"));return;}activity(user,"updated",route,id,"");json(x,200,dao.find(id));}
            case "DELETE" -> {if(id==0)throw new ValidationException("Missing ID");boolean ok=dao.delete(id);if(ok)activity(user,"deleted",route,id,"");json(x,ok?200:404,Map.of("ok",ok));}
            default -> json(x,405,Map.of("error","Method not allowed"));
        }
    }
    private void quiz(HttpExchange x,long user) throws Exception {
        if(!x.getRequestMethod().equals("POST"))throw new ValidationException("POST required");Map<String,Object> v=body(x);
        long questionId=((Number)v.get("question_id")).longValue();String chosen=str(v,"chosen_option").toUpperCase();
        if(!Set.of("A","B","C","D").contains(chosen))throw new ValidationException("Choose A, B, C or D");
        Map<String,Object> question=new JdbcDao(db,"quiz_questions",user).find(questionId);if(question==null)throw new ValidationException("Question not found");
        boolean correct=chosen.equals(String.valueOf(question.get("correct_option")));Map<String,Object> attempt=new HashMap<>();attempt.put("question_id",questionId);attempt.put("chosen_option",chosen);attempt.put("correct",correct);new JdbcDao(db,"quiz_attempts",user).create(attempt);activity(user,"quiz","quiz_questions",questionId,correct?"correct":"incorrect");json(x,200,Map.of("correct",correct,"answer",question.get("correct_option")));
    }
    private void activity(long user,String action,String type,long id,String detail){try{new JdbcDao(db,"activity_logs",user).create(Map.of("action",action,"item_type",type,"item_id",id,"detail",detail));}catch(Exception e){System.err.println("Activity log: "+e.getMessage());}}
    private String str(Map<String,Object> map,String key){Object o=map.get(key);return o==null?"":String.valueOf(o);}
    private Map<String,Object> body(HttpExchange x) throws IOException {try{Map<String,Object> data=gson.fromJson(new InputStreamReader(x.getRequestBody(),StandardCharsets.UTF_8),new TypeToken<Map<String,Object>>(){}.getType());if(data==null)throw new ValidationException("Request body is required");return data;}catch(ValidationException e){throw e;}catch(Exception e){throw new ValidationException("Invalid JSON");}}
    private String query(HttpExchange x,String key,String fallback){String raw=x.getRequestURI().getRawQuery();if(raw==null)return fallback;for(String part:raw.split("&")){String[] pair=part.split("=",2);if(pair[0].equals(key))return URLDecoder.decode(pair.length>1?pair[1]:"",StandardCharsets.UTF_8);}return fallback;}
    private void json(HttpExchange x,int code,Object value)throws IOException{bytes(x,code,"application/json",gson.toJson(value).getBytes(StandardCharsets.UTF_8));}
    private void bytes(HttpExchange x,int code,String type,byte[] data)throws IOException{x.getResponseHeaders().set("Content-Type",type+"; charset=utf-8");x.getResponseHeaders().set("Cache-Control","no-store");x.sendResponseHeaders(code,data.length);try(OutputStream out=x.getResponseBody()){out.write(data);}}
}
