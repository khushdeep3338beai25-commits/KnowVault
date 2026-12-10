package com.knowvault;

import com.knowvault.database.Database;
import com.knowvault.repository.JdbcDao;
import com.knowvault.service.*;
import org.junit.jupiter.api.*;
import java.nio.file.*;
import java.net.URI;
import java.net.http.*;
import java.sql.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class KnowVaultTest {
    private Database db;
    @BeforeEach void setup() throws Exception {
        db=new Database("jdbc:h2:mem:kv"+UUID.randomUUID()+";MODE=MySQL;DB_CLOSE_DELAY=-1","sa","");
        try(Connection c=db.connect();Statement s=c.createStatement()){
            s.execute("CREATE TABLE users(id BIGINT AUTO_INCREMENT PRIMARY KEY,email VARCHAR(200),password_hash VARCHAR(200))");
            s.execute("INSERT INTO users(id,email,password_hash) VALUES (1,'demo@knowvault.local','DEMO_PASSWORD_SET_BY_APP')");
            s.execute("CREATE TABLE subjects(id BIGINT AUTO_INCREMENT PRIMARY KEY,user_id BIGINT NOT NULL,name VARCHAR(120),color VARCHAR(20),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            s.execute("CREATE TABLE resources(id BIGINT AUTO_INCREMENT PRIMARY KEY,user_id BIGINT NOT NULL,subject_id BIGINT,collection_id BIGINT,category_id BIGINT,title VARCHAR(200),description TEXT,url VARCHAR(2000),kind VARCHAR(30),favorite BOOLEAN DEFAULT FALSE,progress INT DEFAULT 0,created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            s.execute("CREATE TABLE notes(id BIGINT AUTO_INCREMENT PRIMARY KEY,user_id BIGINT NOT NULL,subject_id BIGINT,category_id BIGINT,title VARCHAR(200),content TEXT,pinned BOOLEAN DEFAULT FALSE,created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            s.execute("CREATE TABLE study_tasks(id BIGINT AUTO_INCREMENT PRIMARY KEY,user_id BIGINT NOT NULL,subject_id BIGINT,title VARCHAR(200),details TEXT,priority INT DEFAULT 2,due_at TIMESTAMP,completed BOOLEAN DEFAULT FALSE,completed_at TIMESTAMP,created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            s.execute("CREATE TABLE tags(id BIGINT AUTO_INCREMENT PRIMARY KEY,user_id BIGINT NOT NULL,name VARCHAR(60),UNIQUE(user_id,name))");
            s.execute("CREATE TABLE resource_tags(resource_id BIGINT,tag_id BIGINT,PRIMARY KEY(resource_id,tag_id))");
            s.execute("CREATE TABLE note_tags(note_id BIGINT,tag_id BIGINT,PRIMARY KEY(note_id,tag_id))");
            s.execute("CREATE TABLE activity_logs(id BIGINT AUTO_INCREMENT PRIMARY KEY,user_id BIGINT NOT NULL,action VARCHAR(50),item_type VARCHAR(50),item_id BIGINT,detail VARCHAR(255),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            s.execute("CREATE TABLE quiz_attempts(id BIGINT AUTO_INCREMENT PRIMARY KEY,user_id BIGINT NOT NULL,question_id BIGINT,chosen_option CHAR(1),correct BOOLEAN,attempted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
        }
    }
    @Test void crudSearchSortingAndTags() throws Exception {
        JdbcDao dao=new JdbcDao(db,"resources",1);long id=dao.create(Map.of("title","Java streams","description","Filter and map","kind","article","progress",50,"tags",List.of("java","exam","java")));
        assertEquals("Java streams",dao.find(id).get("title"));assertEquals(List.of("exam","java"),dao.tags(id));assertEquals(1,dao.all("exam","title").size());
        assertTrue(dao.update(id,Map.of("title","Stream API","progress",80,"tags",List.of("streams"))));assertEquals(80,((Number)dao.find(id).get("progress")).intValue());assertEquals(List.of("streams"),dao.tags(id));
        assertEquals(1,dao.all("Stream","title").size());assertTrue(dao.delete(id));assertNull(dao.find(id));
    }
    @Test void notesTasksAnalyticsAndFiles() throws Exception {
        JdbcDao notes=new JdbcDao(db,"notes",1);notes.create(Map.of("title","Prepared statements","content","Bind values safely"));
        JdbcDao resources=new JdbcDao(db,"resources",1);resources.create(Map.of("title","JDBC guide","description","SQL","kind","article","progress",70));
        JdbcDao tasks=new JdbcDao(db,"study_tasks",1);tasks.create(Map.of("title","Low","priority",1));tasks.create(Map.of("title","High","priority",3));
        assertEquals("High",new StudyService(db,1).priorityQueue().getFirst().get("title"));
        Map<String,Object> stats=new AnalyticsService(db,1).report();assertEquals(1,stats.get("resources"));assertEquals(1,stats.get("notes"));assertEquals(2L,stats.get("pendingTasks"));
        FileService files=new FileService(db,1);String csv=files.exportCsv("resources");assertTrue(csv.contains("JDBC guide"));assertTrue(files.exportTxt("notes").contains("Bind values safely"));
        assertEquals(1,files.importCsv("notes","title,content\nImported,Hello\n"));assertEquals(2,notes.all("","title").size());
        Path file=Files.createTempFile("knowvault-test",".txt"),copy=Files.createTempFile("knowvault-copy",".txt");try{files.saveReport(file,"hello");assertEquals("hello\n",files.readReport(file));files.copyFile(file,copy);assertEquals("hello",Files.readString(copy));}finally{Files.deleteIfExists(file);Files.deleteIfExists(copy);}
    }
    @Test void concurrencyLabAndAuthentication() throws Exception {
        LabService lab=new LabService(db,1);assertEquals(1000,((Map<?,?>)lab.run("sync")).get("actual"));assertEquals(List.of(1,2,3,4,5),((Map<?,?>)lab.run("producer")).get("consumed"));
        assertEquals(List.of(1,4,9,16,25),((Map<?,?>)lab.run("executor")).get("squares"));assertNotNull(lab.run("threads"));
        AuthService auth=new AuthService(db);auth.prepareDemo();String token=auth.login("demo@knowvault.local","KnowVault@123");assertNotNull(token);assertEquals(1L,auth.user(token));auth.logout(token);assertNull(auth.user(token));
    }
    @Test void httpLoginCrudAndStaticAssets() throws Exception {
        App app=new App(db);app.start();try {
            HttpClient client=HttpClient.newHttpClient();String base="http://localhost:"+app.boundPort();
            HttpResponse<String> home=client.send(HttpRequest.newBuilder(URI.create(base+"/")).GET().build(),HttpResponse.BodyHandlers.ofString());assertEquals(200,home.statusCode());assertTrue(home.body().contains("KnowVault"));assertTrue(home.body().contains("href=\"editorial.css\""));assertTrue(home.body().contains("id=\"file-preview\""));
            HttpResponse<String> style=client.send(HttpRequest.newBuilder(URI.create(base+"/editorial.css")).GET().build(),HttpResponse.BodyHandlers.ofString());assertEquals(200,style.statusCode());assertTrue(style.body().contains(".file-preview"));
            HttpResponse<String> asset=client.send(HttpRequest.newBuilder(URI.create(base+"/vendor/three.module.js")).GET().build(),HttpResponse.BodyHandlers.ofString());assertEquals(200,asset.statusCode());assertTrue(asset.body().contains("WebGLRenderer"));
            HttpResponse<String> login=client.send(HttpRequest.newBuilder(URI.create(base+"/api/login")).header("Content-Type","application/json").POST(HttpRequest.BodyPublishers.ofString("{\"email\":\"demo@knowvault.local\",\"password\":\"KnowVault@123\"}")).build(),HttpResponse.BodyHandlers.ofString());assertEquals(200,login.statusCode());
            String token=new com.google.gson.JsonParser().parse(login.body()).getAsJsonObject().get("token").getAsString();
            HttpResponse<String> created=client.send(HttpRequest.newBuilder(URI.create(base+"/api/notes")).header("Authorization","Bearer "+token).header("Content-Type","application/json").POST(HttpRequest.BodyPublishers.ofString("{\"title\":\"HTTP note\",\"content\":\"Working endpoint\"}")).build(),HttpResponse.BodyHandlers.ofString());assertEquals(201,created.statusCode());assertTrue(created.body().contains("HTTP note"));
            HttpResponse<String> search=client.send(HttpRequest.newBuilder(URI.create(base+"/api/notes?q=HTTP")).header("Authorization","Bearer "+token).GET().build(),HttpResponse.BodyHandlers.ofString());assertEquals(200,search.statusCode());assertTrue(search.body().contains("HTTP note"));
        }finally{app.stop();}
    }
}
