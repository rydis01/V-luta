package Valuta.g5.client;

import Valuta.g5.dto.CountryResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * Hämtar fakta som valutakod, flagga, språk m.m. från countries.dev API.
 */
@Component
public class CountryClient {

    private final RestClient restClient;

    // Spring Boot injicerar RestClient.Builder automatiskt vid uppstart
    public CountryClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://countries.dev")
                .build();
    }

    /**
     * Hämtar data för ett land utifrån landskod t.ex. GB eller JP.
     */
    public CountryResponse getCountry(String alpha2Code) {
        return restClient.get()
                // Gör om landskoden till versaler och stoppar in den i {code}
                .uri("/alpha/{code}", alpha2Code.toUpperCase())
                .retrieve()
                .body(CountryResponse.class);
    }
}