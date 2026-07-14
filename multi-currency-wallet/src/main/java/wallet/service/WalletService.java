package wallet.service;

import wallet.model.Currency;
import wallet.model.CurrencyBalance;
import wallet.model.Transaction;
import wallet.model.Wallet;
import wallet.repository.CurrencyBalanceRepository;
import wallet.repository.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;

public class WalletService {
	private CurrencyBalanceRepository currencyBalanceRepository = new CurrencyBalanceRepository();
	private TransactionRepository transactionRepository = new TransactionRepository();

	// Fügt Geld in einer bestimmten Währung zu einem Wallet hinzu
	public void addMoney(Wallet wallet, Currency currency, double amount) {
		// alle vorhandenen Guthaben dieses Wallets aus der DB laden
		List<CurrencyBalance> balances = currencyBalanceRepository.getCurrencyBalancesByWalletId(wallet.getId());
		// durch alle vorhandenen Guthaben gehen
		for (CurrencyBalance balance : balances) {
			// prüfen ob diese Währung schon im Wallet existiert
			if (currency.equals(balance.getCurrency())) {
// vorhanden betrag auch auf 2 nachkommastellen runden
				Math.round(amount);
				Math.round(balances.setAmount(balance.getAmount()));
				// wenn ja: neuen Betrag auf den alten addieren
				balance.setAmount(balance.getAmount() + amount);
				// geänderten Betrag in der DB aktualisieren (UPDATE statt INSERT)
				currencyBalanceRepository.updateCurrencyBalance(balance);

				Transaction transaction = new Transaction();
				transaction.setId(transactionRepository.getAllTransactions().size() + 1);
				transaction.setWalletId(wallet.getId());
				transaction.setAmount(balance.getAmount());
				transaction.setFromCurrency(currency.getName());
				transaction.setToCurrency(null);
				transaction.setType("Einzahlung");
				transaction.setCreatedAt(LocalDateTime.now().toString());
				return;
			}
		}

		// falls die Währung NICHT existiert: neue ID erzeugen
		// (Anzahl aller Einträge + 1, damit sie eindeutig ist)
		int newId = currencyBalanceRepository.getAllCurrencyBalances().size() + 1;
		// neues CurrencyBalance-Objekt mit der neuen Währung erstellen
		CurrencyBalance newBalance = new CurrencyBalance(newId, currency, amount);
		// neuen Eintrag in der DB speichern (INSERT)
		currencyBalanceRepository.saveCurrencyBalance(newBalance, wallet.getId());
	}

	// Zeigt alle Guthaben eines Wallets an
	public void showBalances(Wallet wallet) {
		// alle Guthaben dieses Wallets aus der DB laden
		List<CurrencyBalance> balances = currencyBalanceRepository.getCurrencyBalancesByWalletId(wallet.getId());

		// falls keine Guthaben vorhanden sind: Hinweis ausgeben und beenden
		if (balances.isEmpty()) {
			System.out.println("Keine Guthaben vorhanden.");
			return;
		}

		// jedes Guthaben einzeln ausgeben: Betrag + Währungsname
		for (CurrencyBalance balance : balances) {
			System.out.println(balance.getAmount() + " " + balance.getCurrency().getName());
		}
	}

	// Wandelt einen Betrag von einer Währung in eine andere um (im selben Wallet)
	public void convertMoney(Wallet wallet, Currency fromCurrency, Currency toCurrency, double amount, double rate) {
		// alle vorhandenen Guthaben dieses Wallets laden
		List<CurrencyBalance> balances = currencyBalanceRepository.getCurrencyBalancesByWalletId(wallet.getId());

		// Variable für das Guthaben der Quellwährung (zunächst leer)
		CurrencyBalance fromBalance = null;

		// nach dem Guthaben der Quellwährung suchen
		for (CurrencyBalance balance : balances) {
			if (fromCurrency.equals(balance.getCurrency())) {
				fromBalance = balance; // gefunden, merken
				break; // Suche abbrechen, da gefunden
			}
		}

		// prüfen ob die Quellwährung existiert UND genug Guthaben vorhanden ist
		if (fromBalance == null || fromBalance.getAmount() < amount) {
			System.out.println("Nicht genug Guthaben in " + fromCurrency.getName());
			return; // Abbruch, da Umrechnung nicht möglich
		}

		// Betrag von der Quellwährung abziehen
		fromBalance.setAmount(fromBalance.getAmount() - amount);
		// geänderten Betrag in der DB aktualisieren
		currencyBalanceRepository.updateCurrencyBalance(fromBalance);

		// Umgerechneten Betrag berechnen (Originalbetrag * Wechselkurs)
		double convertedAmount = amount * rate;

		// transactions speichern
		Transaction transaction = new Transaction();
		transaction.setId(transactionRepository.getAllTransactions().size() + 1);
		transaction.setWalletId(wallet.getId());
		transaction.setAmount(amount);
		transaction.setFromCurrency(fromCurrency.getName());
		transaction.setToCurrency(toCurrency.getName());
		transaction.setType("Geld umrechnung in " + toCurrency + " mit dem wechselkurs " + rate + " mit zielbetrag "
				+ convertedAmount + toCurrency);
		transaction.setCreatedAt(LocalDateTime.now().toString());

		// Variable für das Guthaben der Zielwährung (zunächst leer)
		CurrencyBalance toBalance = null;

		// nach dem Guthaben der Zielwährung suchen
		for (CurrencyBalance balance : balances) {
			if (toCurrency.equals(balance.getCurrency())) {
				toBalance = balance; // gefunden, merken
				break; // Suche abbrechen, da gefunden
			}
		}

		// falls die Zielwährung schon existiert: Betrag addieren und updaten
		if (toBalance != null) {
			toBalance.setAmount(toBalance.getAmount() + convertedAmount);
			currencyBalanceRepository.updateCurrencyBalance(toBalance);
		} else {
			// falls die Zielwährung noch NICHT existiert: neuen Eintrag erstellen
			int newId = currencyBalanceRepository.getAllCurrencyBalances().size() + 1;
			CurrencyBalance newBalance = new CurrencyBalance(newId, toCurrency, convertedAmount);
			currencyBalanceRepository.saveCurrencyBalance(newBalance, wallet.getId());
		}

		// Bestätigungsmeldung mit den Details der Umrechnung ausgeben
		System.out.println(amount + " " + fromCurrency.getName() + " wurden in " + convertedAmount + " "
				+ toCurrency.getName() + " umgewandelt.");
	}
}