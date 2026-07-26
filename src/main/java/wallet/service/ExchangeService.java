package wallet.service;

import wallet.model.ExchangeRate;

public class ExchangeService {

	// Berechnet einen umgerechneten Betrag, OHNE etwas am Wallet zu verändern
	// (reine Vorschau-Berechnung: Betrag * Wechselkurs)
	public double convert(double amount, ExchangeRate exchangeRate) {
		// amount mit dem im ExchangeRate-Objekt gespeicherten Kurs multiplizieren
		return amount * exchangeRate.getRate();
	}
}