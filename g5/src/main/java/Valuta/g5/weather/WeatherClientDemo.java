package Valuta.g5.weather;

import java.time.LocalDate;

public class WeatherClientDemo {
    public static void main(String[] args) {
        WeatherClient client = new WeatherClient();
        // Testning av staden Madrid.
        WeatherResponse response = client.getWeatherDataCity(
                40.4165, -3.7026,
                LocalDate.now(), LocalDate.now().plusDays(14));

        System.out.println(response);
    }
}