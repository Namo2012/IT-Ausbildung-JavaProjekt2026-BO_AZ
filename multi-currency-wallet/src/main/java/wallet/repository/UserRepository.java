package wallet.repository;

import java.util.ArrayList;
import java.util.List;
import wallet.model.User;
import wallet.model.Wallet;
import wallet.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class UserRepository {
	public void addUser(User user) {
		Connection connection = DatabaseConnection.getConnection();
		String sql = "INSERT INTO users (id, name) VALUES (" + user.getId() + ", '" + user.getName() + "')";
		try {
			Statement statement = connection.createStatement();
			statement.executeUpdate(sql);
			System.out.println("Benutzer gespeichert.");
		} catch (Exception e) {
			System.out.println("Benutzer konnte nicht gespeichert werden.");
			System.out.println(e.getMessage());
		}
	}

	public List<User> getUsers() {
		List<User> users = new ArrayList<>();
		Connection connection = DatabaseConnection.getConnection();
		String sql = "SELECT users.id AS user_id, users.name AS user_name, wallets.id AS wallet_id "
				+ "FROM users LEFT JOIN wallets ON wallets.user_id = users.id";
		try {
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				int id = resultSet.getInt("user_id");
				String name = resultSet.getString("user_name");
				int walletId = resultSet.getInt("wallet_id");
				Wallet wallet = new Wallet();
				wallet.setId(walletId);
				User user = new User(id, name, wallet);
				users.add(user);
			}
		} catch (Exception e) {
			System.out.println("Benutzer konnten nicht geladen werden.");
			System.out.println(e.getMessage());
		}
		return users;
	}
}