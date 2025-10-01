import database.ConnectionFactory;
import ui.MainMenu;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        new MainMenu().start();
    }
}