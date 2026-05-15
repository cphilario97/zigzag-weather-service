package com.christian.zigzag.controller;

import com.christian.zigzag.dto.WeatherResponse;
import com.christian.zigzag.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

	private final WeatherService weatherService;

	public WeatherController(WeatherService weatherService) {
		this.weatherService = weatherService;
	}

	@GetMapping("/v1/weather")
	public WeatherResponse getWeather(@RequestParam(defaultValue = "melbourne") String city) {

		return weatherService.getWeather(city);
	}
}