package wallet.model;

import java.util.ArrayList;
import java.util.List;

public class Wallet {
	private int id;
	private int userId;
	private List<CurrencyBalance> balances;

	public Wallet() {
		this.balances = new ArrayList<>();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public void setBalances(List<CurrencyBalance> balances) {
		this.balances = balances;
	}

	public List<CurrencyBalance> getBalances() {
		return balances;
	}
}