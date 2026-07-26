package wallet.database;

import java.sql.Connection;
import java.util.Properties;
import java.io.InputStream;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
	static Properties properties = new Properties();
	static {
		try(InputStream input = DatabaseConnection.class.getClassLoader().getResourceAsStream("db.properties");) {
			properties.load(input);
		} catch (Exception e) {
			System.out.println("Failed to load db.properties — did you create it from db.properties.example?");
			System.exit(0);
		}
	}
	// Adresse der Datenbank: lokaler MySQL-Server, Port 3306, Datenbankname
	// "wallet_db"
	private static final String URL = properties.getProperty("db.url");
	// Benutzername für den Login in MySQL
	private static final String USER = properties.getProperty("db.user");
	// Passwort für den Login in MySQL
	private static final String PASSWORD = properties.getProperty("db.password");

	// Stellt eine Verbindung zur Datenbank her und gibt sie zurück
	public static Connection getConnection() {
		try {
			// Verbindung mit URL, Benutzername und Passwort aufbauen
			return DriverManager.getConnection(URL, USER, PASSWORD);
		} catch (SQLException e) {
			// falls die Verbindung fehlschlägt (z.B. falsches Passwort, Server nicht
			// erreichbar):
			// Fehlermeldung ausgeben
			System.out.println("Verbindung zur Datenbank fehlgeschlagen.");
			System.out.println(e.getMessage());
			// null zurückgeben, da keine gültige Verbindung existiert
			return null;
		}
	}
}