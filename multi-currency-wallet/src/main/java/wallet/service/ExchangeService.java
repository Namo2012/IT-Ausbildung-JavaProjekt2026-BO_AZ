package wallet.service;

import wallet.model.ExchangeRate;

public class ExchangeService {
	public double convert(double amount, ExchangeRate exchangeRate) {
		return amount * exchangeRate.getRate();
	}
}