package wallet.repository;

import wallet.model.Wallet;
import wallet.model.Currency;
import wallet.model.CurrencyBalance;
import wallet.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CurrencyBalanceRepository {
	// Speichert ein neues Guthaben (CurrencyBalance) in der Tabelle
	// currency_balances
	public void saveCurrencyBalance(CurrencyBalance balance, int walletId) {
		// Verbindung zur Datenbank holen
		Connection connection = DatabaseConnection.getConnection();

		// SQL-Befehl zusammenbauen: fügt eine neue Zeile mit id, wallet_id,
		// currency_code und amount ein
		String sql = "INSERT INTO currency_balances (id, wallet_id, currency_code, amount) VALUES (" + balance.getId()
				+ ", " + walletId + ", '" + balance.getCurrency().getName() + "', " + balance.getAmount() + ")";

		try {
			// Statement erstellen, um den SQL-Befehl auszuführen
			Statement statement = connection.createStatement();
			// SQL-Befehl ausführen (verändert Daten, deshalb executeUpdate)
			statement.executeUpdate(sql);
			System.out.println("guthaben wurden erfolgreich im wallet gespeichert");
		} catch (Exception e) {
			// falls ein Fehler auftritt (z.B. doppelte id, Syntaxfehler): Fehlermeldung
			// ausgeben
			System.out.println("error" + e.getMessage());
		}
	}

	// Aktualisiert den Betrag eines bereits vorhandenen Guthabens (statt neu
	// einzufügen)
	public void updateCurrencyBalance(CurrencyBalance balance) {
		// Verbindung zur Datenbank holen
		Connection connection = DatabaseConnection.getConnection();

		// SQL-Befehl: setzt den amount-Wert der Zeile mit der passenden id neu
		String sql = "UPDATE currency_balances SET amount = " + balance.getAmount() + " WHERE id = " + balance.getId();

		try {
			// Statement erstellen, um den SQL-Befehl auszuführen
			Statement statement = connection.createStatement();
			// SQL-Befehl ausführen (verändert Daten, deshalb executeUpdate)
			statement.executeUpdate(sql);
			System.out.println("guthaben wurde aktualisiert");
		} catch (Exception e) {
			// falls ein Fehler auftritt: Fehlermeldung ausgeben
			System.out.println("error" + e.getMessage());
		}
	}

	// Lädt alle Guthaben eines bestimmten Wallets (gefiltert nach walletId)
	public List<CurrencyBalance> getCurrencyBalancesByWalletId(int walletId) {
		// Verbindung zur Datenbank holen
		Connection connection = DatabaseConnection.getConnection();

		// SQL-Befehl: alle Zeilen auslesen, deren wallet_id mit dem Parameter
		// übereinstimmt
		String sql = "select*from currency_balances where wallet_id=" + walletId;

		// leere Liste erstellen, in die später alle gefundenen Guthaben eingefügt
		// werden
		List<CurrencyBalance> balances = new ArrayList<>();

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
				// Wert der Spalte "currency_code" aus der aktuellen Zeile lesen
				String currency_code = resultSet.getString("currency_code");
				// Wert der Spalte "amount" aus der aktuellen Zeile lesen
				double amount = resultSet.getDouble("amount");

				// neues CurrencyBalance-Objekt erstellen (leerer Konstruktor)
				CurrencyBalance balance = new CurrencyBalance();
				// gelesene id setzen
				balance.setId(id);
				// aus dem String currency_code ein Currency-Objekt erstellen und setzen
				balance.setCurrency(new Currency(currency_code));
				// gelesenen Betrag setzen
				balance.setAmount(amount);

				// fertiges CurrencyBalance-Objekt zur Liste hinzufügen
				balances.add(balance);
			}
			// Liste mit allen gefundenen Guthaben zurückgeben
			return balances;
		} catch (Exception e) {
			// falls ein Fehler auftritt: Fehlermeldung ausgeben
			System.out.println(e.getMessage());
		}
		// falls ein Fehler aufgetreten ist: null zurückgeben (da return oben nicht
		// erreicht wurde)
		return null;
	}

	// Lädt ALLE Guthaben aus der gesamten Tabelle (unabhängig vom Wallet)
	// wird z.B. genutzt, um eine neue eindeutige id zu berechnen
	public List<CurrencyBalance> getAllCurrencyBalances() {
		// Verbindung zur Datenbank holen
		Connection connection = DatabaseConnection.getConnection();

		// SQL-Befehl: alle Zeilen aus der gesamten Tabelle auslesen
		String sql = "SELECT * FROM currency_balances";

		// leere Liste erstellen, in die später alle gefundenen Guthaben eingefügt
		// werden
		List<CurrencyBalance> balances = new ArrayList<>();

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
				// Wert der Spalte "currency_code" aus der aktuellen Zeile lesen
				String currency_code = resultSet.getString("currency_code");
				// Wert der Spalte "amount" aus der aktuellen Zeile lesen
				double amount = resultSet.getDouble("amount");

				// neues CurrencyBalance-Objekt erstellen (leerer Konstruktor)
				CurrencyBalance balance = new CurrencyBalance();
				// gelesene id setzen
				balance.setId(id);
				// aus dem String currency_code ein Currency-Objekt erstellen und setzen
				balance.setCurrency(new Currency(currency_code));
				// gelesenen Betrag setzen
				balance.setAmount(amount);

				// fertiges CurrencyBalance-Objekt zur Liste hinzufügen
				balances.add(balance);
			}
		} catch (Exception e) {
			// falls ein Fehler auftritt: Fehlermeldung ausgeben
			System.out.println(e.getMessage());
		}

		// Liste zurückgeben (auch wenn beim Fehlerfall ggf. leer)
		return balances;
	}
}