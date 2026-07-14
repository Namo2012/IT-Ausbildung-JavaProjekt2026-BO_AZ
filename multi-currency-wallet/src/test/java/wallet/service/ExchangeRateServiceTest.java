package wallet.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import wallet.model.Currency;

public class ExchangeRateServiceTest {

	// --- Currency Tests ---

	@Test
	public void testCurrencyEqualsSameName() {
		// two Currency objects with the same name must be equal
		Currency c1 = new Currency("EUR");
		Currency c2 = new Currency("EUR");
		assertTrue(c1.equals(c2));
	}

	@Test
	public void testCurrencyEqualsLowerCase() {
		// "eur" and "EUR" must be equal (because of toUpperCase)
		Currency c1 = new Currency("eur");
		Currency c2 = new Currency("EUR");
		assertTrue(c1.equals(c2));
	}

	@Test
	public void testCurrencyEqualsDifferentName() {
		// EUR and USD must not be equal
		Currency c1 = new Currency("EUR");
		Currency c2 = new Currency("USD");
		assertFalse(c1.equals(c2));
	}

	@Test
	public void testCurrencyNameIsUpperCase() {
		// name must be automatically converted to upper case
		Currency c = new Currency("eur");
		assertEquals("EUR", c.getName());
	}

	@Test
	public void testCurrencyEqualsNull() {
		// comparing with null must not throw an exception
		Currency c = new Currency("EUR");
		assertFalse(c.equals(null));
	}

	// --- ExchangeRateService Tests ---

	@Test
	public void testGetRateReturnsPositiveValue() {
		// the exchange rate must be greater than 0
		ExchangeRateService service = new ExchangeRateService();
		double rate = service.getRate("EUR", "USD");
		assertTrue(rate > 0);
	}

	@Test
	public void testGetRateSameCurrency() {
		// USD to USD must return 1.0
		ExchangeRateService service = new ExchangeRateService();
		double rate = service.getRate("USD", "USD");
		assertEquals(1.0, rate, 0.001); // 0.001 = allowed deviation
	}
}