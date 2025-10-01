package model;

import database.ConnectionFactory;
import entity.Product;
import utils.JOptionPaneUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductModel implements Repository<Product> {


    @Override
    public void create(Product entity) throws SQLException {

        String sql = "INSERT INTO products (name, price, stock) VALUES (?,?,?)";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ) {
            stmt.setString(1, entity.getName());
            stmt.setDouble(2, entity.getPrice());
            stmt.setInt(3, entity.getStock());

            stmt.executeUpdate();

            ResultSet rest = stmt.getGeneratedKeys();

            while (rest.next()) {
                entity.setId(rest.getInt(1));
            }
            JOptionPaneUtils.ShowMessage("Product was successfully added");

        } catch (SQLException e) {
            // Aquí registras el error pero no decides qué hacer
            System.out.println("Error inserting the product: " + e.getMessage());
            throw e; // lo relanzas para que lo maneje otra capa
        }
    }


    @Override
    public Product searchById(int id) throws SQLException {
        Product product = null;

        String sql = "SELECT * FROM products WHERE id = ?";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setInt(1, id);
            ResultSet rest = stmt.executeQuery();

            if (rest.next()) {
                product = new Product();
                product.setId(rest.getInt("id"));
                product.setName(rest.getString("name"));
                product.setPrice(rest.getDouble("price"));
                product.setStock(rest.getInt("stock"));

            }
        } catch (SQLException e) {
            // Aquí registras el error pero no decides qué hacer
            System.out.println("Error finding the product: " + e.getMessage());
            throw e; // lo relanzas para que lo maneje otra capa
        }
        return product;
    }

    @Override
    public List<Product> findAll() throws SQLException {
        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            ResultSet rest = stmt.executeQuery();

            while (rest.next()) {
                Product product = new Product();
                product.setId(rest.getInt("id"));
                product.setName(rest.getString("name"));
                product.setPrice(rest.getDouble("price"));
                product.setStock(rest.getInt("stock"));
                products.add(product);
            }

        } catch (SQLException e) {
            System.out.println("Error display the products: " + e.getMessage());
            throw e; // lo relanzas para que lo maneje otra capa
        }
        return products;
    }


    @Override
    public boolean update(Product product) throws SQLException {
        boolean isUpdate = false;

        String sql = "UPDATE products SET name = ?, price = ?, stock = ? WHERE id = ?";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setString(1, product.getName());
            stmt.setDouble(2, product.getPrice());
            stmt.setInt(3, product.getStock());
            stmt.setInt(4, product.getId());

            int result = stmt.executeUpdate();

            if (result > 0) {
                JOptionPaneUtils.ShowMessage("The product " + product.getName() + " was update");
                isUpdate = true;
            } else {
                JOptionPaneUtils.ShowMessage("Product not found");
            }

        } catch (SQLException e) {
            System.out.println("Error update the product: " + e.getMessage());
            throw e; // lo relanzas para que lo maneje otra capa
        }
        return isUpdate;
    }

    @Override
    public void delete(int id) throws SQLException {
        Product product = new Product();
        boolean isDeleted = false;

        String sql = "DELETE FROM products WHERE id = ?";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setInt(1, id);
            int result = stmt.executeUpdate();

            if (result > 0) {
                JOptionPaneUtils.ShowMessage("The product " + product.getName() + " was removed from the DB");
                isDeleted = true;
            }
        } catch (SQLException e) {
            System.out.println("Error delete the product: " + e.getMessage());
            throw e; // lo relanzas para que lo maneje otra capa
        }
    }

    @Override
    public List<Product> findByName(String name) throws SQLException {
        List<Product> productList = new ArrayList<>();
        Product product = null;

        String sql = "SELECT * FROM products WHERE name LIKE ?";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)
        ) {
            stmt.setString(1, name);
            ResultSet rest = stmt.executeQuery();

            while (rest.next()) {
                product = new Product();
                product.setId(rest.getInt("id"));
                product.setName(rest.getString("name"));
                product.setPrice(rest.getDouble("price"));
                product.setStock(rest.getInt("stock"));
                productList.add(product);
            }

            } catch(SQLException e){
            System.out.println("Error delete the product: " + e.getMessage());
            throw e; // lo relanzas para que lo maneje otra capa

        }
        return productList;
    }
}
