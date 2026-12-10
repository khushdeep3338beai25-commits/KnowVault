package com.knowvault.database;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class Database {
    private final String url, user, password;
    private final int port;

    public Database() throws IOException {
        Properties p = new Properties();
        try (InputStream in = new FileInputStream("config.properties")) { p.load(in); }
        url = env("KNOWVAULT_DB_URL", p.getProperty("db.url"));
        user = env("KNOWVAULT_DB_USER", p.getProperty("db.user"));
        password = env("KNOWVAULT_DB_PASSWORD", p.getProperty("db.password"));
        port = Integer.parseInt(env("KNOWVAULT_PORT", p.getProperty("server.port", "8080")));
    }

    public Database(String url, String user, String password) { this.url=url; this.user=user; this.password=password; port=0; }
    private static String env(String name, String fallback) { return System.getenv().getOrDefault(name, fallback); }
    public Connection connect() throws SQLException { return DriverManager.getConnection(url, user, password); }
    public int port() { return port; }

    public String metadata() throws SQLException {
        try (Connection c=connect(); Statement s=c.createStatement(); ResultSet r=s.executeQuery("SELECT * FROM subjects WHERE 1=0")) {
            DatabaseMetaData db=c.getMetaData(); ResultSetMetaData columns=r.getMetaData();
            return db.getDatabaseProductName()+" "+db.getDatabaseProductVersion()+"; subjects columns: "+columns.getColumnCount();
        }
    }
}
