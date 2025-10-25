package com.example.demo;

import org.springframework.stereotype.Service;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * WeatherChatbotService - Rule-based chatbot for answering weather-related questions
 * Provides intelligent responses based on weather data analysis
 */
@Service
public class WeatherChatbotService {
	
	/**
	 * Process a user question and return an intelligent answer based on weather data
	 * @param question The user's question
	 * @param weather The current weather data
	 * @return A helpful, conversational answer
	 */
	public String answerQuestion(String question, Weather weather) {
		if (question == null || question.trim().isEmpty()) {
			return "Please ask me a question about the weather! 😊";
		}
		
		if (weather == null) {
			return "I don't have weather data to answer your question. Please search for a city first! 🌍";
		}
		
		String lowerQuestion = question.toLowerCase().trim();
		
		// Greetings
		if (isGreeting(lowerQuestion)) {
			return generateGreeting(weather);
		}
		
		// Activity-based questions
		if (containsPattern(lowerQuestion, "walk|walking|stroll|jog|jogging|run|running|exercise")) {
			return answerWalkQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "picnic|outdoor|outside|park")) {
			return answerOutdoorQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "umbrella|rain coat|raincoat")) {
			return answerUmbrellaQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "swim|swimming|beach|pool")) {
			return answerSwimQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "bike|biking|cycling|bicycle")) {
			return answerBikingQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "drive|driving|road trip")) {
			return answerDrivingQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "fly|flight|airplane|plane")) {
			return answerFlightQuestion(weather);
		}
		
		// Weather condition questions
		if (containsPattern(lowerQuestion, "will it rain|going to rain|rain today|rain tomorrow|raining")) {
			return answerRainQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "sunny|sun|clear")) {
			return answerSunnyQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "cold|freezing|chilly")) {
			return answerColdQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "hot|warm|heat")) {
			return answerHotQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "windy|wind|breezy")) {
			return answerWindyQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "humid|humidity|muggy")) {
			return answerHumidityQuestion(weather);
		}
		
		// Clothing questions
		if (containsPattern(lowerQuestion, "what to wear|what should i wear|clothing|dress|outfit")) {
			return answerClothingQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "jacket|coat|sweater")) {
			return answerJacketQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "shorts|t-shirt|tshirt")) {
			return answerShortsQuestion(weather);
		}
		
		// General weather questions
		if (containsPattern(lowerQuestion, "how is|how's|what's the weather|weather like")) {
			return describeWeather(weather);
		}
		
		if (containsPattern(lowerQuestion, "temperature|temp|degrees")) {
			return answerTemperatureQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "good day|nice day|beautiful day|pleasant")) {
			return answerGoodDayQuestion(weather);
		}
		
		if (containsPattern(lowerQuestion, "bad weather|terrible weather|awful weather")) {
			return answerBadWeatherQuestion(weather);
		}
		
		// Time-specific questions
		if (containsPattern(lowerQuestion, "sunrise|sunset|dawn|dusk")) {
			return answerSunriseSunsetQuestion(weather);
		}
		
		// Default response with weather summary
		return generateDefaultResponse(weather);
	}
	
	/**
	 * Check if question contains a pattern
	 */
	private boolean containsPattern(String text, String pattern) {
		return Pattern.compile(pattern).matcher(text).find();
	}
	
	/**
	 * Check if message is a greeting
	 */
	private boolean isGreeting(String text) {
		return containsPattern(text, "^(hi|hello|hey|greetings|good morning|good afternoon|good evening)");
	}
	
	/**
	 * Generate personalized greeting based on time and weather
	 */
	private String generateGreeting(Weather weather) {
		LocalTime now = LocalTime.now();
		String timeGreeting;
		
		if (now.isBefore(LocalTime.NOON)) {
			timeGreeting = "Good morning";
		} else if (now.isBefore(LocalTime.of(18, 0))) {
			timeGreeting = "Good afternoon";
		} else {
			timeGreeting = "Good evening";
		}
		
		return String.format("%s! 👋 I'm your weather assistant. Currently in %s, it's %.1f°C with %s. How can I help you today?",
				timeGreeting, weather.getCity(), weather.getTemperature(), weather.getDescription());
	}
	
	/**
	 * Answer walking/jogging questions
	 */
	private String answerWalkQuestion(Weather weather) {
		double temp = weather.getTemperature();
		String desc = weather.getDescription().toLowerCase();
		double humidity = weather.getHumidity();
		
		if (desc.contains("rain") || desc.contains("storm")) {
			return "❌ Not ideal for a walk right now - it's " + weather.getDescription() + 
				   ". Maybe wait for the rain to clear up, or find an indoor walking area! 🌧️";
		}
		
		if (desc.contains("snow") && temp < 0) {
			return "⚠️ It's snowy and quite cold (" + String.format("%.1f°C", temp) + 
				   "). If you do go for a walk, bundle up warmly and watch for icy patches! ❄️";
		}
		
		if (temp > 35) {
			return "🌡️ It's very hot (" + String.format("%.1f°C", temp) + 
				   "). I'd recommend waiting for cooler hours (early morning or evening) to avoid heat exhaustion. Stay hydrated! 💧";
		}
		
		if (temp < 0) {
			return "🥶 It's freezing cold (" + String.format("%.1f°C", temp) + 
				   "). If you go out, dress in warm layers, wear gloves and a hat! Maybe a shorter walk today?";
		}
		
		if (humidity > 80 && temp > 25) {
			return "✅ You can walk, but it's quite humid (" + String.format("%.0f%%", humidity) + 
				   ") and warm. Take it easy, bring water, and maybe choose a shaded route! 💦";
		}
		
		if (temp >= 15 && temp <= 25 && !desc.contains("rain")) {
			return "✅ Perfect weather for a walk! " + String.format("%.1f°C", temp) + 
				   " with " + weather.getDescription() + ". Great time to get some fresh air! 🚶‍♂️";
		}
		
		return "✅ Yes, it's decent for a walk! Currently " + String.format("%.1f°C", temp) + 
			   " with " + weather.getDescription() + ". Enjoy your walk! 🌤️";
	}
	
	/**
	 * Answer outdoor activity questions
	 */
	private String answerOutdoorQuestion(Weather weather) {
		double temp = weather.getTemperature();
		String desc = weather.getDescription().toLowerCase();
		
		if (desc.contains("rain") || desc.contains("storm")) {
			return "❌ Not great for outdoor activities - " + weather.getDescription() + 
				   ". Better to plan indoor activities or reschedule! 🏠";
		}
		
		if (temp < 5) {
			return "🥶 Too cold for comfortable outdoor activities (" + String.format("%.1f°C", temp) + 
				   "). Unless you're into winter sports, I'd suggest staying cozy indoors! ☕";
		}
		
		if (temp > 35) {
			return "🌡️ Too hot for extended outdoor activities (" + String.format("%.1f°C", temp) + 
				   "). If you must go out, seek shade, wear sunscreen, and stay hydrated! 😎";
		}
		
		if (desc.contains("clear") || desc.contains("sunny")) {
			return "✅ Excellent day for outdoor activities! " + String.format("%.1f°C", temp) + 
				   " and " + weather.getDescription() + ". Perfect for a picnic, hiking, or just enjoying nature! ☀️🌳";
		}
		
		return "✅ Good conditions for outdoor activities! " + String.format("%.1f°C", temp) + 
			   " with " + weather.getDescription() + ". Have fun outside! 🎉";
	}
	
	/**
	 * Answer umbrella questions
	 */
	private String answerUmbrellaQuestion(Weather weather) {
		String desc = weather.getDescription().toLowerCase();
		
		if (desc.contains("rain") || desc.contains("drizzle")) {
			return "☂️ Yes, definitely take an umbrella! It's currently " + weather.getDescription() + 
				   " in " + weather.getCity() + ". Better safe than wet! 🌧️";
		}
		
		if (desc.contains("thunder") || desc.contains("storm")) {
			return "⛈️ Absolutely! There's a " + weather.getDescription() + 
				   ". Take an umbrella and maybe stay indoors if possible!";
		}
		
		if (desc.contains("cloud") || desc.contains("overcast")) {
			return "🌥️ It's cloudy but not raining yet. Might be good to carry an umbrella just in case! " +
				   "Current conditions: " + weather.getDescription();
		}
		
		return "☀️ No need for an umbrella! It's " + weather.getDescription() + 
			   ". Enjoy the clear weather! 😊";
	}
	
	/**
	 * Answer swimming questions
	 */
	private String answerSwimQuestion(Weather weather) {
		double temp = weather.getTemperature();
		String desc = weather.getDescription().toLowerCase();
		
		if (temp < 20) {
			return "🥶 Too cold for swimming (" + String.format("%.1f°C", temp) + 
				   "). Unless you're at an indoor heated pool, I'd skip the swim today!";
		}
		
		if (desc.contains("thunder") || desc.contains("storm")) {
			return "⛈️ Absolutely not! There's a " + weather.getDescription() + 
				   ". Swimming during storms is very dangerous! Stay safe indoors. 🚫";
		}
		
		if (temp >= 25 && temp <= 35) {
			return "🏊 Perfect swimming weather! " + String.format("%.1f°C", temp) + 
				   " and " + weather.getDescription() + ". Enjoy the water! Don't forget sunscreen! 🌊☀️";
		}
		
		if (temp > 35) {
			return "🌡️ Very hot (" + String.format("%.1f°C", temp) + 
				   ") - actually a great time to cool off in the water! Just stay hydrated and reapply sunscreen! 💦";
		}
		
		return "🏊 Decent conditions for swimming! " + String.format("%.1f°C", temp) + 
			   ". If you have access to a pool or beach, go for it!";
	}
	
	/**
	 * Answer biking questions
	 */
	private String answerBikingQuestion(Weather weather) {
		double temp = weather.getTemperature();
		String desc = weather.getDescription().toLowerCase();
		
		if (desc.contains("rain") || desc.contains("storm")) {
			return "❌ Not recommended! " + weather.getDescription() + 
				   " can make roads slippery and reduce visibility. Safety first! 🚴‍♂️💦";
		}
		
		if (desc.contains("snow")) {
			return "⚠️ Very risky! Snowy conditions can be dangerous for biking. " +
				   "If you must bike, go slowly and watch for ice! ❄️";
		}
		
		if (temp < 5) {
			return "🥶 Quite cold for biking (" + String.format("%.1f°C", temp) + 
				   "). If you go, wear warm layers and gloves. Short rides only!";
		}
		
		if (temp > 30) {
			return "🌡️ Pretty hot for biking (" + String.format("%.1f°C", temp) + 
				   "). Go early morning or evening, bring lots of water! 💧";
		}
		
		if (temp >= 10 && temp <= 25) {
			return "✅ Great weather for biking! " + String.format("%.1f°C", temp) + 
				   " with " + weather.getDescription() + ". Perfect conditions! Enjoy the ride! 🚴‍♀️";
		}
		
		return "✅ Decent biking conditions! " + String.format("%.1f°C", temp) + 
			   ". Stay safe and enjoy! 🚴";
	}
	
	/**
	 * Answer driving questions
	 */
	private String answerDrivingQuestion(Weather weather) {
		String desc = weather.getDescription().toLowerCase();
		double temp = weather.getTemperature();
		
		if (desc.contains("thunder") || desc.contains("storm")) {
			return "⚠️ Drive with caution! " + weather.getDescription() + 
				   " can reduce visibility. Turn on headlights, reduce speed, and avoid flooded areas! 🚗💦";
		}
		
		if (desc.contains("fog") || desc.contains("mist")) {
			return "⚠️ Be very careful! " + weather.getDescription() + 
				   " severely reduces visibility. Use fog lights, drive slowly, and maintain extra distance! 🌫️";
		}
		
		if (desc.contains("snow") || (desc.contains("ice") && temp < 0)) {
			return "⚠️ Hazardous driving conditions! Snow and ice make roads slippery. " +
				   "Drive slowly, brake gently, and if possible, postpone your trip! ❄️";
		}
		
		if (desc.contains("rain")) {
			return "⚠️ Roads will be wet from the " + weather.getDescription() + 
				   ". Drive carefully, reduce speed, and watch for puddles! 🌧️🚗";
		}
		
		return "✅ Good driving conditions! " + weather.getDescription() + 
			   " at " + String.format("%.1f°C", temp) + ". Have a safe trip! 🚗";
	}
	
	/**
	 * Answer flight questions
	 */
	private String answerFlightQuestion(Weather weather) {
		String desc = weather.getDescription().toLowerCase();
		
		if (desc.contains("thunder") || desc.contains("storm")) {
			return "⚠️ Thunderstorms can cause flight delays or cancellations. " +
				   "Check with your airline for updates! Current conditions: " + weather.getDescription() + " ✈️⛈️";
		}
		
		if (desc.contains("fog") || desc.contains("mist")) {
			return "⚠️ Heavy fog can affect flights. Check your flight status - there might be delays. " +
				   "Currently: " + weather.getDescription() + " 🌫️✈️";
		}
		
		if (desc.contains("snow") || desc.contains("blizzard")) {
			return "⚠️ Snow can impact flights. Many delays/cancellations possible. " +
				   "Stay in touch with your airline! " + weather.getDescription() + " ❄️✈️";
		}
		
		return "✅ Weather looks okay for flying! " + weather.getDescription() + 
			   ". Always check your flight status, but conditions seem good! ✈️";
	}
	
	/**
	 * Answer rain-specific questions
	 */
	private String answerRainQuestion(Weather weather) {
		String desc = weather.getDescription().toLowerCase();
		
		if (desc.contains("rain") || desc.contains("drizzle")) {
			return "🌧️ Yes, it's currently raining in " + weather.getCity() + "! " +
				   "Conditions: " + weather.getDescription() + ". Don't forget your umbrella! ☂️";
		}
		
		if (desc.contains("thunder") || desc.contains("storm")) {
			return "⛈️ Even worse - there's a thunderstorm in " + weather.getCity() + "! " +
				   "Stay indoors if possible and definitely take rain gear if you go out!";
		}
		
		if (desc.contains("cloud") || desc.contains("overcast")) {
			return "🌥️ Not raining right now, but it's " + weather.getDescription() + 
				   ". Might want to carry an umbrella just in case!";
		}
		
		return "☀️ No rain currently! Weather is " + weather.getDescription() + 
			   " in " + weather.getCity() + ". Looking good! 😊";
	}
	
	/**
	 * Answer sunny questions
	 */
	private String answerSunnyQuestion(Weather weather) {
		String desc = weather.getDescription().toLowerCase();
		
		if (desc.contains("clear") || desc.contains("sunny")) {
			return "☀️ Yes! Beautiful sunny weather in " + weather.getCity() + "! " +
				   String.format("%.1f°C", weather.getTemperature()) + " with " + weather.getDescription() + 
				   ". Perfect day! Don't forget sunscreen! 😎";
		}
		
		if (desc.contains("cloud")) {
			return "🌥️ Not exactly sunny - it's " + weather.getDescription() + 
				   " in " + weather.getCity() + ". Some clouds but still pleasant!";
		}
		
		return "🌦️ Not particularly sunny - " + weather.getDescription() + 
			   " in " + weather.getCity() + ". But that's okay, every weather has its charm!";
	}
	
	/**
	 * Answer cold weather questions
	 */
	private String answerColdQuestion(Weather weather) {
		double temp = weather.getTemperature();
		
		if (temp < 0) {
			return "🥶 Yes, it's freezing! " + String.format("%.1f°C", temp) + 
				   " in " + weather.getCity() + ". Bundle up in warm layers! ❄️";
		}
		
		if (temp < 10) {
			return "❄️ Yes, quite chilly! " + String.format("%.1f°C", temp) + 
				   ". You'll definitely want a jacket or coat! 🧥";
		}
		
		if (temp < 15) {
			return "🌡️ A bit cool - " + String.format("%.1f°C", temp) + 
				   ". Light jacket recommended! 😊";
		}
		
		return "🌡️ Not really cold - " + String.format("%.1f°C", temp) + 
			   " is quite comfortable actually! 😊";
	}
	
	/**
	 * Answer hot weather questions
	 */
	private String answerHotQuestion(Weather weather) {
		double temp = weather.getTemperature();
		
		if (temp > 35) {
			return "🔥 Extremely hot! " + String.format("%.1f°C", temp) + 
				   " in " + weather.getCity() + ". Stay hydrated, seek shade, and limit outdoor activities! 💧";
		}
		
		if (temp > 30) {
			return "🌡️ Yes, quite hot! " + String.format("%.1f°C", temp) + 
				   ". Stay cool, drink water, and wear light clothing! ☀️";
		}
		
		if (temp > 25) {
			return "☀️ Warm and pleasant! " + String.format("%.1f°C", temp) + 
				   ". Nice weather but bring sunscreen if going out! 😎";
		}
		
		return "🌡️ Not particularly hot - " + String.format("%.1f°C", temp) + 
			   " is actually quite comfortable! 😊";
	}
	
	/**
	 * Answer windy questions
	 */
	private String answerWindyQuestion(Weather weather) {
		String desc = weather.getDescription().toLowerCase();
		
		if (desc.contains("wind")) {
			return "💨 Yes, it's windy in " + weather.getCity() + "! " +
				   "Current conditions: " + weather.getDescription() + ". Hold onto your hat! 🎩";
		}
		
		return "🌤️ Not particularly windy. Conditions: " + weather.getDescription() + " in " + weather.getCity();
	}
	
	/**
	 * Answer humidity questions
	 */
	private String answerHumidityQuestion(Weather weather) {
		double humidity = weather.getHumidity();
		
		if (humidity > 80) {
			return "💦 Very humid! " + String.format("%.0f%%", humidity) + " humidity in " + weather.getCity() + 
				   ". It might feel sticky and uncomfortable. Stay hydrated! 😰";
		}
		
		if (humidity > 60) {
			return "💧 Moderately humid - " + String.format("%.0f%%", humidity) + 
				   ". You might feel a bit muggy, especially if it's warm! 😊";
		}
		
		if (humidity < 30) {
			return "🏜️ Low humidity - " + String.format("%.0f%%", humidity) + 
				   ". Air feels quite dry. Stay hydrated and use moisturizer! 💧";
		}
		
		return "👍 Comfortable humidity level - " + String.format("%.0f%%", humidity) + 
			   ". Should feel pleasant! 😊";
	}
	
	/**
	 * Answer clothing questions
	 */
	private String answerClothingQuestion(Weather weather) {
		double temp = weather.getTemperature();
		String desc = weather.getDescription().toLowerCase();
		StringBuilder advice = new StringBuilder();
		
		advice.append("👕 Clothing advice for " + weather.getCity() + " (" + String.format("%.1f°C", temp) + "):\n\n");
		
		if (temp < 0) {
			advice.append("❄️ Heavy winter coat, thermal layers, gloves, hat, and scarf essential! Stay warm! 🧥🧤");
		} else if (temp < 10) {
			advice.append("🧥 Warm jacket or sweater needed. Long pants, scarf recommended. Layer up! 🧣");
		} else if (temp < 15) {
			advice.append("🧥 Light jacket or windbreaker. Long pants or jeans. Maybe a light sweater.");
		} else if (temp < 20) {
			advice.append("👕 T-shirt with a light sweater or cardigan. Comfortable pants or jeans.");
		} else if (temp < 25) {
			advice.append("👕 Light t-shirt or short-sleeved shirt. Shorts or light pants. Sunglasses! 😎");
		} else if (temp < 30) {
			advice.append("👕 Light, breathable cotton clothing. Shorts preferred. Hat and sunglasses! 🕶️");
		} else {
			advice.append("👕 Minimal, lightweight clothing. Shorts, tank top. Hat mandatory! Stay cool! 🌡️");
		}
		
		if (desc.contains("rain")) {
			advice.append("\n\n🌧️ Also: Waterproof jacket and umbrella essential!");
		}
		
		return advice.toString();
	}
	
	/**
	 * Answer jacket questions
	 */
	private String answerJacketQuestion(Weather weather) {
		double temp = weather.getTemperature();
		String desc = weather.getDescription().toLowerCase();
		
		if (temp < 15 || desc.contains("rain") || desc.contains("wind")) {
			return "✅ Yes, definitely wear a jacket! " + String.format("%.1f°C", temp) + 
				   " with " + weather.getDescription() + ". Stay comfortable! 🧥";
		}
		
		if (temp < 20) {
			return "Maybe a light jacket? " + String.format("%.1f°C", temp) + 
				   " - some people would want one, others might be fine. Your call! 😊";
		}
		
		return "❌ No jacket needed! " + String.format("%.1f°C", temp) + 
			   " is warm enough. Enjoy the pleasant weather! ☀️";
	}
	
	/**
	 * Answer shorts questions
	 */
	private String answerShortsQuestion(Weather weather) {
		double temp = weather.getTemperature();
		
		if (temp >= 22) {
			return "✅ Perfect shorts weather! " + String.format("%.1f°C", temp) + 
				   " - you'll be comfortable! Stay cool! 🩳☀️";
		}
		
		if (temp >= 18) {
			return "🌤️ You could wear shorts at " + String.format("%.1f°C", temp) + 
				   " if you're comfortable with it! Some might prefer long pants.";
		}
		
		return "❄️ Too cold for shorts - " + String.format("%.1f°C", temp) + 
			   ". Long pants recommended! 👖";
	}
	
	/**
	 * General weather description
	 */
	private String describeWeather(Weather weather) {
		return String.format("🌍 In %s, it's currently %.1f°C with %s. Humidity is %.0f%%. %s",
				weather.getCity(),
				weather.getTemperature(),
				weather.getDescription(),
				weather.getHumidity(),
				getWeatherMood(weather));
	}
	
	/**
	 * Answer temperature questions
	 */
	private String answerTemperatureQuestion(Weather weather) {
		double temp = weather.getTemperature();
		String feeling;
		
		if (temp < 0) feeling = "freezing cold";
		else if (temp < 10) feeling = "quite cold";
		else if (temp < 15) feeling = "cool";
		else if (temp < 20) feeling = "mild and pleasant";
		else if (temp < 25) feeling = "comfortably warm";
		else if (temp < 30) feeling = "warm";
		else feeling = "hot";
		
		return String.format("🌡️ It's %.1f°C in %s - that's %s! %s",
				temp, weather.getCity(), feeling, weather.getDescription());
	}
	
	/**
	 * Answer good day questions
	 */
	private String answerGoodDayQuestion(Weather weather) {
		double temp = weather.getTemperature();
		String desc = weather.getDescription().toLowerCase();
		
		if ((desc.contains("clear") || desc.contains("sunny")) && temp >= 18 && temp <= 28) {
			return "✅ Absolutely! Beautiful day in " + weather.getCity() + "! " +
				   String.format("%.1f°C", temp) + " with " + weather.getDescription() + 
				   ". Perfect weather! Enjoy it! 🌞";
		}
		
		if (desc.contains("rain") || desc.contains("storm")) {
			return "🌧️ Well, it depends on your preference! It's " + weather.getDescription() + 
				   ". Some people love rainy days! But for outdoor activities, maybe not ideal. 😊";
		}
		
		if (temp < 5 || temp > 35) {
			return "🌡️ Weather is a bit extreme - " + String.format("%.1f°C", temp) + 
				   ". Not the most comfortable, but every day has its moments! 😊";
		}
		
		return "👍 It's a decent day! " + String.format("%.1f°C", temp) + " with " + 
			   weather.getDescription() + " in " + weather.getCity() + ". Make the most of it! 😊";
	}
	
	/**
	 * Answer bad weather questions
	 */
	private String answerBadWeatherQuestion(Weather weather) {
		String desc = weather.getDescription().toLowerCase();
		double temp = weather.getTemperature();
		
		if (desc.contains("storm") || desc.contains("thunder")) {
			return "⛈️ Yes, unfortunately it's stormy in " + weather.getCity() + 
				   ". Stay safe indoors! Better days ahead! 🏠";
		}
		
		if (temp < -5 || temp > 40) {
			return "🌡️ Temperature is quite extreme - " + String.format("%.1f°C", temp) + 
				   ". Not the best day for outdoor activities! Stay comfortable! 😊";
		}
		
		if (desc.contains("rain")) {
			return "🌧️ It's rainy, but that's not necessarily bad! Some find rain cozy. " +
				   "Just not great for outdoor plans! ☔";
		}
		
		return "🌤️ Weather isn't bad at all! " + String.format("%.1f°C", temp) + 
			   " with " + weather.getDescription() + ". Could be worse! 😊";
	}
	
	/**
	 * Answer sunrise/sunset questions
	 */
	private String answerSunriseSunsetQuestion(Weather weather) {
		if (weather.getSunrise() != null && weather.getSunset() != null) {
			return String.format("🌅 In %s:\nSunrise: %s\nSunset: %s\n\nEnjoy the golden hours! 📸",
					weather.getCity(), weather.getSunrise(), weather.getSunset());
		}
		return "⏰ Sunrise/sunset times: " + weather.getSunrise() + " / " + weather.getSunset();
	}
	
	/**
	 * Get weather mood emoji
	 */
	private String getWeatherMood(Weather weather) {
		String desc = weather.getDescription().toLowerCase();
		double temp = weather.getTemperature();
		
		if (desc.contains("clear") || desc.contains("sunny")) return "Beautiful day! ☀️😊";
		if (desc.contains("rain")) return "Grab an umbrella! ☔";
		if (desc.contains("thunder")) return "Stay safe! ⛈️";
		if (desc.contains("snow")) return "Winter wonderland! ❄️⛄";
		if (desc.contains("cloud")) return "Bit cloudy but pleasant! ☁️";
		if (temp > 30) return "Stay cool! 🌡️💧";
		if (temp < 5) return "Bundle up! 🧥❄️";
		return "Have a great day! 😊";
	}
	
	/**
	 * Generate default response with weather summary
	 */
	private String generateDefaultResponse(Weather weather) {
		return String.format("🤔 I'm not sure how to answer that specific question, but here's what I know:\n\n" +
				"📍 Location: %s\n" +
				"🌡️ Temperature: %.1f°C\n" +
				"🌤️ Conditions: %s\n" +
				"💧 Humidity: %.0f%%\n\n" +
				"Try asking me about activities (walk, picnic, swim), weather conditions (rain, cold, hot), " +
				"or what to wear! 😊",
				weather.getCity(),
				weather.getTemperature(),
				weather.getDescription(),
				weather.getHumidity());
	}
}
