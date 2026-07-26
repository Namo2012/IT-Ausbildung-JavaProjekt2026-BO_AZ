package wallet.ui;

import java.util.Scanner;
import wallet.model.*;
import wallet.service.*;

public class ConsoleMenu {
	public void start() {
		// Menü einmalig beim Start anzeigen
		System.out.println("1 Benutzer erstellen\r\n" + "2 Benutzerdaten abrufen\r\n" + "3 Geld hinzufügen\r\n"
				+ "4 Guthaben anzeigen\r\n" + "5 Betrag umrechnen\r\n" + "0 Programm beenden");
		System.out.print("command: ");

		// die drei Services erstellen, die die eigentliche Logik enthalten
		UserService userService = new UserService();
		WalletService walletService = new WalletService();
		ExchangeRateService exchangeRateService = new ExchangeRateService();

		// Scanner zum Einlesen der Konsoleneingaben
		Scanner scan = new Scanner(System.in);

		// Hauptschleife: läuft endlos, bis "0" eingegeben wird (break)
		while (true) {
			// Menüauswahl als Zahl einlesen
			int zahl = scan.nextInt();
			// Zeilenumbruch nach der Zahl "verschlucken", damit nextLine() danach saubere
			// Eingaben liest
			scan.nextLine();

			if (zahl == 1) {
				// Option 1: neuen Benutzer erstellen
				System.out.print("Gib deinen Namen ein: ");
				String name = scan.nextLine();
				// Benutzer über den Service anlegen (inkl. Wallet, Speicherung in DB)
				userService.createUser(name);
				// frisch erstellten Benutzer wieder laden, um seine id auszugeben
				User user = userService.getUser(name);
				System.out.println("der user wurde mit der id " + user.getId() + " erstellt");

			} else if (zahl == 2) {
				// Option 2: Benutzerdaten (UserId + WalletId) abrufen
				System.out.print("gib den namen nach dem gesucht werden soll: ");
				String name = scan.nextLine();
				User user = userService.getUser(name);
				// UserId und zugehörige WalletId gemeinsam ausgeben
				System.out.println("UserId = " + user.getId() + " | WalletId = " + user.getWallet().getId());

			} else if (zahl == 3) {
				// Option 3: Geld zu einem Wallet hinzufügen
				System.out.println("um guthaben hinzuzufügen, gib als erstes den namen ein");
				System.out.print("name: ");
				String name = scan.nextLine();

				System.out.print("währung: ");
				// Currency-Objekt aus der Eingabe erstellen (wird intern groß geschrieben)
				Currency currency = new Currency(scan.nextLine());

				System.out.print("betrag: ");
				// Eingabe einlesen und Komma durch Punkt ersetzen (für deutsche Locale)
				String amountInput = scan.nextLine().replace(",", ".");
				// String in double umwandeln
				double amount = Double.parseDouble(amountInput);

				// Benutzer anhand des Namens laden
				User user = userService.getUser(name);
				// Geld zum Wallet des Benutzers hinzufügen (inkl. Speicherung in DB)

				walletService.addMoney(user.getWallet(), currency, amount);

			} else if (zahl == 4) {
				// Option 4: alle Guthaben eines Benutzers anzeigen
				System.out.print("gib den namen ein: ");
				String name = scan.nextLine();
				User user = userService.getUser(name);
				// alle Guthaben dieses Wallets ausgeben
				walletService.showBalances(user.getWallet());
			} else if (zahl == 5) {
				System.out.print("name: ");
				String name = scan.nextLine();
				User user = userService.getUser(name);

				System.out.print("von währung: ");
				Currency fromCurrency = new Currency(scan.nextLine());

				System.out.print("zu währung: ");
				Currency toCurrency = new Currency(scan.nextLine());

				System.out.print("betrag: ");
				String amountInput = scan.nextLine().replace(",", ".");
				double amount = Double.parseDouble(amountInput);

				// Kurs automatisch aus API holen — kein manueller rate-Input mehr!
				double rate = exchangeRateService.getRate(fromCurrency.getName(), toCurrency.getName());
				walletService.convertMoney(user.getWallet(), fromCurrency, toCurrency, amount, rate);
			} else if (zahl == 0) {
				// Option 0: Programm beenden
				System.out.println("Programm wird beendet");
				break; // beendet die while-Schleife

			} else {
				// Falls eine ungültige Zahl eingegeben wurde
				System.out.println("Ungültige Eingabe");
			}

			// nach jeder Aktion erneut zur Eingabe aufrufen
			System.out.print("command: ");
		}
		scan.close();
	}
}