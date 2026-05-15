package com.christian.zigzag.service.provider;

import com.christian.zigzag.dto.ProviderWeatherResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
public class WeatherstackProvider implements WeatherProvider {

	private final RestClient restClient;

	@Value("${weather.weatherstack.url}")
	private String weatherstackUrl;

	@Value("${weather.weatherstack.access-key}")
	private String accessKey;

	public WeatherstackProvider(RestClient restClient) {
		this.restClient = restClient;
	}

	@Override
	@SuppressWarnings("unchecked")
	public ProviderWeatherResult getWeather(String city) {
		Map<String, Object> response = restClient.get()
				.uri(weatherstackUrl + "?access_key={key}&query={city}&units=m", accessKey, city).retrieve()
				.body(Map.class);

		Map<String, Object> current = (Map<String, Object>) response.get("current");

		int temperature = ((Number) current.get("temperature")).intValue();

		int windSpeed = ((Number) current.get("wind_speed")).intValue();

		return new ProviderWeatherResult(windSpeed, temperature);
	}
}