package wallet.database;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DatabaseConnection {
	private static final String URL =
            "jdbc:mysql://localhost:3306/wallet_db";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "admin";

    public static Connection getConnection() {

        try {

            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

        } catch (SQLException e) {

            System.out.println(
                    "Verbindung zur Datenbank fehlgeschlagen."
            );

            System.out.println(e.getMessage());

            return null;
        }
    }

}
