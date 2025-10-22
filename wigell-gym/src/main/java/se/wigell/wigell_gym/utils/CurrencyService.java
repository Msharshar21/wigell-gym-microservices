package se.wigell.wigell_gym.utils;

import org.springframework.web.client.RestClient;
import java.util.Map;

public class CurrencyService {


    private static final String API_URL = "https://api.exchangerate.host/latest?base=SEK&symbols=EUR";


    private static double lastRate = 0.09;


    private static long lastFetchedTime = 0;

    private static final long CACHE_DURATION_MS = 3600 * 1000;

    public static double convertSekToEur(double sekAmount) {
        double rate = getCurrentRate();
        return sekAmount * rate;
    }

    private static double getCurrentRate() {
        long now = System.currentTimeMillis();


        if (now - lastFetchedTime > CACHE_DURATION_MS) {
            try {
                RestClient restClient = RestClient.create();
                Map<String, Object> response = restClient.get()
                        .uri(API_URL)
                        .retrieve()
                        .body(Map.class);

                if (response != null && response.containsKey("rates")) {
                    Map<String, Double> rates = (Map<String, Double>) response.get("rates");
                    double newRate = rates.get("EUR");


                    lastRate = newRate;
                    lastFetchedTime = now;
                    System.out.println("[CurrencyConverter] Updated rate from API: " + newRate);
                }
            } catch (Exception e) {
                System.err.println("[CurrencyConverter] Failed to fetch rate, using last known: " + lastRate);
            }
        }

        return lastRate;
    }
}
