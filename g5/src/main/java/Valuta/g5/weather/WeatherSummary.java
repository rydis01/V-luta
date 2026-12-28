package Valuta.g5.weather;

/**
 * Sammanfattar vädret för en hel resa.
 *
 * @param averageTemperature snitt dagtid (08–20), i °C
 * @param averageRainPerDay nederbörd dagtid, i mm per dag
 * @param averageSunHoursPerDay soltimmar per dag
 * @param averageWind snitt dagtid, i km/h
 * @param averageUV snitt av dagarnas högsta UV-index
 */

public record WeatherSummary(
        double averageTemperature,
        double averageRainPerDay,
        double averageSunHoursPerDay,
        double averageWind,
        double averageUV
    ) {
}