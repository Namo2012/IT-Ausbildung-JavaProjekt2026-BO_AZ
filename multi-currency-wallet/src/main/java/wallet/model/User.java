package wallet.model;

public class User {
	private int id;
	private String name;
	private Wallet wallet;

	public User(int id, String name, Wallet wallet) {
		setId(id);
		setName(name);
		setWallet(wallet);
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setWallet(Wallet wallet) {
		this.wallet = wallet;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Wallet getWallet() {
		return wallet;
	}
}