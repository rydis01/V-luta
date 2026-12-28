package Valuta.g5.weather;

import java.time.LocalDate;
import java.util.List;

public class WeatherClientDemo {
    public static void main(String[] args) {
        WeatherClient client = new WeatherClient();
        // Testning av staden Madrid.
        WeatherResponse response = client.getWeatherDataCity(
                40.4165, -3.7026,
                LocalDate.now(), LocalDate.now().plusDays(7));

        WeatherService service = new WeatherService();

        System.out.println(service.summarize(response));

        System.out.println(response.daily().sunshineDuration());
    }
}