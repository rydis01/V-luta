package Valuta.g5.weather;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;

public record Daily(
        List<LocalDate> time,

        @JsonProperty("uv_index_max")
        List<Double> uvIndexMax,

        @JsonProperty("sunshine_duration")
        List<Double> sunshineDuration
) {
}
