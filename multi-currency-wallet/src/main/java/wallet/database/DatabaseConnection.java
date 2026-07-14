package wallet.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
	// Adresse der Datenbank: lokaler MySQL-Server, Port 3306, Datenbankname
	// "wallet_db"
	private static final String URL = "jdbc:mysql://localhost:3306/wallet_db";
	// Benutzername für den Login in MySQL
	private static final String USER = "root";
	// Passwort für den Login in MySQL
	private static final String PASSWORD = "admin";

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