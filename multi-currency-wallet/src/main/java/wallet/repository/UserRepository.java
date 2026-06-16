package wallet.repository;

import java.util.ArrayList;
import java.util.List;
import wallet.model.User;
import wallet.model.Wallet;
import wallet.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import wallet.model.User;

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

		String sql = "SELECT id, name FROM users";

		try {
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);

			while (resultSet.next()) {
				int id = resultSet.getInt("id");
				String name = resultSet.getString("name");

				Wallet wallet = new Wallet();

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