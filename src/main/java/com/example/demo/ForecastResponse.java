package com.example.demo;

import java.util.List;

public class ForecastResponse {
	
	private Weather currentWeather;
	private List<ForecastDay> forecast;
	
	// Default constructor
	public ForecastResponse() {
	}
	
	// Parameterized constructor
	public ForecastResponse(Weather currentWeather, List<ForecastDay> forecast) {
		this.currentWeather = currentWeather;
		this.forecast = forecast;
	}
	
	// Getters and Setters
	public Weather getCurrentWeather() {
		return currentWeather;
	}
	
	public void setCurrentWeather(Weather currentWeather) {
		this.currentWeather = currentWeather;
	}
	
	public List<ForecastDay> getForecast() {
		return forecast;
	}
	
	public void setForecast(List<ForecastDay> forecast) {
		this.forecast = forecast;
	}
	
	@Override
	public String toString() {
		return "ForecastResponse [currentWeather=" + currentWeather + ", forecast=" + forecast + "]";
	}
}
