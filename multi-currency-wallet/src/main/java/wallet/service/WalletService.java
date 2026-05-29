package wallet.service;

import wallet.model.Currency;
import wallet.model.CurrencyBalance;
import wallet.model.Wallet;

public class WalletService {
	public void addMoney(Wallet wallet, Currency currency, double amount) {
		for (CurrencyBalance balance : wallet.getBalances()) {
			if (currency == balance.getCurrency()) {
				balance.setAmount(balance.getAmount() + amount);
				return;
			}
		}
		wallet.getBalances().add(new CurrencyBalance(currency, amount));
	}

	public void showBalances(Wallet wallet) {
		for (CurrencyBalance balance : wallet.getBalances()) {
			System.out.println(balance.getAmount()+" "+balance.getCurrency());
		}
	}
}