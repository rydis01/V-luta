package Valuta.g5.weather;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Räknar om rådata från Open-Meteo till en sammanfattning av vädret för en resa.
 */
@Service
public class WeatherService {

    private static final double SECONDS_PER_HOUR = 3600;
    private static final int DAY_START_HOUR = 8;
    private static final int DAY_END_HOUR = 20;

    /**
     * Sammanfattar vädret för hela perioden i svaret.
     * Temperatur, vind och nederbörd räknas bara på dagtid,
     * eftersom nattens väder sällan påverkar en turist.
     *
     * @param response väderdata från Open-Meteo
     * @return snittvärden för hela perioden
     */
    public WeatherSummary summarize(WeatherResponse response) {
        Hourly hourly = response.hourly();
        Daily daily = response.daily();

        double averageTemperature = daytimeAverage(hourly.time(), hourly.temperature());
        double averageRainPerDay = averageDaytimeRainPerDay(hourly.time(), hourly.precipitation(), daily.time().size());
        double averageSunHoursPerDay = average(daily.sunshineDuration()) / SECONDS_PER_HOUR;
        double averageWind = daytimeAverage(hourly.time(), hourly.windSpeed());
        double averageUV = average(daily.uvIndexMax());

        return new WeatherSummary(
                averageTemperature,
                averageRainPerDay,
                averageSunHoursPerDay,
                averageWind,
                averageUV);
    }

    /** Snitt per timme, bara dagtid. */
    private double daytimeAverage(List<LocalDateTime> times, List<Double> values) {
        double sum = 0;
        int count = 0;

        for (int i = 0; i < times.size(); i++) {
            if (isDaytime(times.get(i))) {
                sum += values.get(i);
                count++;
            }
        }
        return sum / count;
    }

    /** Nederbörd på dagtid, i snitt per dag (inte per timme). */
    private double averageDaytimeRainPerDay(List<LocalDateTime> times, List<Double> values, int numberOfDays) {
        double sum = 0;

        for (int i = 0; i < times.size(); i++) {
            if (isDaytime(times.get(i))) {
                sum += values.get(i);
            }
        }
        return sum / numberOfDays;
    }

    /** Snitt av alla värden i en list. */
    private double average(List<Double> values) {
        double sum = 0;
        for (Double value : values) {
            sum += value;
        }
        return sum / values.size();
    }

    /** Dagtid är 08–20, båda timmarna inräknade. */
    private boolean isDaytime(LocalDateTime time) {
        int hour = time.getHour();
        return hour >= DAY_START_HOUR && hour <= DAY_END_HOUR;
    }
}