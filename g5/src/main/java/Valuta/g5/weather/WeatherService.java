package Valuta.g5.weather;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class WeatherService {

    private boolean isDaytime(LocalDateTime time) {
        int hour = time.getHour();
        return hour >= 8 && hour <= 20;
    }

    private double daytimeAverage(List<LocalDateTime> times, List<Double> values) {
        double sum = 0;
        int count = 0;

        for (int i = 0; i < times.size(); i++) {
            if (isDaytime(times.get(i))){
                sum+= values.get(i);
                count++;
            }
        }

        return sum / count;
    }
}