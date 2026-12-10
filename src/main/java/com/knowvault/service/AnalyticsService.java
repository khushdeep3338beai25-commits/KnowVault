package com.knowvault.service;

import com.knowvault.database.Database;
import com.knowvault.repository.JdbcDao;
import java.sql.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class AnalyticsService {
    private final Database db; private final long userId;
    public AnalyticsService(Database db,long userId){this.db=db;this.userId=userId;}
    public Map<String,Object> report() throws SQLException {
        List<Map<String,Object>> resources=new JdbcDao(db,"resources",userId).all("","updated_at");
        List<Map<String,Object>> notes=new JdbcDao(db,"notes",userId).all("","updated_at");
        List<Map<String,Object>> tasks=new JdbcDao(db,"study_tasks",userId).all("","due_at");
        List<Map<String,Object>> subjects=new JdbcDao(db,"subjects",userId).all("","name");
        List<Map<String,Object>> attempts=new JdbcDao(db,"quiz_attempts",userId).all("","attempted_at");
        Function<Map<String,Object>,Double> progress=r->((Number)r.get("progress")).doubleValue();
        Predicate<Map<String,Object>> done=t->Boolean.TRUE.equals(t.get("completed")) || Integer.valueOf(1).equals(t.get("completed"));
        Supplier<Map<String,Object>> result=LinkedHashMap::new;
        Map<String,Object> out=result.get();
        out.put("resources",resources.size());out.put("notes",notes.size());out.put("subjects",subjects.size());
        out.put("completedTasks",tasks.stream().filter(done).count());out.put("pendingTasks",tasks.stream().filter(done.negate()).count());
        long correct=attempts.stream().filter(doneAttempt->Boolean.TRUE.equals(doneAttempt.get("correct"))||Integer.valueOf(1).equals(doneAttempt.get("correct"))).count();
        out.put("quizAttempts",attempts.size());out.put("quizCorrect",correct);out.put("quizAccuracy",attempts.isEmpty()?0:Math.round(100.0*correct/attempts.size()));
        out.put("averageProgress",resources.stream().mapToDouble(progress::apply).average().orElse(0));
        out.put("progressSummary",resources.stream().collect(Collectors.summarizingDouble(progress::apply)).toString());
        out.put("byKind",resources.stream().collect(Collectors.groupingBy(r->String.valueOf(r.get("kind")),LinkedHashMap::new,Collectors.counting())));
        out.put("taskStatus",tasks.stream().collect(Collectors.partitioningBy(done,Collectors.counting())));
        out.put("recentResources",resources.stream().sorted(Comparator.comparing(r->String.valueOf(r.get("updated_at")),Comparator.reverseOrder())).limit(4).toList());
        out.put("upcoming",tasks.stream().filter(done.negate()).filter(t->t.get("due_at")!=null).sorted(Comparator.comparing(t->String.valueOf(t.get("due_at")))).limit(5).toList());
        out.put("weekly",weekly());out.put("activity",activity());out.put("activityHeatmap",activityHeatmap());
        return out;
    }
    public List<Map<String,Object>> activity() throws SQLException { return new JdbcDao(db,"activity_logs",userId).all("","created_at").stream().limit(8).toList(); }
    public Map<String,Long> weekly() throws SQLException {
        Map<String,Long> days=new LinkedHashMap<>();
        for(int i=6;i>=0;i--) days.put(java.time.LocalDate.now().minusDays(i).toString(),0L);
        try(Connection c=db.connect();PreparedStatement p=c.prepareStatement("SELECT DATE(created_at) d, COUNT(*) n FROM activity_logs WHERE user_id=? AND created_at>=? GROUP BY DATE(created_at)")) {
            p.setLong(1,userId);p.setTimestamp(2,Timestamp.valueOf(java.time.LocalDate.now().minusDays(6).atStartOfDay()));try(ResultSet r=p.executeQuery()){while(r.next())days.put(r.getString(1),r.getLong(2));}
        }
        return days;
    }
    public Map<String,Object> streamLab() throws SQLException {
        List<Map<String,Object>> all=new JdbcDao(db,"resources",userId).all("","title");
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("filteredTitles",all.stream().filter(r->((Number)r.get("progress")).intValue()>=50).map(r->r.get("title")).distinct().sorted().skip(0).limit(10).toList());
        out.put("count",all.stream().count());out.put("minProgress",all.stream().mapToInt(r->((Number)r.get("progress")).intValue()).min().orElse(0));
        out.put("maxProgress",all.stream().mapToInt(r->((Number)r.get("progress")).intValue()).max().orElse(0));
        out.put("totalProgress",all.stream().mapToInt(r->((Number)r.get("progress")).intValue()).reduce(0,Integer::sum));
        out.put("first",all.stream().findFirst().map(r->r.get("title")).orElse("No resources"));
        return out;
    }
    public int[][] activityHeatmap() throws SQLException {
        int[][] grid=new int[7][2]; // day of week × created/other action
        Consumer<Map<String,Object>> count=row->{Object raw=row.get("created_at");if(raw!=null){int day=java.time.LocalDate.parse(String.valueOf(raw).substring(0,10)).getDayOfWeek().getValue()-1;int kind="created".equals(row.get("action"))?0:1;grid[day][kind]++;}};
        new JdbcDao(db,"activity_logs",userId).all("","created_at").forEach(count);
        return grid;
    }
}
