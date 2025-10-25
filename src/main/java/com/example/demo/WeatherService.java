package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.time.Instant;
import java.time.ZoneId;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class WeatherService {
	
	@Value("${openweathermap.api.key:your_api_key_here}")
	private String apiKey;
	
	@Value("${openweathermap.api.url:https://api.openweathermap.org/data/2.5/weather}")
	private String apiUrl;
	
	@Value("${openweathermap.forecast.url:https://api.openweathermap.org/data/2.5/forecast}")
	private String forecastApiUrl;
	
	private final RestTemplate restTemplate;
	private final ObjectMapper objectMapper;
	
	public WeatherService() {
		this.restTemplate = new RestTemplate();
		this.objectMapper = new ObjectMapper();
	}
	
	/**
	 * Fetches weather data for a given city from OpenWeatherMap API
	 * @param city The name of the city
	 * @return Weather object containing weather information
	 * @throws RuntimeException if the API call fails
	 */
	public Weather getWeatherByCity(String city) {
		try {
			// Build the API URL with query parameters
			String url = UriComponentsBuilder.fromHttpUrl(apiUrl)
					.queryParam("q", city)
					.queryParam("appid", apiKey)
					.queryParam("units", "metric") // Use metric units (Celsius)
					.toUriString();
			
			// Make the API call
			String response = restTemplate.getForObject(url, String.class);
			
			// Parse the JSON response
			JsonNode root = objectMapper.readTree(response);
			
			// Extract data from the JSON response
			String cityName = root.path("name").asText();
			double temperature = root.path("main").path("temp").asDouble();
			double humidity = root.path("main").path("humidity").asDouble();
			String description = root.path("weather").get(0).path("description").asText();
			String icon = root.path("weather").get(0).path("icon").asText();
			
			// Extract coordinates
			double latitude = root.path("coord").path("lat").asDouble();
			double longitude = root.path("coord").path("lon").asDouble();
			
			// Extract sunrise and sunset times (Unix timestamps)
			long sunriseTimestamp = root.path("sys").path("sunrise").asLong();
			long sunsetTimestamp = root.path("sys").path("sunset").asLong();
			
			// Get timezone offset from API (in seconds)
			int timezoneOffset = root.path("timezone").asInt();
			
			// Convert timestamps to local time strings with timezone offset
			DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
			String sunrise = LocalDateTime.ofInstant(
				Instant.ofEpochSecond(sunriseTimestamp + timezoneOffset), 
				ZoneId.of("UTC")
			).format(timeFormatter);
			
			String sunset = LocalDateTime.ofInstant(
				Instant.ofEpochSecond(sunsetTimestamp + timezoneOffset), 
				ZoneId.of("UTC")
			).format(timeFormatter);
			
			// Create and return Weather object with coordinates
			return new Weather(cityName, temperature, humidity, description, icon, sunrise, sunset, latitude, longitude);
			
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch weather data for city: " + city, e);
		}
	}
	
	/**
	 * Fetches weather data by city name and country code
	 * @param city The name of the city
	 * @param countryCode The ISO 3166 country code (e.g., "US", "GB", "IN")
	 * @return Weather object containing weather information
	 */
	public Weather getWeatherByCityAndCountry(String city, String countryCode) {
		String cityQuery = city + "," + countryCode;
		return getWeatherByCity(cityQuery);
	}
	
	/**
	 * Fetches weather data using geographic coordinates (latitude and longitude)
	 * @param lat Latitude
	 * @param lon Longitude
	 * @return Weather object containing weather information
	 * @throws RuntimeException if the API call fails
	 */
	public Weather getWeatherByCoordinates(double lat, double lon) {
		try {
			// Build the API URL with coordinate query parameters
			String url = UriComponentsBuilder.fromHttpUrl(apiUrl)
					.queryParam("lat", lat)
					.queryParam("lon", lon)
					.queryParam("appid", apiKey)
					.queryParam("units", "metric") // Use metric units (Celsius)
					.toUriString();
			
			// Make the API call
			String response = restTemplate.getForObject(url, String.class);
			
			// Parse the JSON response
			JsonNode root = objectMapper.readTree(response);
			
			// Extract data from the JSON response
			String cityName = root.path("name").asText();
			double temperature = root.path("main").path("temp").asDouble();
			double humidity = root.path("main").path("humidity").asDouble();
			String description = root.path("weather").get(0).path("description").asText();
			String icon = root.path("weather").get(0).path("icon").asText();
			
			// Extract sunrise and sunset times (Unix timestamps)
			long sunriseTimestamp = root.path("sys").path("sunrise").asLong();
			long sunsetTimestamp = root.path("sys").path("sunset").asLong();
			
			// Get timezone offset from API (in seconds)
			int timezoneOffset = root.path("timezone").asInt();
			
			// Convert timestamps to local time strings with timezone offset
			DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
			String sunrise = LocalDateTime.ofInstant(
				Instant.ofEpochSecond(sunriseTimestamp + timezoneOffset), 
				ZoneId.of("UTC")
			).format(timeFormatter);
			
			String sunset = LocalDateTime.ofInstant(
				Instant.ofEpochSecond(sunsetTimestamp + timezoneOffset), 
				ZoneId.of("UTC")
			).format(timeFormatter);
			
			// Create and return Weather object with coordinates
			return new Weather(cityName, temperature, humidity, description, icon, sunrise, sunset, lat, lon);
			
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch weather data for coordinates: " + lat + ", " + lon, e);
		}
	}
	
	/**
	 * Fetches both current weather and 5-day forecast using coordinates
	 * @param lat Latitude
	 * @param lon Longitude
	 * @return ForecastResponse object containing current weather and 5-day forecast
	 * @throws RuntimeException if the API call fails
	 */
	public ForecastResponse getWeatherWithForecastByCoordinates(double lat, double lon) {
		try {
			// Fetch current weather using coordinates
			Weather currentWeather = getWeatherByCoordinates(lat, lon);
			
			// Fetch 5-day forecast using coordinates
			List<ForecastDay> forecast = getFiveDayForecastByCoordinates(lat, lon);
			
			// Combine into ForecastResponse
			return new ForecastResponse(currentWeather, forecast);
			
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch weather forecast for coordinates: " + lat + ", " + lon, e);
		}
	}
	
	/**
	 * Fetches 5-day weather forecast using coordinates from OpenWeatherMap API
	 * @param lat Latitude
	 * @param lon Longitude
	 * @return List of ForecastDay objects containing daily forecast information
	 * @throws RuntimeException if the API call fails
	 */
	private List<ForecastDay> getFiveDayForecastByCoordinates(double lat, double lon) {
		try {
			// Build the API URL with coordinate query parameters
			String url = UriComponentsBuilder.fromHttpUrl(forecastApiUrl)
					.queryParam("lat", lat)
					.queryParam("lon", lon)
					.queryParam("appid", apiKey)
					.queryParam("units", "metric") // Use metric units (Celsius)
					.toUriString();
			
			// Make the API call
			String response = restTemplate.getForObject(url, String.class);
			
			// Parse the JSON response
			JsonNode root = objectMapper.readTree(response);
			JsonNode list = root.path("list");
			
			// Group forecasts by date and calculate daily min/max temperatures
			Map<LocalDate, List<JsonNode>> forecastsByDate = new HashMap<>();
			
			for (JsonNode forecast : list) {
				long timestamp = forecast.path("dt").asLong();
				LocalDate date = Instant.ofEpochSecond(timestamp)
						.atZone(ZoneId.systemDefault())
						.toLocalDate();
				
				forecastsByDate.computeIfAbsent(date, k -> new ArrayList<>()).add(forecast);
			}
			
			// Convert to ForecastDay objects (limit to 5 days)
			return forecastsByDate.entrySet().stream()
					.sorted(Map.Entry.comparingByKey())
					.limit(5)
					.map(entry -> {
						LocalDate date = entry.getKey();
						List<JsonNode> forecasts = entry.getValue();
						
						// Calculate min and max temperatures for the day
						double tempMin = forecasts.stream()
								.mapToDouble(f -> f.path("main").path("temp_min").asDouble())
								.min()
								.orElse(0.0);
						
						double tempMax = forecasts.stream()
								.mapToDouble(f -> f.path("main").path("temp_max").asDouble())
								.max()
								.orElse(0.0);
						
						// Calculate average humidity
						double avgHumidity = forecasts.stream()
								.mapToDouble(f -> f.path("main").path("humidity").asDouble())
								.average()
								.orElse(0.0);
						
						// Get the most common weather description (use midday forecast)
						JsonNode middayForecast = forecasts.get(forecasts.size() / 2);
						String description = middayForecast.path("weather").get(0).path("description").asText();
						String icon = middayForecast.path("weather").get(0).path("icon").asText();
						
						return new ForecastDay(date, tempMin, tempMax, avgHumidity, description, icon);
					})
					.collect(Collectors.toList());
			
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch forecast data for coordinates: " + lat + ", " + lon, e);
		}
	}
	
	/**
	 * Fetches both current weather and 5-day forecast for a given city
	 * @param city The name of the city
	 * @return ForecastResponse object containing current weather and 5-day forecast
	 * @throws RuntimeException if the API call fails
	 */
	public ForecastResponse getWeatherWithForecast(String city) {
		try {
			// Fetch current weather
			Weather currentWeather = getWeatherByCity(city);
			
			// Fetch 5-day forecast
			List<ForecastDay> forecast = getFiveDayForecast(city);
			
			// Combine into ForecastResponse
			return new ForecastResponse(currentWeather, forecast);
			
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch weather forecast for city: " + city, e);
		}
	}
	
	/**
	 * Fetches 5-day weather forecast for a given city from OpenWeatherMap API
	 * @param city The name of the city
	 * @return List of ForecastDay objects containing daily forecast information
	 * @throws RuntimeException if the API call fails
	 */
	private List<ForecastDay> getFiveDayForecast(String city) {
		try {
			// Build the API URL with query parameters
			String url = UriComponentsBuilder.fromHttpUrl(forecastApiUrl)
					.queryParam("q", city)
					.queryParam("appid", apiKey)
					.queryParam("units", "metric") // Use metric units (Celsius)
					.toUriString();
			
			// Make the API call
			String response = restTemplate.getForObject(url, String.class);
			
			// Parse the JSON response
			JsonNode root = objectMapper.readTree(response);
			JsonNode list = root.path("list");
			
			// Group forecasts by date and calculate daily min/max temperatures
			Map<LocalDate, List<JsonNode>> forecastsByDate = new HashMap<>();
			
			for (JsonNode forecast : list) {
				long timestamp = forecast.path("dt").asLong();
				LocalDate date = Instant.ofEpochSecond(timestamp)
						.atZone(ZoneId.systemDefault())
						.toLocalDate();
				
				forecastsByDate.computeIfAbsent(date, k -> new ArrayList<>()).add(forecast);
			}
			
			// Convert to ForecastDay objects (limit to 5 days)
			return forecastsByDate.entrySet().stream()
					.sorted(Map.Entry.comparingByKey())
					.limit(5)
					.map(entry -> {
						LocalDate date = entry.getKey();
						List<JsonNode> forecasts = entry.getValue();
						
						// Calculate min and max temperatures for the day
						double tempMin = forecasts.stream()
								.mapToDouble(f -> f.path("main").path("temp_min").asDouble())
								.min()
								.orElse(0.0);
						
						double tempMax = forecasts.stream()
								.mapToDouble(f -> f.path("main").path("temp_max").asDouble())
								.max()
								.orElse(0.0);
						
						// Calculate average humidity
						double avgHumidity = forecasts.stream()
								.mapToDouble(f -> f.path("main").path("humidity").asDouble())
								.average()
								.orElse(0.0);
						
						// Get the most common weather description (use midday forecast)
						JsonNode middayForecast = forecasts.get(forecasts.size() / 2);
						String description = middayForecast.path("weather").get(0).path("description").asText();
						String icon = middayForecast.path("weather").get(0).path("icon").asText();
						
						return new ForecastDay(date, tempMin, tempMax, avgHumidity, description, icon);
					})
					.collect(Collectors.toList());
			
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch forecast data for city: " + city, e);
		}
	}
	
	/**
	 * Generates personalized clothing and activity suggestions based on weather conditions
	 * @param weather The Weather object containing temperature, humidity, and description
	 * @return WeatherAdvice object with clothing and activity recommendations
	 */
	public WeatherAdvice getWeatherAdvice(Weather weather) {
		StringBuilder clothing = new StringBuilder();
		StringBuilder activities = new StringBuilder();
		
		double temperature = weather.getTemperature();
		double humidity = weather.getHumidity();
		String description = weather.getDescription().toLowerCase();
		
		// ===== CLOTHING RECOMMENDATIONS =====
		
		// Temperature-based clothing
		if (temperature < 0) {
			clothing.append("❄️ Heavy winter coat, thermal layers, gloves, hat, and scarf required.\n");
			clothing.append("🧤 Insulated boots with good grip for icy conditions.\n");
		} else if (temperature < 10) {
			clothing.append("🧥 Warm jacket or sweater essential.\n");
			clothing.append("🧣 Scarf and gloves recommended.\n");
			clothing.append("👖 Long pants or jeans.\n");
		} else if (temperature < 15) {
			clothing.append("🧥 Light jacket or windbreaker recommended.\n");
			clothing.append("👖 Long pants or jeans.\n");
		} else if (temperature < 20) {
			clothing.append("👕 T-shirt or light sweater suitable.\n");
			clothing.append("👖 Jeans or casual pants.\n");
		} else if (temperature < 25) {
			clothing.append("👕 Light t-shirt or short-sleeved shirt.\n");
			clothing.append("👖 Shorts or light pants.\n");
			clothing.append("😎 Sunglasses recommended.\n");
		} else if (temperature < 30) {
			clothing.append("👕 Light, breathable cotton t-shirt.\n");
			clothing.append("🩳 Shorts preferred.\n");
			clothing.append("🕶️ Sunglasses and hat essential.\n");
		} else {
			clothing.append("👕 Minimal, lightweight, breathable clothing.\n");
			clothing.append("🩳 Shorts or lightweight pants.\n");
			clothing.append("🧢 Hat and sunglasses mandatory.\n");
			clothing.append("🕶️ Consider light-colored, loose-fitting clothes.\n");
		}
		
		// Humidity-based adjustments
		if (humidity > 80) {
			clothing.append("💦 High humidity detected! Wear moisture-wicking fabrics.\n");
			clothing.append("👕 Avoid heavy, thick materials.\n");
		}
		
		// Weather condition-based clothing
		if (description.contains("rain") || description.contains("drizzle")) {
			clothing.append("🌧️ Waterproof or water-resistant jacket essential.\n");
		}
		
		if (description.contains("snow")) {
			clothing.append("❄️ Waterproof winter coat and snow boots recommended.\n");
		}
		
		if (description.contains("storm") || description.contains("thunderstorm")) {
			clothing.append("⛈️ Waterproof outer layer and secure footwear.\n");
		}
		
		if (description.contains("wind")) {
			clothing.append("💨 Wind-resistant jacket or windbreaker.\n");
		}
		
		// ===== ACTIVITY RECOMMENDATIONS =====
		
		// Temperature-based activities
		if (temperature < 0) {
			activities.append("⛷️ Perfect weather for skiing or ice skating.\n");
			activities.append("⛸️ Indoor activities like museums, shopping malls recommended.\n");
			activities.append("❌ Avoid prolonged outdoor activities.\n");
		} else if (temperature < 10) {
			activities.append("🚴 Great for hiking or cycling at a moderate pace.\n");
			activities.append("🏃 Good weather for running with proper layers.\n");
			activities.append("☕ Perfect for outdoor cafes with hot drinks.\n");
		} else if (temperature < 15) {
			activities.append("🚶 Enjoy a pleasant walk or light outdoor activities.\n");
			activities.append("📸 Perfect weather for photography.\n");
			activities.append("🎣 Good conditions for fishing.\n");
		} else if (temperature < 20) {
			activities.append("🧘 Ideal for yoga or meditation outdoors.\n");
			activities.append("🚴 Great for cycling or leisurely walks.\n");
			activities.append("🎾 Perfect weather for sports like tennis or basketball.\n");
		} else if (temperature < 25) {
			activities.append("🏊 Perfect weather for swimming or water sports.\n");
			activities.append("🧗 Rock climbing or hiking recommended.\n");
			activities.append("🏖️ Beach activities ideal.\n");
		} else if (temperature < 30) {
			activities.append("🏊 Excellent for water sports and swimming.\n");
			activities.append("🏋️ Early morning or evening outdoor workouts recommended.\n");
			activities.append("🍺 Picnics or outdoor gatherings with shade.\n");
		} else {
			activities.append("🏊 Swimming or water park highly recommended.\n");
			activities.append("❌ Avoid strenuous outdoor activities during peak heat.\n");
			activities.append("☀️ Stay hydrated! Indoor air-conditioned activities preferred.\n");
			activities.append("🌙 Plan outdoor activities for early morning or evening.\n");
		}
		
		// Humidity-based activity adjustments
		if (humidity > 80 && temperature > 20) {
			activities.append("💧 High humidity! Slow down your pace during outdoor activities.\n");
			activities.append("💧 Indoor activities recommended to avoid excessive sweating.\n");
		}
		
		// Weather condition-based activities
		if (description.contains("rain")) {
			activities.append("🌧️ Indoor activities recommended (cinema, museums, libraries).\n");
			activities.append("☔ If going out: bring umbrella, wear waterproof gear.\n");
			activities.append("🎮 Cozy indoor activities like gaming or reading.\n");
		} else if (description.contains("drizzle")) {
			activities.append("🌦️ Light drizzle: walks possible with water-resistant jacket.\n");
			activities.append("☔ Carry an umbrella for comfort.\n");
		}
		
		if (description.contains("snow")) {
			activities.append("⛄ Snow activities: sledding, snowman building, skiing.\n");
			activities.append("🎿 Winter sports recommended if you enjoy cold weather.\n");
		}
		
		if (description.contains("storm") || description.contains("thunderstorm")) {
			activities.append("⛈️ Stay indoors! Thunderstorms are dangerous.\n");
			activities.append("❌ Avoid outdoor activities until storm passes.\n");
			activities.append("🏠 Perfect time for indoor hobbies.\n");
		}
		
		if (description.contains("clear") || description.contains("sunny")) {
			activities.append("☀️ Gorgeous day! Perfect for any outdoor activity.\n");
			activities.append("🌞 Don't forget sunscreen (SPF 30+).\n");
		}
		
		if (description.contains("cloud")) {
			activities.append("☁️ Overcast but no rain expected.\n");
			activities.append("🚶 Good time for outdoor activities.\n");
		}
		
		// Create and return WeatherAdvice object
		return new WeatherAdvice(clothing.toString(), activities.toString());
	}
	
	/**
	 * Fetches air quality data for given coordinates from OpenWeather Air Pollution API
	 * @param lat Latitude
	 * @param lon Longitude
	 * @return AirQuality object containing AQI level, description, and category
	 * @throws RuntimeException if the API call fails
	 */
	public AirQuality getAirQuality(double lat, double lon) {
		try {
			// Build the API URL for Air Pollution API
			String airPollutionUrl = "https://api.openweathermap.org/data/2.5/air_pollution";
			String url = UriComponentsBuilder.fromHttpUrl(airPollutionUrl)
					.queryParam("lat", lat)
					.queryParam("lon", lon)
					.queryParam("appid", apiKey)
					.toUriString();
			
			// Make the API call
			String response = restTemplate.getForObject(url, String.class);
			
			// Parse the JSON response
			JsonNode root = objectMapper.readTree(response);
			JsonNode list = root.path("list").get(0);
			
			// Extract AQI value (1-5 scale from OpenWeather)
			int aqi = list.path("main").path("aqi").asInt();
			
			// Extract pollutant concentrations
			JsonNode components = list.path("components");
			double co = components.path("co").asDouble();
			double no2 = components.path("no2").asDouble();
			double o3 = components.path("o3").asDouble();
			double pm2_5 = components.path("pm2_5").asDouble();
			double pm10 = components.path("pm10").asDouble();
			
			// Map AQI to level, description, and color
			String level;
			String description;
			String color;
			String colorHex;
			
			switch (aqi) {
				case 1:
					level = "Good";
					description = "Air quality is satisfactory, and air pollution poses little or no risk.";
					color = "green";
					colorHex = "#28a745";
					break;
				case 2:
					level = "Fair";
					description = "Air quality is acceptable. However, there may be a risk for some people, particularly those who are unusually sensitive to air pollution.";
					color = "yellow";
					colorHex = "#ffc107";
					break;
				case 3:
					level = "Moderate";
					description = "Members of sensitive groups may experience health effects. The general public is less likely to be affected.";
					color = "orange";
					colorHex = "#fd7e14";
					break;
				case 4:
					level = "Poor";
					description = "Some members of the general public may experience health effects; members of sensitive groups may experience more serious health effects.";
					color = "red";
					colorHex = "#dc3545";
					break;
				case 5:
					level = "Very Poor";
					description = "Health alert: The risk of health effects is increased for everyone. Avoid outdoor activities.";
					color = "purple";
					colorHex = "#6f42c1";
					break;
				default:
					level = "Unknown";
					description = "Air quality data is not available.";
					color = "gray";
					colorHex = "#6c757d";
					break;
			}
			
			// Create and return AirQuality object
			return new AirQuality(aqi, level, description, color, colorHex, co, no2, o3, pm2_5, pm10);
			
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch air quality data for coordinates: " + lat + ", " + lon, e);
		}
	}
}
