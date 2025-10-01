package ui;

import Controller.ProductController;
import utils.JOptionPaneUtils;

import javax.swing.*;
import java.sql.SQLException;

public class MainMenu {

    public void start() throws SQLException {
        ProductController productController = new ProductController();
        String option;
        do {
            option = JOptionPane.showInputDialog("""
                    ---------- Menu ----------
                      1. Create Product
                      2. List All Products
                      3. Update Product
                      4. Delete Product
                      5. Search by name
                      6. Exit
                    """);

            switch (option) {
                case "1":
                    productController.addProduct();
                    break;

                case "2":
                    productController.searchAll();
                    break;

                case "3":
                    productController.updateProduct();
                    break;

                case "4":
                    productController.deleteProduct();
                    break;
                case "5":
                    productController.findByName();
                    break;

                case "6":
                    JOptionPaneUtils.ShowMessage("Thanks for used the program :)");
                    break;

                default:
                    JOptionPaneUtils.ShowMessage("Invalid option, please enter a valid option.");
            }
        } while (!option.equals("6"));
    }
}
