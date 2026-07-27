package wallet.repository;

import wallet.model.Transaction;
import java.util.ArrayList;
import java.util.List;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import wallet.database.DatabaseConnection;

public class TransactionRepository {
	public void saveTransaction(Transaction transaction) {
		Connection connection = DatabaseConnection.getConnection();
		String sql = "insert into transactions (id, wallet_id, type, from_currency, to_currency, amount, created_at)values("
				+ transaction.getId() + "," + transaction.getWalletId() + ",'" + transaction.getType() + "','"
				+ transaction.getFromCurrency() + "','" + transaction.getToCurrency() + "'," + transaction.getAmount()
				+ ",'" + transaction.getCreatedAt() + "')";

		try {
			Statement statement = connection.createStatement();
			statement.executeUpdate(sql);
			System.out.println("Transaktion gespeichert.");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public Transaction getTransactionByTransactionId(int id) {
		Connection connection = DatabaseConnection.getConnection();
		String sql = "SELECT * FROM transactions WHERE id=" + id;
		try {
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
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
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("diese id existiert nicht");
		return null;
	}

	public List<Transaction> getAllTransactions() {
		List<Transaction> transactions = new ArrayList<>();
		Connection connection = DatabaseConnection.getConnection();
		String sql = "SELECT * FROM transactions";
		try {
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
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