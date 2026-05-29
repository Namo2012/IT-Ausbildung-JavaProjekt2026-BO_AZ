package wallet.app;

import wallet.ui.*;
import java.sql.Connection;
import wallet.database.DatabaseConnection;

public class Main {

	public static void main(String[] args) {

		Connection connection = DatabaseConnection.getConnection();

		if (connection != null) {
			System.out.println("Datenbankverbindung erfolgreich.");
		} else {
			System.out.println("Keine Datenbankverbindung.");
		}

		
		ConsoleMenu menu = new ConsoleMenu();
		menu.start();


	}

}