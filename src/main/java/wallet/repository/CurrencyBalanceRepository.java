package wallet.repository;

import wallet.model.Transaction;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import wallet.database.DatabaseConnection;

public class TransactionRepository {
	public void saveTransaction(Transaction transaction) {
		String sql = "insert into transactions (id, wallet_id, type, from_currency, to_currency, amount, created_at) values (?, ?, ?, ?, ?, ?, ?)";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, transaction.getId());
			statement.setInt(2, transaction.getWalletId());
			statement.setString(3, transaction.getType());
			statement.setString(4, transaction.getFromCurrency());
			statement.setString(5, transaction.getToCurrency());
			statement.setDouble(6, transaction.getAmount());
			statement.setString(7, transaction.getCreatedAt());
			statement.executeUpdate();
			System.out.println("Transaktion gespeichert.");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public Transaction getTransactionByTransactionId(int id) {
		String sql = "SELECT * FROM transactions WHERE id = ?";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);

			try (ResultSet resultSet = statement.executeQuery()) {
				if (resultSet.next()) {
					int walletId = resultSet.getInt("wallet_id");
					String type = resultSet.getString("type");
					String fromCurrency = resultSet.getString("from_currency");
					String toCurrency = resultSet.getString("to_currency");
					double amount = resultSet.getDouble("amount");
					String createdAt = resultSet.getString("created_at");
					Transaction transaction = new Transaction();
					transaction.setId(id);
					transaction.setWalletId(walletId);
					transaction.setType(type);
					transaction.setFromCurrency(fromCurrency);
					transaction.setToCurrency(toCurrency);
					transaction.setAmount(amount);
					transaction.setCreatedAt(createdAt);
					return transaction;
				}
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("diese id existiert nicht");
		return null;
	}

	public List<Transaction> getAllTransactions() {
		List<Transaction> transactions = new ArrayList<>();
		String sql = "SELECT * FROM transactions";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql);
				ResultSet resultSet = statement.executeQuery()) {
			while (resultSet.next()) {
				int id = resultSet.getInt("id");
				int walletId = resultSet.getInt("wallet_id");
				String type = resultSet.getString("type");
				String fromCurrency = resultSet.getString("from_currency");
				String toCurrency = resultSet.getString("to_currency");
				double amount = resultSet.getDouble("amount");
				String createdAt = resultSet.getString("created_at");
				Transaction transaction = new Transaction();
				transaction.setId(id);
				transaction.setWalletId(walletId);
				transaction.setType(type);
				transaction.setFromCurrency(fromCurrency);
				transaction.setToCurrency(toCurrency);
				transaction.setAmount(amount);
				transaction.setCreatedAt(createdAt);
				transactions.add(transaction);
			}
			return transactions;
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("keine bisherigen Transaktionen");
		return null;
	}
}