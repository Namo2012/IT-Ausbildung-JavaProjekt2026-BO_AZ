package wallet.app;

import wallet.ui.*;
import java.sql.Connection;
import wallet.database.DatabaseConnection;

public class Main {

	public static void main(String[] args) {

		Connection connection = DatabaseConnection.getConnection();
		ConsoleMenu menu = new ConsoleMenu();
		menu.start();
	}
}