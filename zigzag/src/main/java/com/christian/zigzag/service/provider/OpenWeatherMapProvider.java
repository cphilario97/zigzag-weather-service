package com.christian.zigzag.service.provider;

import com.christian.zigzag.dto.ProviderWeatherResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
public class OpenWeatherMapProvider implements WeatherProvider {

	private final RestClient restClient;

	@Value("${weather.openweathermap.url}")
	private String openWeatherUrl;

	@Value("${weather.openweathermap.api-key}")
	private String apiKey;

	public OpenWeatherMapProvider(RestClient restClient) {
		this.restClient = restClient;
	}

	@Override
	@SuppressWarnings("unchecked")
	public ProviderWeatherResult getWeather(String city) {

		Map<String, Object> response = restClient.get()
				.uri(openWeatherUrl + "?q={city},AU&appid={key}&units=metric", city, apiKey).retrieve().body(Map.class);

		Map<String, Object> main = (Map<String, Object>) response.get("main");

		Map<String, Object> wind = (Map<String, Object>) response.get("wind");

		int temperature = ((Number) main.get("temp")).intValue();

		int windSpeed = ((Number) wind.get("speed")).intValue();

		return new ProviderWeatherResult(windSpeed, temperature);
	}
}