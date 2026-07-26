package wallet.service;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ExchangeRateService {
	// die API-URL als Konstante — final bedeutet sie kann nie verändert werden
	private static final String HTTP_URL = "https://open.er-api.com/v6/latest/USD";

	public String loadExchangeRates() {
		try {
			HttpClient client = HttpClient.newHttpClient();
			HttpRequest request = HttpRequest.newBuilder().uri(URI.create(HTTP_URL)).GET().build();
			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
			return response.body();
		} catch (Exception e) {
			System.out.println("API nicht erreichbar: " + e.getMessage());
			return null;
		}
	}

	public double getRate(String fromCurrency, String toCurrency) {
		try {
			String json = loadExchangeRates();
			ObjectMapper mapper = new ObjectMapper();
			JsonNode root = mapper.readTree(json);
			double toCurrencyRate = root.path("rates").path(toCurrency).asDouble();
			double fromCurrencyRate = root.path("rates").path(fromCurrency).asDouble();
			return toCurrencyRate / fromCurrencyRate;
		} catch (Exception e) {
			System.out.println("Kurs konnte nicht geladen werden: " + e.getMessage());
			return 0;
		}
	}
}