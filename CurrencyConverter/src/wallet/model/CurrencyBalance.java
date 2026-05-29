package wallet.model;

public class CurrencyBalance {
	private Currency currency;
	private double amount;

	public CurrencyBalance(Currency currency, double amount) {
		this.currency = currency;
		this.amount = amount;
	}

	public Currency getCurrency() {
		return currency;
	}

	public void setCurrency(Currency currency) {
		this.currency = currency;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}
}
