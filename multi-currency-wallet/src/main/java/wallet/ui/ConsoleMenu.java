package wallet.ui;

import java.util.Scanner;
import wallet.model.*;
import wallet.service.*;

public class ConsoleMenu {
	public void start() {
		System.out.println("1 Benutzer erstellen\r\n" + "2 Benutzerdaten abrufen\r\n" + "3 Geld hinzufügen\r\n"
				+ "4 Guthaben anzeigen\r\n" + "5 Betrag umrechnen\r\n" + "0 Programm beenden");
		System.out.print("command: ");
		UserService userService = new UserService();
		WalletService walletService = new WalletService();
		ExchangeService exchangeService = new ExchangeService();
		Scanner scan = new Scanner(System.in);
		while (true) {
			int zahl = scan.nextInt();
			scan.nextLine();
			if (zahl == 1) {
				System.out.print("Gib deinen Namen ein: ");
				String name = scan.nextLine();
				userService.createUser(name);
				User user = userService.getUser(name);
				System.out.println("der user wurde mit der id " + user.getId() + " erstellt");
			} else if (zahl == 2) {
				System.out.print("gib den namen nach dem gesucht werden soll: ");
				String name = scan.nextLine();
				User user = userService.getUser(name);
				System.out.println("UserId = " + user.getId() + " | WalletId = " + user.getWallet().getId());
			} else if (zahl == 3) {
				System.out.println("um guthaben hinzuzufügen, gib als erstes den namen ein");
				System.out.print("name: ");
				String name = scan.nextLine();
				System.out.print("währung: ");
				Currency currency = new Currency(scan.nextLine());
				System.out.print("betrag: ");
				String amountInput = scan.nextLine().replace(",", ".");
				double amount = Double.parseDouble(amountInput);
				User user = userService.getUser(name);
				walletService.addMoney(user.getWallet(), currency, amount);
			} else if (zahl == 4) {
				System.out.print("gib den namen ein: ");
				String name = scan.nextLine();
				User user = userService.getUser(name);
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

				System.out.print("rate: ");
				String rateInput = scan.nextLine().replace(",", ".");
				double rate = Double.parseDouble(rateInput);

				walletService.convertMoney(user.getWallet(), fromCurrency, toCurrency, amount, rate);
			} else if (zahl == 0) {
				System.out.println("Programm wird beendet");
				break;
			} else {
				System.out.println("Ungültige Eingabe");
			}
			System.out.print("command: ");
		}
	}
}