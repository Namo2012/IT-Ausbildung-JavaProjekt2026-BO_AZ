package wallet.model;

public class CurrencyBalance {
	private int id;
	private Currency currency;
	private double amount;

	public CurrencyBalance() {
	}

	public CurrencyBalance(int id, Currency currency, double amount) {
		this.id = id;
		this.currency = currency;
		this.amount = amount;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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