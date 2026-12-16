package Valuta.g5.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

/**
 * Hämtar Landsfakta från countris.dev
 * iggar fält i json svaret som vi inte använder väluta
 * @param alpha2Code
 * @param name
 * @param capital
 * @param region
 * @param flag
 * @param flags
 * @param currencies
 * @param languages
 * @param timezones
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