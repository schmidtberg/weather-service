package myapp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class WeatherService {
    private final WebClient webClient;

    public WeatherService(@Value("${yandex.weather.api.key}") String apiKey) {
        this.webClient = WebClient.builder()
                .baseUrl("https://api.weather.yandex.ru/v2/forecast")
                .defaultHeader(HttpHeaders.CONTENT_TYPE, "application/json")
                .defaultHeader("X-Yandex-Weather-Key", apiKey)
                .build();
    }

    public Mono<String> getForecast(double lat, double lon, int limit) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("lat", lat)
                        .queryParam("lon", lon)
                        .queryParam("limit", limit)
                        .build())
                .retrieve()
                .bodyToMono(String.class);
    }
}
