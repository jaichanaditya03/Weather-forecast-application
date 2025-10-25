package com.example.demo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "weather")
public class Weather {
	
	@Id
	private String id;
	private String city;
	private double temperature;
	private double humidity;
	private String description;
	private String icon;
	private String sunrise;  // Sunrise time in HH:mm format
	private String sunset;   // Sunset time in HH:mm format
	private double latitude;  // Latitude coordinate
	private double longitude; // Longitude coordinate
	
	// Default constructor
	public Weather() {
	}
	
	// Parameterized constructor
	public Weather(String city, double temperature, double humidity, String description, String icon) {
		this.city = city;
		this.temperature = temperature;
		this.humidity = humidity;
		this.description = description;
		this.icon = icon;
	}
	
	// Constructor with sunrise and sunset
	public Weather(String city, double temperature, double humidity, String description, String icon, String sunrise, String sunset) {
		this.city = city;
		this.temperature = temperature;
		this.humidity = humidity;
		this.description = description;
		this.icon = icon;
		this.sunrise = sunrise;
		this.sunset = sunset;
	}
	
	// Constructor with coordinates
	public Weather(String city, double temperature, double humidity, String description, String icon, 
				   String sunrise, String sunset, double latitude, double longitude) {
		this.city = city;
		this.temperature = temperature;
		this.humidity = humidity;
		this.description = description;
		this.icon = icon;
		this.sunrise = sunrise;
		this.sunset = sunset;
		this.latitude = latitude;
		this.longitude = longitude;
	}
	
	// Full constructor with id
	public Weather(String id, String city, double temperature, double humidity, String description, String icon) {
		this.id = id;
		this.city = city;
		this.temperature = temperature;
		this.humidity = humidity;
		this.description = description;
		this.icon = icon;
	}
	
	// Full constructor with id and sunrise/sunset
	public Weather(String id, String city, double temperature, double humidity, String description, String icon, String sunrise, String sunset) {
		this.id = id;
		this.city = city;
		this.temperature = temperature;
		this.humidity = humidity;
		this.description = description;
		this.icon = icon;
		this.sunrise = sunrise;
		this.sunset = sunset;
	}
	
	// Getters
	public String getId() {
		return id;
	}
	
	public String getCity() {
		return city;
	}
	
	public double getTemperature() {
		return temperature;
	}
	
	public double getHumidity() {
		return humidity;
	}
	
	public String getDescription() {
		return description;
	}
	
	public String getIcon() {
		return icon;
	}
	
	public String getSunrise() {
		return sunrise;
	}
	
	public String getSunset() {
		return sunset;
	}
	
	public double getLatitude() {
		return latitude;
	}
	
	public double getLongitude() {
		return longitude;
	}
	
	// Setters
	public void setId(String id) {
		this.id = id;
	}
	
	public void setCity(String city) {
		this.city = city;
	}
	
	public void setTemperature(double temperature) {
		this.temperature = temperature;
	}
	
	public void setHumidity(double humidity) {
		this.humidity = humidity;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public void setIcon(String icon) {
		this.icon = icon;
	}
	
	public void setSunrise(String sunrise) {
		this.sunrise = sunrise;
	}
	
	public void setSunset(String sunset) {
		this.sunset = sunset;
	}
	
	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}
	
	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}
	
	@Override
	public String toString() {
		return "Weather [city=" + city + ", temperature=" + temperature + ", humidity=" + humidity + 
		       ", description=" + description + ", icon=" + icon + ", sunrise=" + sunrise + ", sunset=" + sunset + "]";
	}
}
