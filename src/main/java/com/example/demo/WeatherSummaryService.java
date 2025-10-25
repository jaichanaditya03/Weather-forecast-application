package com.example.demo;

import org.springframework.stereotype.Service;
import java.time.LocalTime;
import java.util.Random;

/**
 * Service to generate natural language weather summaries
 * Uses rule-based NLP to create contextual, human-friendly descriptions
 */
@Service
public class WeatherSummaryService {
    
    private final Random random = new Random();
    
    /**
     * Generates a natural language summary of the weather
     * @param weather Weather object containing current conditions
     * @return A human-friendly weather summary string
     */
    public String generateWeatherSummary(Weather weather) {
        if (weather == null) {
            return "Weather information is currently unavailable.";
        }
        
        String city = weather.getCity();
        double temp = weather.getTemperature();
        double humidity = weather.getHumidity();
        String description = weather.getDescription().toLowerCase();
        
        // Build the summary
        StringBuilder summary = new StringBuilder();
        
        // 1. Add greeting based on time of day
        summary.append(getTimeBasedGreeting()).append(" ");
        
        // 2. Add temperature assessment
        summary.append(getTemperaturePhrase(temp, city)).append(" ");
        
        // 3. Add weather condition description
        summary.append(getWeatherConditionPhrase(description, temp)).append(" ");
        
        // 4. Add activity recommendation
        summary.append(getActivityRecommendation(temp, description, humidity));
        
        return summary.toString();
    }
    
    /**
     * Get greeting based on current time of day
     */
    private String getTimeBasedGreeting() {
        LocalTime now = LocalTime.now();
        int hour = now.getHour();
        
        if (hour >= 5 && hour < 12) {
            return pickRandom(new String[]{
                "Good morning!",
                "Rise and shine!",
                "Morning!"
            });
        } else if (hour >= 12 && hour < 17) {
            return pickRandom(new String[]{
                "Good afternoon!",
                "Hello!",
                "Hey there!"
            });
        } else if (hour >= 17 && hour < 21) {
            return pickRandom(new String[]{
                "Good evening!",
                "Evening!",
                "Hello!"
            });
        } else {
            return pickRandom(new String[]{
                "Good evening!",
                "Hello!",
                "Hey!"
            });
        }
    }
    
    /**
     * Get temperature-based phrase
     */
    private String getTemperaturePhrase(double temp, String city) {
        if (temp > 35) {
            return pickRandom(new String[]{
                "It's scorching hot in " + city + " today at " + String.format("%.1f", temp) + "°C.",
                city + " is experiencing extreme heat with temperatures reaching " + String.format("%.1f", temp) + "°C.",
                "Wow! " + city + " is sizzling at " + String.format("%.1f", temp) + "°C."
            });
        } else if (temp > 28) {
            return pickRandom(new String[]{
                "It's quite warm in " + city + " at " + String.format("%.1f", temp) + "°C.",
                city + " is enjoying hot weather with " + String.format("%.1f", temp) + "°C.",
                "The temperature in " + city + " has climbed to " + String.format("%.1f", temp) + "°C."
            });
        } else if (temp > 20) {
            return pickRandom(new String[]{
                "It's pleasantly warm in " + city + " at " + String.format("%.1f", temp) + "°C.",
                city + " has beautiful weather today with " + String.format("%.1f", temp) + "°C.",
                "Perfect weather in " + city + " at " + String.format("%.1f", temp) + "°C."
            });
        } else if (temp > 10) {
            return pickRandom(new String[]{
                "It's a bit cool in " + city + " at " + String.format("%.1f", temp) + "°C.",
                city + " is experiencing mild weather with " + String.format("%.1f", temp) + "°C.",
                "The temperature in " + city + " is a comfortable " + String.format("%.1f", temp) + "°C."
            });
        } else if (temp > 0) {
            return pickRandom(new String[]{
                "It's cold in " + city + " at " + String.format("%.1f", temp) + "°C.",
                city + " is quite chilly today with " + String.format("%.1f", temp) + "°C.",
                "Bundle up! " + city + " is cold at " + String.format("%.1f", temp) + "°C."
            });
        } else {
            return pickRandom(new String[]{
                "It's freezing in " + city + " at " + String.format("%.1f", temp) + "°C!",
                city + " is experiencing sub-zero temperatures at " + String.format("%.1f", temp) + "°C.",
                "Brrr! " + city + " is extremely cold at " + String.format("%.1f", temp) + "°C."
            });
        }
    }
    
    /**
     * Get weather condition phrase
     */
    private String getWeatherConditionPhrase(String description, double temp) {
        if (description.contains("clear") || description.contains("sunny")) {
            return pickRandom(new String[]{
                "The sky is clear with bright sunshine.",
                "You'll see clear blue skies today.",
                "Expect beautiful clear weather.",
                "The sun is shining brightly."
            });
        } else if (description.contains("cloud")) {
            if (description.contains("overcast") || description.contains("broken")) {
                return pickRandom(new String[]{
                    "The sky is mostly cloudy.",
                    "Expect overcast conditions.",
                    "Clouds are covering most of the sky."
                });
            } else {
                return pickRandom(new String[]{
                    "There are some clouds in the sky.",
                    "Partly cloudy conditions expected.",
                    "A few clouds scattered across the sky."
                });
            }
        } else if (description.contains("rain")) {
            if (description.contains("heavy") || description.contains("torrential")) {
                return pickRandom(new String[]{
                    "Heavy rainfall is expected.",
                    "There's significant rain in the area.",
                    "Strong rain showers are occurring."
                });
            } else if (description.contains("light") || description.contains("drizzle")) {
                return pickRandom(new String[]{
                    "Light rain or drizzle is expected.",
                    "You might experience a light drizzle.",
                    "There's some light rainfall in the area."
                });
            } else {
                return pickRandom(new String[]{
                    "Rain is expected today.",
                    "There's rainfall in the area.",
                    "Rainy conditions are forecast."
                });
            }
        } else if (description.contains("thunder") || description.contains("storm")) {
            return pickRandom(new String[]{
                "Thunderstorms are in the forecast.",
                "Expect stormy weather with thunder and lightning.",
                "Severe weather with thunderstorms is expected."
            });
        } else if (description.contains("snow")) {
            return pickRandom(new String[]{
                "Snowfall is expected.",
                "White winter weather with snow.",
                "Snow is falling in the area."
            });
        } else if (description.contains("fog") || description.contains("mist")) {
            return pickRandom(new String[]{
                "Visibility is reduced due to fog.",
                "Foggy conditions are present.",
                "There's mist in the air reducing visibility."
            });
        } else {
            return "Current conditions: " + description + ".";
        }
    }
    
