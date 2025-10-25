package com.example.demo;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class WeatherController {
	
	@Autowired
	private WeatherService weatherService;
	
	@Autowired
	private WeatherRepository weatherRepository;
	
	@Autowired
	private FavoriteCityRepository favoriteCityRepository;
	
	@Autowired
	private WeatherSummaryService weatherSummaryService;
	
	@Autowired
	private WeatherChatbotService weatherChatbotService;
	
	private static final String DEFAULT_USER_ID = "default"; // For single-user app
	
	/**
	 * Display the weather search form with search history
	 * @param model Spring MVC Model
	 * @return The name of the view template
	 */
	@GetMapping("/")
	public String showForm(Model model) {
		// Get all recent searches and filter to get unique cities only
		List<Weather> allSearches = weatherRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
		
		// Filter to get unique cities (keep the most recent search for each city)
		List<Weather> recentSearches = allSearches.stream()
			.collect(Collectors.toMap(
				Weather::getCity, // Key: city name
				weather -> weather, // Value: weather object
				(existing, replacement) -> existing // Keep the first (most recent) occurrence
			))
			.values()
			.stream()
			.sorted((w1, w2) -> {
				// Sort by ID in descending order to maintain recency
				int idx1 = allSearches.indexOf(w1);
				int idx2 = allSearches.indexOf(w2);
				return Integer.compare(idx1, idx2);
			})
			.limit(10) // Limit to 10 unique cities
			.collect(Collectors.toList());
		
		model.addAttribute("recentSearches", recentSearches);
		
		// Get favorite cities
		List<FavoriteCity> favoriteCities = favoriteCityRepository.findByUserId(DEFAULT_USER_ID);
		model.addAttribute("favoriteCities", favoriteCities);
		
		// Get weather data for favorite cities
		List<Weather> favoriteWeatherList = favoriteCities.stream()
			.map(fav -> {
				try {
					return weatherService.getWeatherByCity(fav.getCity());
				} catch (Exception e) {
					return null;
				}
			})
			.filter(weather -> weather != null)
			.collect(Collectors.toList());
		model.addAttribute("favoriteWeather", favoriteWeatherList);
		
		return "index";
	}
	
	/**
	 * Fetch weather data from API and save to MongoDB
	 * @param city The city name from the form
	 * @param model Spring MVC Model
	 * @return The name of the view template
	 */
	@PostMapping("/weather")
	public String getWeather(@RequestParam("city") String city, Model model) {
		// Validate input
		if (city == null || city.trim().isEmpty()) {
			model.addAttribute("success", false);
			model.addAttribute("error", "City name cannot be empty");
			model.addAttribute("errorMessage", "Please enter a valid city name.");
			return "weather-result";
		}
		
		try {
			// Fetch current weather and 5-day forecast from OpenWeatherMap API
			ForecastResponse forecastResponse = weatherService.getWeatherWithForecast(city.trim());
			Weather weather = forecastResponse.getCurrentWeather();
			
			// Save weather data to MongoDB
			Weather savedWeather = weatherRepository.save(weather);
			
			// Generate natural language weather summary
			String weatherSummary = weatherSummaryService.generateWeatherSummary(savedWeather);
			String shortSummary = weatherSummaryService.generateShortSummary(savedWeather);
			
			// Generate personalized clothing and activity suggestions
			WeatherAdvice weatherAdvice = weatherService.getWeatherAdvice(savedWeather);
			
			// Fetch air quality data using coordinates
			AirQuality airQuality = null;
			try {
				airQuality = weatherService.getAirQuality(savedWeather.getLatitude(), savedWeather.getLongitude());
			} catch (Exception e) {
				// If AQI fetch fails, continue without it
				System.err.println("Failed to fetch air quality data: " + e.getMessage());
			}
			
			// Add weather data and forecast to model for display
			model.addAttribute("weather", savedWeather);
			model.addAttribute("forecast", forecastResponse.getForecast());
			model.addAttribute("weatherSummary", weatherSummary);
			model.addAttribute("shortSummary", shortSummary);
			model.addAttribute("weatherAdvice", weatherAdvice);
			model.addAttribute("airQuality", airQuality);
			model.addAttribute("success", true);
			model.addAttribute("message", "Weather data fetched and saved successfully!");
			
		} catch (org.springframework.web.client.HttpClientErrorException.NotFound e) {
			// Handle city not found (404)
			model.addAttribute("success", false);
			model.addAttribute("error", "City not found: " + city);
			model.addAttribute("errorMessage", "Please check the spelling and try again. Make sure to use the English name of the city.");
		} catch (org.springframework.web.client.HttpClientErrorException.Unauthorized e) {
			// Handle invalid API key (401)
			model.addAttribute("success", false);
			model.addAttribute("error", "API authentication failed");
			model.addAttribute("errorMessage", "The OpenWeatherMap API key is invalid or expired. Please check the configuration.");
		} catch (org.springframework.web.client.ResourceAccessException e) {
			// Handle network errors
			model.addAttribute("success", false);
			model.addAttribute("error", "Network error");
			model.addAttribute("errorMessage", "Unable to connect to the weather service. Please check your internet connection.");
		} catch (Exception e) {
			// Handle other errors
			model.addAttribute("success", false);
			model.addAttribute("error", "Failed to fetch weather data for city: " + city);
			model.addAttribute("errorMessage", "An unexpected error occurred: " + e.getMessage());
		}
		
		return "weather-result";
	}
	
	/**
	 * Fetch weather data by geolocation coordinates
	 * @param lat Latitude
	 * @param lon Longitude
	 * @param model Spring MVC Model
	 * @return The name of the view template
	 */
	@GetMapping("/weather/location")
	public String getWeatherByLocation(
			@RequestParam("lat") double lat, 
			@RequestParam("lon") double lon, 
			Model model) {
		try {
			// Fetch current weather and 5-day forecast using coordinates
			ForecastResponse forecastResponse = weatherService.getWeatherWithForecastByCoordinates(lat, lon);
			Weather weather = forecastResponse.getCurrentWeather();
			
			// Save weather data to MongoDB
			Weather savedWeather = weatherRepository.save(weather);
			
			// Generate natural language weather summary
			String weatherSummary = weatherSummaryService.generateWeatherSummary(savedWeather);
			String shortSummary = weatherSummaryService.generateShortSummary(savedWeather);
			
			// Generate personalized clothing and activity suggestions
			WeatherAdvice weatherAdvice = weatherService.getWeatherAdvice(savedWeather);
			
			// Fetch air quality data using coordinates
			AirQuality airQuality = null;
			try {
				airQuality = weatherService.getAirQuality(savedWeather.getLatitude(), savedWeather.getLongitude());
			} catch (Exception e) {
				// If AQI fetch fails, continue without it
				System.err.println("Failed to fetch air quality data: " + e.getMessage());
			}
			
			// Add weather data and forecast to model for display
			model.addAttribute("weather", savedWeather);
			model.addAttribute("forecast", forecastResponse.getForecast());
			model.addAttribute("weatherSummary", weatherSummary);
			model.addAttribute("shortSummary", shortSummary);
			model.addAttribute("weatherAdvice", weatherAdvice);
			model.addAttribute("airQuality", airQuality);
			model.addAttribute("success", true);
			model.addAttribute("message", "Weather data fetched for your location!");
			
		} catch (Exception e) {
			model.addAttribute("success", false);
			model.addAttribute("error", "Failed to fetch weather data for your location");
			model.addAttribute("errorMessage", e.getMessage());
		}
		
		return "weather-result";
	}
	
	/**
	 * Alternative GET endpoint to fetch weather (can be used for direct URL access)
	 * @param city The city name as query parameter
	 * @param model Spring MVC Model
	 * @return The name of the view template
	 */
	@GetMapping("/weather")
	public String getWeatherByQuery(@RequestParam(value = "city", required = false) String city, Model model) {
		if (city == null || city.trim().isEmpty()) {
			return "redirect:/";
		}
		
		try {
			// Fetch current weather and 5-day forecast from OpenWeatherMap API
			ForecastResponse forecastResponse = weatherService.getWeatherWithForecast(city.trim());
			Weather weather = forecastResponse.getCurrentWeather();
			
			// Save weather data to MongoDB
			Weather savedWeather = weatherRepository.save(weather);
			
			// Generate natural language weather summary
			String weatherSummary = weatherSummaryService.generateWeatherSummary(savedWeather);
			String shortSummary = weatherSummaryService.generateShortSummary(savedWeather);
			
			// Generate personalized clothing and activity suggestions
			WeatherAdvice weatherAdvice = weatherService.getWeatherAdvice(savedWeather);
			
			// Add weather data and forecast to model for display
			model.addAttribute("weather", savedWeather);
			model.addAttribute("forecast", forecastResponse.getForecast());
			model.addAttribute("weatherSummary", weatherSummary);
			model.addAttribute("shortSummary", shortSummary);
			model.addAttribute("weatherAdvice", weatherAdvice);
			model.addAttribute("success", true);
			model.addAttribute("message", "Weather data fetched and saved successfully!");
			
		} catch (org.springframework.web.client.HttpClientErrorException.NotFound e) {
			model.addAttribute("success", false);
			model.addAttribute("error", "City not found: " + city);
			model.addAttribute("errorMessage", "Please check the spelling and try again.");
		} catch (Exception e) {
			model.addAttribute("success", false);
			model.addAttribute("error", "Failed to fetch weather data for city: " + city);
			model.addAttribute("errorMessage", e.getMessage());
		}
		
		return "weather-result";
	}
	
	/**
	 * Get search history from MongoDB
	 * @return List of recent weather searches
	 */
	@GetMapping("/history")
	public String getHistory(Model model) {
		List<Weather> allHistory = weatherRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
		model.addAttribute("history", allHistory);
		
		// Calculate unique cities count
		long uniqueCitiesCount = allHistory.stream()
			.map(Weather::getCity)
			.distinct()
			.count();
		model.addAttribute("uniqueCitiesCount", uniqueCitiesCount);
		
		return "history";
	}
	
	/**
	 * API endpoint for city autocomplete
	 * @param query The partial city name
	 * @return List of matching city names from database
	 */
	@GetMapping("/api/cities")
	@ResponseBody
	public ResponseEntity<List<String>> getCitySuggestions(@RequestParam("query") String query) {
		if (query == null || query.trim().length() < 2) {
			return ResponseEntity.ok(List.of());
		}
		
		// Get unique city names from database that match the query
		List<String> suggestions = weatherRepository.findAll()
			.stream()
			.map(Weather::getCity)
			.distinct()
			.filter(city -> city.toLowerCase().startsWith(query.toLowerCase()))
			.limit(10)
			.collect(Collectors.toList());
		
		return ResponseEntity.ok(suggestions);
	}
	
	/**
	 * Delete a weather record from history
	 * @param id The ID of the weather record
	 * @return Redirect to history page
	 */
	@PostMapping("/delete")
	public String deleteWeatherRecord(@RequestParam("id") String id) {
		weatherRepository.deleteById(id);
		return "redirect:/history";
	}
	
	/**
	 * Add a city to favorites
	 * @param city The city name to add
	 * @return Redirect to homepage
	 */
	@PostMapping("/favorites/add")
	public String addFavorite(@RequestParam("city") String city, Model model) {
		try {
			// Check if city is already a favorite
			if (favoriteCityRepository.findByCityAndUserId(city, DEFAULT_USER_ID).isEmpty()) {
				FavoriteCity favorite = new FavoriteCity(city, DEFAULT_USER_ID);
				favoriteCityRepository.save(favorite);
				System.out.println("Added " + city + " to favorites");
			} else {
				System.out.println(city + " is already in favorites");
			}
		} catch (Exception e) {
			System.err.println("Error adding favorite: " + e.getMessage());
			e.printStackTrace();
		}
		return "redirect:/";
	}
	
	/**
	 * Remove a city from favorites
	 * @param city The city name to remove
	 * @return Redirect to homepage
	 */
	@PostMapping("/favorites/remove")
	public String removeFavorite(@RequestParam("city") String city) {
		try {
			favoriteCityRepository.deleteByCityAndUserId(city, DEFAULT_USER_ID);
			System.out.println("Removed " + city + " from favorites");
		} catch (Exception e) {
			System.err.println("Error removing favorite: " + e.getMessage());
			e.printStackTrace();
		}
		return "redirect:/";
	}
	
	/**
	 * Check if a city is in favorites (API endpoint)
	 * @param city The city name to check
	 * @return JSON response with favorite status
	 */
	@GetMapping("/api/favorites/check")
	@ResponseBody
	public ResponseEntity<Boolean> checkFavorite(@RequestParam("city") String city) {
		boolean isFavorite = favoriteCityRepository.findByCityAndUserId(city, DEFAULT_USER_ID).isPresent();
		return ResponseEntity.ok(isFavorite);
	}
	
	/**
	 * Compare multiple favorite cities side by side
	 * @param model Spring MVC Model
	 * @return The name of the compare view template
	 */
	@GetMapping("/compare")
	public String compareFavorites(Model model) {
		// Get all favorite cities
		List<FavoriteCity> favoriteCities = favoriteCityRepository.findByUserId(DEFAULT_USER_ID);
		
		// Get current weather for all favorite cities
		List<Weather> compareWeather = favoriteCities.stream()
			.map(fav -> {
				try {
					return weatherService.getWeatherByCity(fav.getCity());
				} catch (Exception e) {
					return null;
				}
			})
			.filter(weather -> weather != null)
			.collect(Collectors.toList());
		
		// Calculate statistics
		if (!compareWeather.isEmpty()) {
			double maxTemp = compareWeather.stream()
				.mapToDouble(Weather::getTemperature)
				.max()
				.orElse(0.0);
			
			double minTemp = compareWeather.stream()
				.mapToDouble(Weather::getTemperature)
				.min()
				.orElse(0.0);
			
			double avgTemp = compareWeather.stream()
				.mapToDouble(Weather::getTemperature)
				.average()
				.orElse(0.0);
			
			model.addAttribute("maxTemp", maxTemp);
			model.addAttribute("minTemp", minTemp);
			model.addAttribute("avgTemp", avgTemp);
		}
		
		model.addAttribute("compareWeather", compareWeather);
		model.addAttribute("favoriteCities", favoriteCities);
		
		return "compare";
	}
	
	/**
	 * Chatbot API endpoint - answers weather-related questions
	 * @param question The user's question
	 * @param city Optional city name for context
	 * @return JSON response with chatbot answer
	 */
	@PostMapping("/api/chatbot")
	@ResponseBody
	public ResponseEntity<Map<String, String>> askChatbot(
			@RequestParam("question") String question,
			@RequestParam(value = "city", required = false) String city) {
		
		Map<String, String> response = new HashMap<>();
		
		try {
			Weather weather = null;
			
			// Try to get weather data for the specified city
			if (city != null && !city.trim().isEmpty()) {
				try {
					weather = weatherService.getWeatherByCity(city.trim());
				} catch (Exception e) {
					// If city not found, try to get most recent search
					List<Weather> recent = weatherRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
					if (!recent.isEmpty()) {
						weather = recent.get(0);
					}
				}
			} else {
				// Get most recent weather search
				List<Weather> recent = weatherRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
				if (!recent.isEmpty()) {
					weather = recent.get(0);
				}
			}
			
			// Get chatbot answer
			String answer = weatherChatbotService.answerQuestion(question, weather);
			
			response.put("answer", answer);
			response.put("success", "true");
			
			if (weather != null) {
				response.put("city", weather.getCity());
				response.put("temperature", String.format("%.1f", weather.getTemperature()));
				response.put("description", weather.getDescription());
			}
			
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			response.put("answer", "Sorry, I encountered an error processing your question. Please try again! 😊");
			response.put("success", "false");
			response.put("error", e.getMessage());
			return ResponseEntity.ok(response);
		}
	}
}
