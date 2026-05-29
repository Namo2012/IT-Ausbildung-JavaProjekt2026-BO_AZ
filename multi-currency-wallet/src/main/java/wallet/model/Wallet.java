package wallet.model;

import java.util.ArrayList;
import java.util.List;

public class Wallet {
	private List<CurrencyBalance> balances;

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