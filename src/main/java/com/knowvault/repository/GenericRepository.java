package com.knowvault.repository;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
public interface GenericRepository<T> {
    List<T> all(String query, String sort) throws SQLException;
    T find(long id) throws SQLException;
    long create(Map<String,Object> values) throws SQLException;
    boolean update(long id, Map<String,Object> values) throws SQLException;
    boolean delete(long id) throws SQLException;
}
