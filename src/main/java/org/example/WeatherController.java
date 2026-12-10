
package org.example;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api")
public class WeatherController {

    private final RestTemplate restTemplate = new RestTemplate();


    @GetMapping("/weather")
    public String getWeather(@RequestParam String city) {

        try {

            String encodedCity = URLEncoder.encode(
                    city,
                    StandardCharsets.UTF_8
            );


            String geocodingUrl =
                    "https://geocoding-api.open-meteo.com/v1/search"
                            + "?name=" + encodedCity
                            + "&count=1&language=en&format=json";

            String locationResponse =
                    restTemplate.getForObject(
                            geocodingUrl,
                            String.class
                    );


            if (locationResponse == null
                    || !locationResponse.contains("\"results\"")) {

                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "City not found"
                );
            }

            // Extract latitude and longitude from JSON
            com.fasterxml.jackson.databind.JsonNode location =
                    new com.fasterxml.jackson.databind.ObjectMapper()
                            .readTree(locationResponse);

            com.fasterxml.jackson.databind.JsonNode results =
                    location.path("results");

            if (!results.isArray() || results.isEmpty()) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "City not found"
                );
            }

            double latitude =
                    results.get(0).path("latitude").asDouble();

            double longitude =
                    results.get(0).path("longitude").asDouble();


            String weatherUrl =
                    "https://api.open-meteo.com/v1/forecast"
                            + "?latitude=" + latitude
                            + "&longitude=" + longitude
                            + "&current=temperature_2m,relative_humidity_2m,"
                            + "apparent_temperature,wind_speed_10m,weather_code"
                            + "&timezone=auto";


            return restTemplate.getForObject(
                    weatherUrl,
                    String.class
            );

        } catch (ResponseStatusException exception) {

            throw exception;

        } catch (Exception exception) {

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Unable to retrieve weather information"
            );
        }
    }
}