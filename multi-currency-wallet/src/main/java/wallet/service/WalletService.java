package wallet.service;

import wallet.model.Currency;
import wallet.model.CurrencyBalance;
import wallet.model.Wallet;
import wallet.repository.CurrencyBalanceRepository;

public class WalletService {
	private CurrencyBalanceRepository currencyBalanceRepository = new CurrencyBalanceRepository();

	public void addMoney(Wallet wallet, Currency currency, double amount) {
		for (CurrencyBalance balance : wallet.getBalances()) {
			if (currency.equals(balance.getCurrency())) {
				balance.setAmount(balance.getAmount() + amount);
				currencyBalanceRepository.saveCurrency(balance, wallet.getId());
				return;
			}
		}
		wallet.getBalances().add(new CurrencyBalance(0, currency, amount));
		currencyBalanceRepository.saveCurrencyBalance(balance, wallet.getId()); // ← speichern
	}

	public void showBalances(Wallet wallet) {
		for (CurrencyBalance balance : wallet.getBalances()) {
			System.out.println(balance.getAmount() + " " + balance.getCurrency());
		}
	}
}