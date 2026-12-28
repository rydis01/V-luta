package Valuta.g5.weather;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;

/**
 * Hämtar väderprognoser från Open-Meteo.
 *
 * Per dag: högsta UV-index och soltid i sekunder.
 *
 * Per timme: lufttemperatur (°C), vind (km/h) och nederbörd (mm).
 */
@Component
public class WeatherClient {

    private final RestClient restClient;

    public WeatherClient() {
        this.restClient = RestClient.builder()
                .baseUrl("https://api.open-meteo.com")
                .build();
    }

    /**
     * Hämtar väderdata för en plats utifrån koordinater.
     *
     * @param startDate första dagen, inräknad
     * @param endDate sista dagen, inräknad
     */
    public WeatherResponse getWeatherDataCity(
            double latitude,
            double longitude,
            LocalDate startDate,
            LocalDate endDate)
    {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/forecast")
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("daily", "uv_index_max,sunshine_duration")
                        .queryParam("hourly", "temperature_2m,wind_speed_10m,precipitation")
                        .queryParam("timezone", "auto")
                        .queryParam("start_date", startDate)
                        .queryParam("end_date", endDate)
                        .build())
                .retrieve()
                .body(WeatherResponse.class);
    }
}