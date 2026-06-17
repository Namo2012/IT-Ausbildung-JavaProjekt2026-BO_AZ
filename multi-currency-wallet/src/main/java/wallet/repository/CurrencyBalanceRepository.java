package wallet.repository;

import wallet.model.Wallet;
import wallet.model.Currency;
import wallet.model.CurrencyBalance;
import wallet.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CurrencyBalanceRepository {
	public void saveCurrencyBalance(CurrencyBalance balance, int walletId) {
		Connection connection = DatabaseConnection.getConnection();
		String sql = "INSERT INTO currency_balances (id, wallet_id, currency_code, amount) VALUES (" + balance.getId()
				+ ", " + walletId + ", '" + balance.getCurrency().getName() + "', " + balance.getAmount() + ")";
		try {
			Statement statement = connection.createStatement();
			statement.executeUpdate(sql);
			System.out.println("guthaben wurden erfolgreich im wallet gespeichert");
		} catch (Exception e) {
			System.out.println("error" + e.getMessage());
		}
	}

	public void updateCurrencyBalance(CurrencyBalance balance) {
		Connection connection = DatabaseConnection.getConnection();
		String sql = "UPDATE currency_balances SET amount = " + balance.getAmount() + " WHERE id = " + balance.getId();
		try {
			Statement statement = connection.createStatement();
			statement.executeUpdate(sql);
			System.out.println("guthaben wurde aktualisiert");
		} catch (Exception e) {
			System.out.println("error" + e.getMessage());
		}
	}

	public List<CurrencyBalance> getCurrencyBalancesByWalletId(int walletId) {
		Connection connection = DatabaseConnection.getConnection();
		String sql = "select*from currency_balances where wallet_id=" + walletId;
		List<CurrencyBalance> balances = new ArrayList<>();
		try {
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				int id = resultSet.getInt("id");
				String currency_code = resultSet.getString("currency_code");
				double amount = resultSet.getDouble("amount");
				CurrencyBalance balance = new CurrencyBalance();
				balance.setId(id);
				balance.setCurrency(new Currency(currency_code));
				balance.setAmount(amount);
				balances.add(balance);
			}
			return balances;
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return null;
	}

	public List<CurrencyBalance> getAllCurrencyBalances() {
		Connection connection = DatabaseConnection.getConnection();
		String sql = "SELECT * FROM currency_balances";
		List<CurrencyBalance> balances = new ArrayList<>();
		try {
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				int id = resultSet.getInt("id");
				String currency_code = resultSet.getString("currency_code");
				double amount = resultSet.getDouble("amount");
				CurrencyBalance balance = new CurrencyBalance();
				balance.setId(id);
				balance.setCurrency(new Currency(currency_code));
				balance.setAmount(amount);
				balances.add(balance);
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return balances;
	}
}