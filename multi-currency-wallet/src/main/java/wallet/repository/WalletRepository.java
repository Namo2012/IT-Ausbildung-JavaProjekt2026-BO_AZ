package wallet.repository;

import wallet.model.Wallet;
import wallet.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class WalletRepository {
	public void saveWallet(Wallet wallet, int userId) {
		Connection connection = DatabaseConnection.getConnection();
		String sql = "INSERT INTO wallets (id, user_id) VALUES (" + wallet.getId() + ", '" + userId + "')";

		try {
			Statement statement = connection.createStatement();
			statement.executeUpdate(sql);
			System.out.println("wallet gespeichert");
		} catch (Exception e) {
			System.out.println("wallet konnte nicht gespeichert werden.");
			System.out.println(e.getMessage());
		}
	}

	public List<Wallet> loadWallets() {
		List<Wallet> wallets = new ArrayList<>();
		Connection connection = DatabaseConnection.getConnection();
		String sql = "SELECT id, user_id FROM wallets";
		try {
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				int id = resultSet.getInt("id");
				int userId = resultSet.getInt("user_id");
				Wallet wallet = new Wallet();
				wallet.setId(id);
				wallet.setUserId(userId);
				wallets.add(wallet);
			}
		} catch (Exception e) {
			System.out.println("error\n" + e.getMessage());
		}
		return wallets;
	}
}