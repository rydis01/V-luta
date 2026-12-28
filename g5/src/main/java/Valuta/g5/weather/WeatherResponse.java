package Valuta.g5.weather;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;


/**
 * Representerar väderfakta som hämtas från Open-Meteo API.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record WeatherResponse(
        @JsonProperty("timezone")
        String timeZone,

        Hourly hourly,

        Daily daily
) {

}