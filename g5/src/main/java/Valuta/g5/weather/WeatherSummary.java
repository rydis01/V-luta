package Valuta.g5.weather;

public record WeatherSummary(
    double averageTemperature,
    double averageRainfallPerDay,
    double averageSunHoursPerDay,
    double averageWind,
    double averageUV ) {
}
