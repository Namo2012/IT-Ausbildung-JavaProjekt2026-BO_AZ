package wallet.service;

import wallet.model.Currency;
import wallet.model.CurrencyBalance;
import wallet.model.Wallet;
import wallet.repository.CurrencyBalanceRepository;
import java.util.List;

public class WalletService {
	private CurrencyBalanceRepository currencyBalanceRepository = new CurrencyBalanceRepository();

	public void addMoney(Wallet wallet, Currency currency, double amount) {
		List<CurrencyBalance> balances = currencyBalanceRepository.getCurrencyBalancesByWalletId(wallet.getId());
		for (CurrencyBalance balance : balances) {
			if (currency.equals(balance.getCurrency())) {
				balance.setAmount(balance.getAmount() + amount);
				currencyBalanceRepository.saveCurrencyBalance(balance, wallet.getId());
				return;
			}
		}
		int newId = currencyBalanceRepository.getAllCurrencyBalances().size() + 1; // ← neue, eindeutige ID
		CurrencyBalance newBalance = new CurrencyBalance(newId, currency, amount);
		currencyBalanceRepository.saveCurrencyBalance(newBalance, wallet.getId());
	}

	public void showBalances(Wallet wallet) {
		List<CurrencyBalance> balances = currencyBalanceRepository.getCurrencyBalancesByWalletId(wallet.getId());
		for (CurrencyBalance balance : balances) {
			System.out.println(balance.getAmount() + " " + balance.getCurrency().getName());
		}
	}
}