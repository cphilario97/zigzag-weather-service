package com.christian.zigzag.service.provider;

import com.christian.zigzag.dto.ProviderWeatherResult;

public interface WeatherProvider {

    ProviderWeatherResult getWeather(String city);

}