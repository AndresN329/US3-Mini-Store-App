package model;

import java.sql.SQLException;

public interface InventoryService {

    void addProduct() throws SQLException;

    void updateProduct() throws SQLException;

    void deleteProduct() throws SQLException;

    void findByName() throws SQLException; //

    void searchAll() throws SQLException;

}
