package com.knowvault.service;
import com.knowvault.database.Database;
import com.knowvault.repository.JdbcDao;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.sql.SQLException;
import java.util.*;
public class FileService {
    private final Database db;private final long userId;
    public FileService(Database db,long userId){this.db=db;this.userId=userId;}
    public String exportCsv(String table) throws SQLException,IOException {
        List<Map<String,Object>> rows=new JdbcDao(db,table,userId).all("",table.equals("resources")||table.equals("notes")?"title":"created_at");
        StringWriter output=new StringWriter();try(BufferedWriter w=new BufferedWriter(output)){
            if(rows.isEmpty())return "";
            List<String> columns=new ArrayList<>(rows.getFirst().keySet());w.write(String.join(",",columns));w.newLine();
            for(Map<String,Object> row:rows){List<String> cells=new ArrayList<>();for(String col:columns)cells.add(quote(row.get(col)));w.write(String.join(",",cells));w.newLine();}
        }return output.toString();
    }
    public String exportTxt(String table) throws SQLException,IOException {
        StringWriter output=new StringWriter();try(BufferedWriter w=new BufferedWriter(output)){
            for(Map<String,Object> row:new JdbcDao(db,table,userId).all("","title")){w.write(String.valueOf(row.get("title")));w.newLine();w.write(String.valueOf(row.get(table.equals("notes")?"content":"description")));w.newLine();w.newLine();}
        }return output.toString();
    }
    public int importCsv(String table,String csv) throws SQLException,IOException {
        if(!Set.of("resources","notes").contains(table))throw new IllegalArgumentException("Import supports resources and notes");
        int count=0;try(BufferedReader r=new BufferedReader(new StringReader(csv))){
            String line=r.readLine();if(line==null)return 0;
            List<String> headers=parse(line);String row;
            while((row=r.readLine())!=null){List<String> values=parse(row);Map<String,Object> item=new LinkedHashMap<>();
                for(int i=0;i<Math.min(headers.size(),values.size());i++)if(Set.of("title","description","url","kind","content").contains(headers.get(i)))item.put(headers.get(i),values.get(i));
                if(table.equals("notes"))item.putIfAbsent("content","");else item.putIfAbsent("kind","article");
                new JdbcDao(db,table,userId).create(item);count++;
            }
        }return count;
    }
    private String quote(Object value){String s=value==null?"":String.valueOf(value);return "\""+s.replace("\"","\"\"")+"\"";}
    private List<String> parse(String line){List<String> fields=new ArrayList<>();StringBuilder b=new StringBuilder();boolean quoted=false;for(int i=0;i<line.length();i++){char c=line.charAt(i);if(c=='\"'){if(quoted&&i+1<line.length()&&line.charAt(i+1)=='\"'){b.append('"');i++;}else quoted=!quoted;}else if(c==','&&!quoted){fields.add(b.toString());b.setLength(0);}else b.append(c);}fields.add(b.toString());return fields;}
    public void saveReport(Path path,String text) throws IOException {try(FileWriter f=new FileWriter(path.toFile(),StandardCharsets.UTF_8);BufferedWriter w=new BufferedWriter(f)){w.write(text);}}
    public String readReport(Path path) throws IOException {StringBuilder b=new StringBuilder();try(FileReader f=new FileReader(path.toFile(),StandardCharsets.UTF_8);BufferedReader r=new BufferedReader(f)){String line;while((line=r.readLine())!=null)b.append(line).append('\n');}return b.toString();}
    public void copyFile(Path from,Path to) throws IOException {try(FileInputStream in=new FileInputStream(from.toFile());FileOutputStream out=new FileOutputStream(to.toFile())){in.transferTo(out);}}
}
