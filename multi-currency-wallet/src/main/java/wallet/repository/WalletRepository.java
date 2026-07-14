package wallet.repository;

import wallet.model.Wallet;
import wallet.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class WalletRepository {

	// Speichert ein neues Wallet in der Datenbank-Tabelle "wallets"
	public void saveWallet(Wallet wallet, int userId) {
		// Verbindung zur Datenbank holen
		Connection connection = DatabaseConnection.getConnection();

		// SQL-Befehl zusammenbauen: fügt eine neue Zeile mit id und user_id ein
		String sql = "INSERT INTO wallets (id, user_id) VALUES (" + wallet.getId() + ", '" + userId + "')";

		try {
			// Statement erstellen, um den SQL-Befehl auszuführen
			Statement statement = connection.createStatement();
			// SQL-Befehl ausführen (verändert Daten, deshalb executeUpdate)
			statement.executeUpdate(sql);
			System.out.println("wallet gespeichert");
		} catch (Exception e) {
			// falls ein Fehler auftritt (z.B. SQL-Syntaxfehler): Fehlermeldung ausgeben
			System.out.println("wallet konnte nicht gespeichert werden.");
			System.out.println(e.getMessage());
		}
	}

	// Lädt alle Wallets aus der Datenbank und gibt sie als Liste zurück
	public List<Wallet> loadWallets() {
		// leere Liste erstellen, in die später alle Wallets eingefügt werden
		List<Wallet> wallets = new ArrayList<>();

		// Verbindung zur Datenbank holen
		Connection connection = DatabaseConnection.getConnection();

		// SQL-Befehl: alle id und user_id Werte aus der Tabelle wallets auslesen
		String sql = "SELECT id, user_id FROM wallets";

		try {
			// Statement erstellen, um den SQL-Befehl auszuführen
			Statement statement = connection.createStatement();
			// SQL-Befehl ausführen (liest Daten, deshalb executeQuery) und Ergebnis
			// speichern
			ResultSet resultSet = statement.executeQuery(sql);

			// durch jede Zeile des Ergebnisses gehen, solange es weitere Zeilen gibt
			while (resultSet.next()) {
				// Wert der Spalte "id" aus der aktuellen Zeile lesen
				int id = resultSet.getInt("id");
				// Wert der Spalte "user_id" aus der aktuellen Zeile lesen
				int userId = resultSet.getInt("user_id");

				// neues Wallet-Objekt erstellen
				Wallet wallet = new Wallet();
				// gelesene id setzen
				wallet.setId(id);
				// gelesene userId setzen
				wallet.setUserId(userId);

				// fertiges Wallet-Objekt zur Liste hinzufügen
				wallets.add(wallet);
			}
		} catch (Exception e) {
			// falls ein Fehler auftritt: Fehlermeldung ausgeben
			System.out.println("error\n" + e.getMessage());
		}

		// am Ende die komplette Liste aller geladenen Wallets zurückgeben
		return wallets;
	}
}