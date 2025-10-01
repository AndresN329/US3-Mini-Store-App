package Controller;

import entity.Product;
import model.InventoryService;
import model.ProductModel;
import utils.InputRequester;
import utils.JOptionPaneUtils;

import javax.swing.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductController implements InventoryService {

    @Override
    public void addProduct() throws SQLException {
        ProductModel productModel = new ProductModel();

        Product product = new Product();

        product.setName(InputRequester.requestString("Enter product's name: "));
        product.setPrice(InputRequester.requestDouble("Enter product's price: ").orElse(0.0));
        product.setStock(InputRequester.requestInteger("Enter product's stock: "));

        productModel.create(product);

        JOptionPaneUtils.ShowMessage(product.toString());
    }

    @Override
    public void updateProduct() throws SQLException {
        ProductModel productModel = new ProductModel();
        String [] options = {"Update Name", "Update Price", "Update Stock", "Exit"};
        String opti = "";

        searchAll();
        int idProduct = InputRequester.requestInteger("Enter product's id you want to update");
        Product product = productModel.searchById(idProduct);
        if (product == null) {
            JOptionPaneUtils.ShowMessage("The product with id " + idProduct + " does not exist.");
            return;
        }

        do {
            opti = JOptionPaneUtils.InputOptionList("What parameter do you want to update in the product "  + product.getName() + "?", "Update Product", options);

            switch (opti) {
                case "Update Name" :
                    String newName = InputRequester.requestString("Current Name: " + product.getName() + "\nEnter the new name for the product ");
                    product.setName(newName);
                    boolean isNameUpdated = productModel.update(product);
                    if (isNameUpdated) {
                        JOptionPaneUtils.ShowMessage("The name was update to: " + newName);
                    } else  {
                        JOptionPaneUtils.ShowMessage("The product name could not be update");
                    }
                    break;

                case "Update Price":
                    double newPrice = InputRequester.requestDouble("Current price: " + product.getPrice() + "\nEnter the new price for the product: ").orElse(0.0);
                    product.setPrice(newPrice);
                    boolean isPriceUpdated = productModel.update(product);
                    if (isPriceUpdated) {
                        JOptionPaneUtils.ShowMessage("The new price was update to: " + newPrice);
                    } else {
                        JOptionPaneUtils.ShowMessage("The product price could not be update");
                    }
                    break;

                case "Update Stock":
                    int newStock = InputRequester.requestInteger("Current Stock: " + product.getStock() + "\nEnter the new stock for the product: ");
                    product.setStock(newStock);
                    boolean isStockUpdate = productModel.update(product);
                    if (isStockUpdate) {
                        JOptionPaneUtils.ShowMessage("The new stock was update to: " + newStock);
                    } else {
                        JOptionPaneUtils.ShowMessage("The product stock could not be update");
                    }
                    break;
                case "Exit":
                    //Just to avoid the defaul
                    break;

                default:
                    JOptionPaneUtils.ShowMessage("Invalid option, please enter a valid option.");
            }

        } while (!opti.equals("Exit"));
    }

    @Override
    public void deleteProduct() throws SQLException {
        ProductModel productModel = new ProductModel();

        searchAll();
        int idProduct = InputRequester.requestInteger("Enter product's id you want to delete: ");

        Product product = productModel.searchById(idProduct);
        if (product == null) {
            JOptionPaneUtils.ShowMessage("Product not found.");
        } else {
            int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want delete this product?");
            if (confirm == 0) productModel.delete(idProduct);
        }
    }


    @Override
    public void findByName() throws SQLException {
        ProductModel productModel = new ProductModel();
        String name = InputRequester.requestString("Enter the product name to search: ");

        List<Product> products = productModel.findByName(name);
        if (products.isEmpty()) {
            JOptionPaneUtils.ShowMessage("No products found with that name");
            return;
        }
        String[] columNames = {"Id", "Name", "Price", "Stock"};
        Object[][] data = new Object[products.size()][4];

        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            data[i][0] = product.getId();
            data[i][1] = product.getName();
            data[i][2] = product.getPrice();
            data[i][3] = product.getStock();
        }
        JOptionPaneUtils.showTable("Products named:" + name + " in DB", columNames, data);
    }

    @Override
    public void searchAll() throws SQLException {
        ProductModel productModel = new ProductModel();
        List<Product> products = productModel.findAll();

        if (products.isEmpty()) {
            JOptionPaneUtils.ShowMessage("The DB is empty.");
            return;
        }

        String[] columNames = {"Id", "Name", "Price", "Stock"};
        Object[][] data = new Object[products.size()][4];

        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            data[i][0] = product.getId();
            data[i][1] = product.getName();
            data[i][2] = product.getPrice();
            data[i][3] = product.getStock();
        }
        JOptionPaneUtils.showTable("Product's DB", columNames, data);
    }
}
