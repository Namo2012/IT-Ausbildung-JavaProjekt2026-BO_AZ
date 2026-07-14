package wallet.repository;

import java.util.ArrayList;
import java.util.List;
import wallet.model.User;
import wallet.model.Wallet;
import wallet.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class UserRepository {

	// Speichert einen neuen Benutzer in der Tabelle "users"
	public void addUser(User user) {
		// Verbindung zur Datenbank holen
		Connection connection = DatabaseConnection.getConnection();

		// SQL-Befehl zusammenbauen: fügt eine neue Zeile mit id und name ein
		String sql = "INSERT INTO users (id, name) VALUES (" + user.getId() + ", '" + user.getName() + "')";

		try {
			// Statement erstellen, um den SQL-Befehl auszuführen
			Statement statement = connection.createStatement();
			// SQL-Befehl ausführen (verändert Daten, deshalb executeUpdate)
			statement.executeUpdate(sql);
			System.out.println("Benutzer gespeichert.");
		} catch (Exception e) {
			// falls ein Fehler auftritt (z.B. doppelte id, Syntaxfehler): Fehlermeldung
			// ausgeben
			System.out.println("Benutzer konnte nicht gespeichert werden.");
			System.out.println(e.getMessage());
		}
	}

	// Lädt alle Benutzer (inkl. ihrer Wallet-Id) aus der Datenbank
	public List<User> getUsers() {
		// leere Liste erstellen, in die später alle Benutzer eingefügt werden
		List<User> users = new ArrayList<>();

		// Verbindung zur Datenbank holen
		Connection connection = DatabaseConnection.getConnection();

		// SQL-Befehl: verknüpft users und wallets über user_id,
		// damit man Name UND zugehörige WalletId in einer Abfrage bekommt
		// (LEFT JOIN, damit auch User ohne Wallet angezeigt werden, falls vorhanden)
		String sql = "SELECT users.id AS user_id, users.name AS user_name, wallets.id AS wallet_id "
				+ "FROM users LEFT JOIN wallets ON wallets.user_id = users.id";

		try {
			// Statement erstellen, um den SQL-Befehl auszuführen
			Statement statement = connection.createStatement();
			// SQL-Befehl ausführen (liest Daten, deshalb executeQuery) und Ergebnis
			// speichern
			ResultSet resultSet = statement.executeQuery(sql);

			// durch jede Zeile des Ergebnisses gehen, solange es weitere Zeilen gibt
			while (resultSet.next()) {
				// Wert der Spalte "user_id" aus der aktuellen Zeile lesen
				int id = resultSet.getInt("user_id");
				// Wert der Spalte "user_name" aus der aktuellen Zeile lesen
				String name = resultSet.getString("user_name");
				// Wert der Spalte "wallet_id" aus der aktuellen Zeile lesen
				int walletId = resultSet.getInt("wallet_id");

				// neues Wallet-Objekt erstellen
				Wallet wallet = new Wallet();
				// gelesene walletId setzen, damit das Wallet die richtige (echte) ID hat
				wallet.setId(walletId);

				// neues User-Objekt mit id, name und dem zugehörigen Wallet erstellen
				User user = new User(id, name, wallet);
				// fertiges User-Objekt zur Liste hinzufügen
				users.add(user);
			}
		} catch (Exception e) {
			// falls ein Fehler auftritt: Fehlermeldung ausgeben
			System.out.println("Benutzer konnten nicht geladen werden.");
			System.out.println(e.getMessage());
		}

		// am Ende die komplette Liste aller geladenen Benutzer zurückgeben
		return users;
	}
}