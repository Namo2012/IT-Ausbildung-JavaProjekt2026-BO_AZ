package wallet.ui;

import java.util.Scanner;
import wallet.model.*;
import wallet.service.*;

public class ConsoleMenu {

	public void start() {
		System.out.println("1 Benutzer erstellen\r\n" + "2 Benutzer anzeigen\r\n" + "3 Geld hinzufügen\r\n"
				+ "4 Guthaben anzeigen\r\n" + "5 Betrag umrechnen\r\n" + "6 wallet anzeigen\n" + "0 Programm beenden");

		UserService userService = new UserService();
		WalletService walletService = new WalletService();
		ExchangeService exchangeService = new ExchangeService();
		Scanner scan = new Scanner(System.in);

		while (true) {
			int zahl = scan.nextInt();
			scan.nextLine();
			if (zahl == 1) {
				System.out.println("Gib deinen Namen ein:");
				String name = scan.nextLine();
				userService.createUser(name);
				User user = userService.getUser(name);
				System.out.println("der user wurde mit der id" + user.getId() + " erstellt");
			} else if (zahl == 2) {
				System.out.println("gib den namen nach dem gesucht werden soll");
				String name = scan.nextLine();
				User user = userService.getUser(name);
				System.out.println(user.getId());
			} else if (zahl == 3) {
				System.out.println("um guthaben hinzuzufügen, gib als erstes den namen ein");
				System.out.println("name: ");
				String name = scan.nextLine();
				System.out.print("währung: ");
				Currency currency = new Currency(scan.nextLine());
				System.out.println("betrag: ");
				double amount = scan.nextDouble();
				scan.nextLine();
				User user = userService.getUser(name);
				walletService.addMoney(user.getWallet(), currency, amount);
			} else if (zahl == 4) {
				System.out.print("gib den namen ein: ");
				String name = scan.nextLine();
				User user = userService.getUser(name);
				walletService.showBalances(user.getWallet());
			} else if (zahl == 5) {
				System.out.print("betrag: ");
				double amount = scan.nextDouble();
				scan.nextLine();
				System.out.print("rate: ");
				double rate = scan.nextDouble();
				scan.nextLine();
				System.out.println(exchangeService.convert(amount, rate));
			} else if (zahl == 6) {
				System.out.println("walletIDs:");
				for (Wallet wallet : walletService.getWallets()) {
					System.out.print(wallet.getId());
				}
			} else if (zahl == 0) {
				System.out.println("Programm wird beendet");
				break;
			} else {
				System.out.println("ungültige eingabe");
			}
		}
	}
}