    /**
     * Get activity recommendation based on weather
     */
    private String getActivityRecommendation(double temp, String description, double humidity) {
        // Perfect outdoor weather
        if (temp >= 20 && temp <= 28 && !description.contains("rain") && 
            !description.contains("storm") && humidity < 70) {
            return pickRandom(new String[]{
                "It's a great day for outdoor activities!",
                "Perfect weather for a walk or picnic!",
                "Ideal conditions for spending time outside!",
                "Great day to enjoy the outdoors!",
                "Perfect weather for outdoor sports or activities!"
            });
        }
        
        // Hot weather
        if (temp > 35) {
            return pickRandom(new String[]{
                "Stay hydrated and seek shade when possible.",
                "Best to stay indoors during peak hours.",
                "Keep cool and drink plenty of water!",
                "Avoid prolonged sun exposure."
            });
        }
        
        // Warm weather
        if (temp > 28 && temp <= 35) {
            return pickRandom(new String[]{
                "Good weather for the pool or beach!",
                "Stay cool and enjoy some outdoor fun!",
                "Perfect for water activities!",
                "Great day for ice cream and summer activities!"
            });
        }
        
        // Rainy weather
        if (description.contains("rain") || description.contains("storm")) {
            if (description.contains("heavy") || description.contains("storm")) {
                return pickRandom(new String[]{
                    "Best to stay indoors and stay safe.",
                    "Not ideal for outdoor plans - stay inside!",
                    "Perfect day for indoor activities.",
                    "Time to cozy up indoors!"
                });
            } else {
                return pickRandom(new String[]{
                    "Don't forget your umbrella!",
                    "A good day for a coffee shop visit!",
                    "Grab your raincoat if heading out!",
                    "Perfect weather for indoor activities or a quick dash outside!"
                });
            }
        }
        
        // Cold weather
        if (temp < 10) {
            return pickRandom(new String[]{
                "Dress warmly if you're heading out!",
                "Layer up and stay cozy!",
                "Perfect weather for hot chocolate!",
                "Bundle up before going outside!"
            });
        }
        
        // Snowy weather
        if (description.contains("snow")) {
            return pickRandom(new String[]{
                "Perfect for winter sports and activities!",
                "Great day for building a snowman!",
                "Enjoy the winter wonderland!",
                "Drive carefully and enjoy the snow!"
            });
        }
        
        // Foggy weather
        if (description.contains("fog") || description.contains("mist")) {
            return pickRandom(new String[]{
                "Drive carefully due to reduced visibility.",
                "Take it slow on the roads today.",
                "Be cautious while traveling."
            });
        }
        
        // High humidity
        if (humidity > 80) {
            return pickRandom(new String[]{
                "It might feel a bit muggy out there.",
                "The air feels quite humid today.",
                "Expect it to feel warmer than the actual temperature."
            });
        }
        
        // Default recommendation
        return pickRandom(new String[]{
            "Have a wonderful day!",
            "Enjoy your day!",
            "Make the most of it!",
            "Have a great day ahead!"
        });
    }
    
    /**
     * Utility method to pick a random string from array
     */
    private String pickRandom(String[] options) {
        return options[random.nextInt(options.length)];
    }
    
    /**
     * Generate a short, concise summary (one sentence)
     */
    public String generateShortSummary(Weather weather) {
        if (weather == null) {
            return "Weather information unavailable.";
        }
        
        String city = weather.getCity();
        double temp = weather.getTemperature();
        String description = weather.getDescription().toLowerCase();
        
        // Generate short summary
        if (temp >= 20 && temp <= 28 && (description.contains("clear") || description.contains("sunny"))) {
            return pickRandom(new String[]{
                "Perfect weather in " + city + " today!",
                "Beautiful day in " + city + "!",
                "Great weather for outdoor activities in " + city + " today!",
                "It's a wonderful day in " + city + "!"
            });
        } else if (description.contains("rain")) {
            return pickRandom(new String[]{
                "Rainy day in " + city + " - don't forget your umbrella!",
                "Wet weather in " + city + " today.",
                city + " is seeing some rain today."
            });
        } else if (temp > 35) {
            return pickRandom(new String[]{
                "Extremely hot in " + city + " today - stay cool!",
                city + " is experiencing a heat wave!",
                "Scorching temperatures in " + city + " today."
            });
        } else if (temp < 10) {
            return pickRandom(new String[]{
                "Cold day in " + city + " - bundle up!",
                "Chilly weather in " + city + " today.",
                "It's quite cold in " + city + " - dress warmly!"
            });
        } else {
            return String.format("%s is at %.1f°C with %s conditions.", city, temp, description);
        }
    }
}
