package com.knowvault.service;

import com.knowvault.database.Database;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class AuthService {
    private final Database db; private final Map<String,Long> sessions=new ConcurrentHashMap<>();
    public AuthService(Database db) { this.db=db; }
    private String hash(String password) {
        try { byte[] digest=MessageDigest.getInstance("SHA-256").digest(password.getBytes(StandardCharsets.UTF_8)); return HexFormat.of().formatHex(digest); }
        catch(Exception e){throw new IllegalStateException(e);}
    }
    public void prepareDemo() throws SQLException {
        try(Connection c=db.connect();PreparedStatement p=c.prepareStatement("UPDATE users SET password_hash=? WHERE email=? AND password_hash=?")) {
            p.setString(1,hash("KnowVault@123"));p.setString(2,"demo@knowvault.local");p.setString(3,"DEMO_PASSWORD_SET_BY_APP");p.executeUpdate();
        }
    }
    public String login(String email,String password) throws SQLException {
        try(Connection c=db.connect();PreparedStatement p=c.prepareStatement("SELECT id,password_hash FROM users WHERE email=?")) {
            p.setString(1,email);try(ResultSet r=p.executeQuery()) {
                if(!r.next() || !MessageDigest.isEqual(r.getString(2).getBytes(StandardCharsets.UTF_8),hash(password).getBytes(StandardCharsets.UTF_8))) return null;
                String token=UUID.randomUUID().toString();sessions.put(token,r.getLong(1));return token;
            }
        }
    }
    public Long user(String token) { return sessions.get(token); }
    public void logout(String token) { sessions.remove(token); }
}
