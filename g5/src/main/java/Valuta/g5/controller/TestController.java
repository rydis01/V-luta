package Valuta.g5.controller;

import Valuta.g5.client.CountryClient;
import Valuta.g5.dto.CountryResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//Tillfällig controller för att testa våra externa API-klienter i webbläsaren.Tas bort när de riktiga endpointsen för Väluta

@RestController
@RequestMapping("/api/test")
public class TestController {

    private final CountryClient countryClient;

    public TestController(CountryClient countryClient) {
        this.countryClient = countryClient;
    }

    /**
     * Tar emot ett get med en landskod t.ex. /api/test/country/GB
     * och returnerar landsfakta som JSON.
     */
    @GetMapping("/country/{code}")
    public CountryResponse testCountry(@PathVariable String code) {
        return countryClient.getCountry(code);
    }
}