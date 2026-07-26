package wallet.model;

public class Transaction {
	private int id;
	private int walletId;
	private String type;
	private String fromCurrency;
	private String toCurrency;
	private double amount;
	private String createdAt;

	public Transaction() {
	}

	public Transaction(int id, int walletId, String type, String fromCurrency, String toCurrency, double amount,
			String createdAt) {
		super();
		this.id = id;
		this.walletId = walletId;
		this.type = type;
		this.fromCurrency = fromCurrency;
		this.toCurrency = toCurrency;
		this.amount = amount;
		this.createdAt = createdAt;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setWalletId(int walletId) {
		this.walletId = walletId;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setFromCurrency(String fromCurrency) {
		this.fromCurrency = fromCurrency;
	}

	public void setToCurrency(String toCurrency) {
		this.toCurrency = toCurrency;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public int getId() {
		return id;
	}

	public int getWalletId() {
		return walletId;
	}

	public String getType() {
		return type;
	}

	public String getFromCurrency() {
		return fromCurrency;
	}

	public String getToCurrency() {
		return toCurrency;
	}

	public double getAmount() {
		return amount;
	}

	public String getCreatedAt() {
		return createdAt;
	}

}
