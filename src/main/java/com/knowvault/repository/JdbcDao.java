package com.knowvault.repository;

import com.knowvault.database.Database;
import com.knowvault.exception.ValidationException;
import java.sql.*;
import java.util.*;
import java.util.stream.Collectors;

public class JdbcDao implements GenericRepository<Map<String,Object>> {
    private final Database db; private final TableSpec spec; private final long userId;
    public JdbcDao(Database db, String table, long userId) {
        this.db=db; this.spec=TableSpec.of(table); this.userId=userId;
        if (spec==null) throw new ValidationException("Unknown table");
    }
    private Map<String,Object> row(ResultSet rs) throws SQLException {
        Map<String,Object> item=new LinkedHashMap<>(); ResultSetMetaData m=rs.getMetaData();
        for (int i=1;i<=m.getColumnCount();i++) {Object value=rs.getObject(i);if(value instanceof java.time.temporal.TemporalAccessor || value instanceof java.util.Date)value=String.valueOf(value);item.put(m.getColumnLabel(i).toLowerCase(Locale.ROOT),value);}
        return item;
    }
    public List<Map<String,Object>> all(String query,String sort) throws SQLException {
        StringBuilder sql=new StringBuilder("SELECT * FROM ").append(spec.table()).append(" WHERE user_id=?");
        List<String> cols=Arrays.asList(spec.searchColumns().split(","));
        if (query!=null && !query.isBlank()) {
            sql.append(" AND (").append(cols.stream().map(c->c+" LIKE ?").collect(Collectors.joining(" OR ")));
            if (spec.table().equals("resources") || spec.table().equals("notes")) {
                String join=spec.table().equals("resources")?"resource_tags":"note_tags";
                String fk=spec.table().equals("resources")?"resource_id":"note_id";
                sql.append(" OR id IN (SELECT ").append(fk).append(" FROM ").append(join).append(" jt JOIN tags t ON t.id=jt.tag_id WHERE t.name LIKE ?)");
            }
            sql.append(')');
        }
        String order=spec.sorts().contains(sort)?sort:(spec.sorts().contains("updated_at")?"updated_at":spec.sorts().contains("created_at")?"created_at":spec.sorts().iterator().next());
        sql.append(" ORDER BY ").append(order).append(order.equals("title")||order.equals("name")||order.equals("question")?" ASC":" DESC");
        try (Connection c=db.connect(); PreparedStatement p=c.prepareStatement(sql.toString())) {
            int n=1; p.setLong(n++,userId);
            if (query!=null && !query.isBlank()) { for (int i=0;i<cols.size();i++) p.setString(n++,"%"+query+"%"); if (spec.table().equals("resources")||spec.table().equals("notes")) p.setString(n++,"%"+query+"%"); }
            try (ResultSet rs=p.executeQuery()) { List<Map<String,Object>> out=new ArrayList<>(); while(rs.next()) out.add(row(rs)); return out; }
        }
    }
    public Map<String,Object> find(long id) throws SQLException {
        try (Connection c=db.connect(); PreparedStatement p=c.prepareStatement("SELECT * FROM "+spec.table()+" WHERE id=? AND user_id=?")) {
            p.setLong(1,id);p.setLong(2,userId);try(ResultSet r=p.executeQuery()) { return r.next()?row(r):null; }
        }
    }
    private Map<String,Object> validated(Map<String,Object> values,boolean create) {
        Map<String,Object> clean=new LinkedHashMap<>();
        for (var e:values.entrySet()) {
            if (e.getKey().equals("tags")) continue;
            if (!spec.fields().contains(e.getKey())) throw new ValidationException("Invalid field: "+e.getKey());
            Object v=e.getValue();
            if (v instanceof String s) { v=s.trim(); if ((e.getKey().equals("due_at")||e.getKey().equals("completed_at")) && !s.isBlank()) v=s.replace('T',' '); if (s.isBlank() && e.getKey().endsWith("_id")) v=null; }
            clean.put(e.getKey(),v);
        }
        if (create) for (String key:spec.required()) if (clean.get(key)==null || clean.get(key).toString().isBlank()) throw new ValidationException("Required: "+key);
        if (clean.containsKey("progress") && (number(clean.get("progress"))<0 || number(clean.get("progress"))>100)) throw new ValidationException("Progress must be 0–100");
        if (clean.containsKey("priority") && (number(clean.get("priority"))<1 || number(clean.get("priority"))>3)) throw new ValidationException("Priority must be 1–3");
        if (clean.containsKey("correct_option") && !Set.of("A","B","C","D").contains(String.valueOf(clean.get("correct_option")).toUpperCase())) throw new ValidationException("Correct answer must be A, B, C or D");
        if (clean.containsKey("title") && clean.get("title").toString().length()>200) throw new ValidationException("Title is too long");
        return clean;
    }
    private int number(Object value) { try { return Integer.parseInt(String.valueOf(value).replace(".0","")); } catch(Exception e) { throw new ValidationException("A number is required"); } }
    private long write(Connection c, Map<String,Object> values) throws SQLException {
        String fields=String.join(",",values.keySet()); String marks=String.join(",",Collections.nCopies(values.size(),"?"));
        try(PreparedStatement p=c.prepareStatement("INSERT INTO "+spec.table()+" (user_id,"+fields+") VALUES (? ,"+marks+")",Statement.RETURN_GENERATED_KEYS)) {
            p.setLong(1,userId); int n=2;for(Object v:values.values()) p.setObject(n++,v);
            p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){ if(r.next()) return r.getLong(1); }
        }
        throw new SQLException("Insert returned no ID");
    }
    public long create(Map<String,Object> values) throws SQLException {
        Map<String,Object> clean=validated(values,true);
        try(Connection c=db.connect()) { c.setAutoCommit(false); try { long id=write(c,clean); setTags(c,id,values.get("tags")); c.commit(); return id; } catch(Exception e) { c.rollback(); if(e instanceof SQLException se) throw se; throw e; } finally { c.setAutoCommit(true); } }
    }
    public boolean update(long id,Map<String,Object> values) throws SQLException {
        Map<String,Object> clean=validated(values,false);
        try(Connection c=db.connect()) { c.setAutoCommit(false); try {
            int count=0;
            if(!clean.isEmpty()) { String sets=clean.keySet().stream().map(k->k+"=?").collect(Collectors.joining(",")); try(PreparedStatement p=c.prepareStatement("UPDATE "+spec.table()+" SET "+sets+" WHERE id=? AND user_id=?")) { int n=1;for(Object v:clean.values()) p.setObject(n++,v);p.setLong(n++,id);p.setLong(n,userId); count=p.executeUpdate(); } }
            else count=find(id)==null?0:1;
            if(count>0 && values.containsKey("tags")) setTags(c,id,values.get("tags"));
            c.commit();return count>0;
        } catch(Exception e) { c.rollback(); if(e instanceof SQLException se) throw se; throw e; } finally { c.setAutoCommit(true); } }
    }
    public boolean delete(long id) throws SQLException {
        try(Connection c=db.connect();PreparedStatement p=c.prepareStatement("DELETE FROM "+spec.table()+" WHERE id=? AND user_id=?")) { p.setLong(1,id);p.setLong(2,userId);return p.executeUpdate()>0; }
    }
    private void setTags(Connection c,long id,Object raw) throws SQLException {
        if (!spec.table().equals("resources") && !spec.table().equals("notes")) return;
        if(raw==null) return;
        String link=spec.table().equals("resources")?"resource_tags":"note_tags";
        String fk=spec.table().equals("resources")?"resource_id":"note_id";
        try(PreparedStatement p=c.prepareStatement("DELETE FROM "+link+" WHERE "+fk+"=?")){p.setLong(1,id);p.executeUpdate();}
        Set<String> names=new LinkedHashSet<>();
        if(raw instanceof Collection<?> list) for(Object item:list) { String name=String.valueOf(item).trim().toLowerCase(); if(!name.isEmpty() && name.length()<=60) names.add(name); }
        for(String name:names) {
            long tagId;
            try(PreparedStatement p=c.prepareStatement("INSERT INTO tags(user_id,name) VALUES (?,?) ON DUPLICATE KEY UPDATE id=LAST_INSERT_ID(id)",Statement.RETURN_GENERATED_KEYS)) { p.setLong(1,userId);p.setString(2,name);p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){tagId=r.next()?r.getLong(1):0;} }
            if(tagId==0) try(PreparedStatement p=c.prepareStatement("SELECT id FROM tags WHERE user_id=? AND name=?")) {p.setLong(1,userId);p.setString(2,name);try(ResultSet r=p.executeQuery()){r.next();tagId=r.getLong(1);}}
            try(PreparedStatement p=c.prepareStatement("INSERT INTO "+link+"("+fk+",tag_id) VALUES (?,?)")){p.setLong(1,id);p.setLong(2,tagId);p.executeUpdate();}
        }
    }
    public List<String> tags(long id) throws SQLException {
        if(!spec.table().equals("resources")&&!spec.table().equals("notes")) return List.of();
        String link=spec.table().equals("resources")?"resource_tags":"note_tags";String fk=spec.table().equals("resources")?"resource_id":"note_id";
        try(Connection c=db.connect();PreparedStatement p=c.prepareStatement("SELECT t.name FROM tags t JOIN "+link+" jt ON jt.tag_id=t.id WHERE jt."+fk+"=? AND t.user_id=? ORDER BY t.name")) {p.setLong(1,id);p.setLong(2,userId);try(ResultSet r=p.executeQuery()){List<String> out=new ArrayList<>();while(r.next())out.add(r.getString(1));return out;}}
    }
}
