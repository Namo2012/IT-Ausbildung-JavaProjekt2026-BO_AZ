package wallet.model;

import java.util.ArrayList;
import java.util.List;

public class Wallet {
	private int id;
	private List<CurrencyBalance> balances;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Wallet() {
		this.balances = new ArrayList<>();
	}

	public void setBalances(List<CurrencyBalance> balances) {
		this.balances = balances;
	}

	public List<CurrencyBalance> getBalances() {
		return balances;
	}
}