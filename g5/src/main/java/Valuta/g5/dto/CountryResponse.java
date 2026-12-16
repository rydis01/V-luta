package Valuta.g5.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

/**
 * Representerar landsfakta som hämtas från countries.dev API.
 * ignorerar extra fält i JSON-svaret som vi inte använder
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record CountryResponse(
        String alpha2Code,
        String name,
        String capital,
        String region,
        String flag,
        Flags flags,
        List<Currency> currencies,
        List<Language> languages,
        List<String> timezones
) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Flags(String png, String svg) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Currency(String code, String name, String symbol) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Language(String name, String nativeName) {}
}