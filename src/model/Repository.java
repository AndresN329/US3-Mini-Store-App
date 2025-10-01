package model;

import entity.Product;

import java.sql.SQLException;
import java.util.List;

public interface Repository<T> {

    void create(T entity) throws SQLException;

    T searchById(int id) throws SQLException;

    List<T> findAll() throws SQLException;

    boolean update(T t) throws SQLException;

    void delete(int id) throws SQLException;

    List<T> findByName(String name) throws SQLException;
}
