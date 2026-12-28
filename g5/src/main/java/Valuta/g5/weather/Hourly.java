package Valuta.g5.weather;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.List;

public record Hourly(
        List<LocalDateTime> time,

        @JsonProperty("temperature_2m")
        List<Double> temperature,

        @JsonProperty("wind_speed_10m")
        List<Double> windSpeed,

        List<Double> precipitation // Total (rain + showers + snow) according to Open-Meteo
) {
}
