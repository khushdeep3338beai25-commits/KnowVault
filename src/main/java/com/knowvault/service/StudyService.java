package com.knowvault.service;
import com.knowvault.database.Database;
import com.knowvault.repository.JdbcDao;
import java.sql.SQLException;
import java.util.*;
public class StudyService {
    private final Database db;private final long userId;
    public StudyService(Database db,long userId){this.db=db;this.userId=userId;}
    public List<Map<String,Object>> priorityQueue() throws SQLException {
        PriorityQueue<Map<String,Object>> q=new PriorityQueue<>(Comparator.<Map<String,Object>>comparingInt(t->((Number)t.get("priority")).intValue()).reversed().thenComparing(t->String.valueOf(t.get("due_at"))));
        for(Map<String,Object> t:new JdbcDao(db,"study_tasks",userId).all("","due_at")) if(!Boolean.TRUE.equals(t.get("completed")) && !Integer.valueOf(1).equals(t.get("completed"))) q.add(t);
        List<Map<String,Object>> ordered=new ArrayList<>();while(!q.isEmpty())ordered.add(q.poll());return ordered;
    }
}
