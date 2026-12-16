package Valuta.g5.client;

import Valuta.g5.dto.CountryResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * Hämtar landsfakta från countries.dev
 */
@Component
public class CountryClient {

    private final RestClient restClient;

    public CountryClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://countries.dev")
                .build();
    }

    /**
     * Hämtar data för ett land utifrån landskod (t.ex GB eller JP
     * @param alpha2Code
     * @return
     */
    public CountryResponse getCountry(String alpha2Code) {
        return restClient.get()
                .uri("/alpha/{code}", alpha2Code.toUpperCase())
                .retrieve()
                .body(CountryResponse.class);
    }
}