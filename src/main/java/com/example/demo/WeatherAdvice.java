package com.example.demo;

/**
 * WeatherAdvice class holds personalized clothing and activity suggestions
 * based on current weather conditions
 */
public class WeatherAdvice {
	
	private String clothingRecommendations;
	private String activityRecommendations;
	
	// Default constructor
	public WeatherAdvice() {
	}
	
	// Parameterized constructor
	public WeatherAdvice(String clothingRecommendations, String activityRecommendations) {
		this.clothingRecommendations = clothingRecommendations;
		this.activityRecommendations = activityRecommendations;
	}
	
	// Getters
	public String getClothingRecommendations() {
		return clothingRecommendations;
	}
	
	public String getActivityRecommendations() {
		return activityRecommendations;
	}
	
	// Setters
	public void setClothingRecommendations(String clothingRecommendations) {
		this.clothingRecommendations = clothingRecommendations;
	}
	
	public void setActivityRecommendations(String activityRecommendations) {
		this.activityRecommendations = activityRecommendations;
	}
	
	@Override
	public String toString() {
		return "WeatherAdvice {" +
				"clothingRecommendations='" + clothingRecommendations + '\'' +
				", activityRecommendations='" + activityRecommendations + '\'' +
				'}';
	}
}
