package com.christian.zigzag.service;

import com.christian.zigzag.dto.ProviderWeatherResult;
import com.christian.zigzag.dto.WeatherResponse;
import com.christian.zigzag.service.provider.OpenWeatherMapProvider;
import com.christian.zigzag.service.provider.WeatherstackProvider;

import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class WeatherService {

	private final WeatherstackProvider weatherstackProvider;
	private final OpenWeatherMapProvider openWeatherMapProvider;

	private WeatherResponse cachedResponse;
	private Instant cacheTime;

	private static final long CACHE_DURATION_SECONDS = 3;

	public WeatherService(WeatherstackProvider weatherStackProvider, OpenWeatherMapProvider openWeatherMapProvider) {
		this.weatherstackProvider = weatherStackProvider;
		this.openWeatherMapProvider = openWeatherMapProvider;
	}

	public synchronized WeatherResponse getWeather(String city) {

		if (isCacheValid()) {
			return cachedResponse;
		}

		try {

			ProviderWeatherResult result = weatherstackProvider.getWeather(city);

			return updateCache(result);

		} catch (Exception weatherStackException) {

		    weatherStackException.printStackTrace();

		    try {

		        ProviderWeatherResult result =
		                openWeatherMapProvider.getWeather(city);

		        return updateCache(result);

		    } catch (Exception openWeatherException) {

		        openWeatherException.printStackTrace();

		        if (cachedResponse != null) {
		            return cachedResponse;
		        }

		        throw new RuntimeException(
		                "All weather providers are unavailable."
		        );
		    }
		}
	}

	private boolean isCacheValid() {

		return cachedResponse != null && cacheTime != null
				&& cacheTime.plusSeconds(CACHE_DURATION_SECONDS).isAfter(Instant.now());
	}

	private WeatherResponse updateCache(ProviderWeatherResult result) {

		cachedResponse = new WeatherResponse(result.windSpeed(), result.temperatureDegrees());

		cacheTime = Instant.now();

		return cachedResponse;
	}
}