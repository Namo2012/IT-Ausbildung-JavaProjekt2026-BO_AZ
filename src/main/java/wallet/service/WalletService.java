package wallet.service;

import wallet.model.Currency;
import wallet.model.CurrencyBalance;
import wallet.model.Transaction;
import wallet.model.Wallet;
import wallet.repository.CurrencyBalanceRepository;
import wallet.repository.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;

public class WalletService {
	private CurrencyBalanceRepository currencyBalanceRepository = new CurrencyBalanceRepository();
	private TransactionRepository transactionRepository = new TransactionRepository();

	// Adds money in a specific currency to a wallet
	public void addMoney(Wallet wallet, Currency currency, double amount) {
		// round amount to 2 decimal places
		amount = Math.round(amount * 100.0) / 100.0;

		// load all existing balances of this wallet from DB
		List<CurrencyBalance> balances = currencyBalanceRepository.getCurrencyBalancesByWalletId(wallet.getId());

		// loop through all existing balances
		for (CurrencyBalance balance : balances) {
			// check if this currency already exists in the wallet
			if (currency.equals(balance.getCurrency())) {
				// add new amount to existing amount and round result
				double newAmount = Math.round((balance.getAmount() + amount) * 100.0) / 100.0;
				balance.setAmount(newAmount);
				// update changed amount in DB (UPDATE instead of INSERT)
				currencyBalanceRepository.updateCurrencyBalance(balance);

				// save transaction
				Transaction transaction = new Transaction();
				transaction.setId(transactionRepository.getAllTransactions().size() + 1);
				transaction.setWalletId(wallet.getId());
				transaction.setAmount(amount);
				transaction.setFromCurrency(currency.getName());
				transaction.setToCurrency(null);
				transaction.setType("Einzahlung");
				transaction.setCreatedAt(LocalDateTime.now().toString());
				transactionRepository.saveTransaction(transaction); // ← speichern!
				return;
			}
		}

		// currency does NOT exist yet: generate new ID
		int newId = currencyBalanceRepository.getAllCurrencyBalances().size() + 1;
		// create new CurrencyBalance object with the new currency
		CurrencyBalance newBalance = new CurrencyBalance(newId, currency, amount);
		// save new entry in DB (INSERT)
		currencyBalanceRepository.saveCurrencyBalance(newBalance, wallet.getId());

		// save transaction for new currency deposit
		Transaction transaction = new Transaction();
		transaction.setId(transactionRepository.getAllTransactions().size() + 1);
		transaction.setWalletId(wallet.getId());
		transaction.setAmount(amount);
		transaction.setFromCurrency(currency.getName());
		transaction.setToCurrency(null);
		transaction.setType("Einzahlung");
		transaction.setCreatedAt(LocalDateTime.now().toString());
		transactionRepository.saveTransaction(transaction); // ← speichern!
	}

	// Shows all balances of a wallet
	public void showBalances(Wallet wallet) {
		// load all balances of this wallet from DB
		List<CurrencyBalance> balances = currencyBalanceRepository.getCurrencyBalancesByWalletId(wallet.getId());

		// if no balances exist: print hint and return
		if (balances.isEmpty()) {
			System.out.println("Keine Guthaben vorhanden.");
			return;
		}

		// print each balance: amount + currency name
		for (CurrencyBalance balance : balances) {
			System.out.printf("%.2f %s%n", balance.getAmount(), balance.getCurrency().getName());
		}
	}

	// Converts an amount from one currency to another (within the same wallet)
	public void convertMoney(Wallet wallet, Currency fromCurrency, Currency toCurrency, double amount, double rate) {
		// load all existing balances of this wallet
		List<CurrencyBalance> balances = currencyBalanceRepository.getCurrencyBalancesByWalletId(wallet.getId());

		// variable for the source currency balance (initially null)
		CurrencyBalance fromBalance = null;

		// search for the source currency balance
		for (CurrencyBalance balance : balances) {
			if (fromCurrency.equals(balance.getCurrency())) {
				fromBalance = balance;
				break;
			}
		}

		// check if source currency exists AND enough balance is available
		if (fromBalance == null || fromBalance.getAmount() < amount) {
			System.out.println("Nicht genug Guthaben in " + fromCurrency.getName());
			return;
		}

		// subtract amount from source currency and round
		double newFromAmount = Math.round((fromBalance.getAmount() - amount) * 100.0) / 100.0;
		fromBalance.setAmount(newFromAmount);
		// update changed amount in DB
		currencyBalanceRepository.updateCurrencyBalance(fromBalance);

		// calculate converted amount and round to 2 decimal places
		double convertedAmount = Math.round((amount * rate) * 100.0) / 100.0;

		// save transaction
		Transaction transaction = new Transaction();
		transaction.setId(transactionRepository.getAllTransactions().size() + 1);
		transaction.setWalletId(wallet.getId());
		transaction.setAmount(amount);
		transaction.setFromCurrency(fromCurrency.getName());
		transaction.setToCurrency(toCurrency.getName());
		transaction.setType("Umrechnung: " + fromCurrency.getName() + " -> " + toCurrency.getName() + " | Kurs: " + rate
				+ " | Zielbetrag: " + convertedAmount + " " + toCurrency.getName());
		transaction.setCreatedAt(LocalDateTime.now().toString());
		transactionRepository.saveTransaction(transaction); // ← speichern!

		// variable for the target currency balance (initially null)
		CurrencyBalance toBalance = null;

		// search for the target currency balance
		for (CurrencyBalance balance : balances) {
			if (toCurrency.equals(balance.getCurrency())) {
				toBalance = balance;
				break;
			}
		}

		// if target currency already exists: add amount and update
		if (toBalance != null) {
			double newToAmount = Math.round((toBalance.getAmount() + convertedAmount) * 100.0) / 100.0;
			toBalance.setAmount(newToAmount);
			currencyBalanceRepository.updateCurrencyBalance(toBalance);
		} else {
			// if target currency does NOT exist yet: create new entry
			int newId = currencyBalanceRepository.getAllCurrencyBalances().size() + 1;
			CurrencyBalance newBalance = new CurrencyBalance(newId, toCurrency, convertedAmount);
			currencyBalanceRepository.saveCurrencyBalance(newBalance, wallet.getId());
		}

		// print confirmation message
		System.out.println(amount + " " + fromCurrency.getName() + " wurden in " + convertedAmount + " "
				+ toCurrency.getName() + " umgewandelt.");
	}
}