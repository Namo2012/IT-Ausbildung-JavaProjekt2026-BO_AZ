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
				currencyBalanceRepository.updateCurrencyBalance(balance);
				return;
			}
		}
		int newId = currencyBalanceRepository.getAllCurrencyBalances().size() + 1;
		CurrencyBalance newBalance = new CurrencyBalance(newId, currency, amount);
		currencyBalanceRepository.saveCurrencyBalance(newBalance, wallet.getId());
	}

	public void showBalances(Wallet wallet) {
		List<CurrencyBalance> balances = currencyBalanceRepository.getCurrencyBalancesByWalletId(wallet.getId());
		for (CurrencyBalance balance : balances) {
			System.out.println(balance.getAmount() + " " + balance.getCurrency().getName());
		}
	}

	public void convertMoney(Wallet wallet, Currency fromCurrency, Currency toCurrency, double amount, double rate) {
		List<CurrencyBalance> balances = currencyBalanceRepository.getCurrencyBalancesByWalletId(wallet.getId());

		CurrencyBalance fromBalance = null;
		for (CurrencyBalance balance : balances) {
			if (fromCurrency.equals(balance.getCurrency())) {
				fromBalance = balance;
				break;
			}
		}

		if (fromBalance == null || fromBalance.getAmount() < amount) {
			System.out.println("Nicht genug Guthaben in " + fromCurrency.getName());
			return;
		}

		// Betrag von der Quellwährung abziehen
		fromBalance.setAmount(fromBalance.getAmount() - amount);
		currencyBalanceRepository.updateCurrencyBalance(fromBalance);

		// Umgerechneten Betrag zur Zielwährung addieren
		double convertedAmount = amount * rate;
		CurrencyBalance toBalance = null;
		for (CurrencyBalance balance : balances) {
			if (toCurrency.equals(balance.getCurrency())) {
				toBalance = balance;
				break;
			}
		}

		if (toBalance != null) {
			toBalance.setAmount(toBalance.getAmount() + convertedAmount);
			currencyBalanceRepository.updateCurrencyBalance(toBalance);
		} else {
			int newId = currencyBalanceRepository.getAllCurrencyBalances().size() + 1;
			CurrencyBalance newBalance = new CurrencyBalance(newId, toCurrency, convertedAmount);
			currencyBalanceRepository.saveCurrencyBalance(newBalance, wallet.getId());
		}

		System.out.println(amount + " " + fromCurrency.getName() + " wurden in " + convertedAmount + " "
				+ toCurrency.getName() + " umgewandelt.");
	}
}