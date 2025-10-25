package com.example.demo;

/**
 * AirQuality class holds Air Quality Index (AQI) information
 * Data from OpenWeather Air Pollution API
 */
public class AirQuality {
	
	private int aqi; // Air Quality Index (1-5)
	private String level; // Good, Fair, Moderate, Poor, Very Poor
	private String description; // Detailed description
	private String color; // Color code for UI (green, yellow, orange, red, purple)
	private String colorHex; // Hex color code for styling
	private double co; // Carbon monoxide (μg/m³)
	private double no2; // Nitrogen dioxide (μg/m³)
	private double o3; // Ozone (μg/m³)
	private double pm2_5; // Fine particles matter (μg/m³)
	private double pm10; // Coarse particulate matter (μg/m³)
	
	// Default constructor
	public AirQuality() {
	}
	
	// Parameterized constructor
	public AirQuality(int aqi, String level, String description, String color, String colorHex) {
		this.aqi = aqi;
		this.level = level;
		this.description = description;
		this.color = color;
		this.colorHex = colorHex;
	}
	
	// Full constructor
	public AirQuality(int aqi, String level, String description, String color, String colorHex, 
					  double co, double no2, double o3, double pm2_5, double pm10) {
		this.aqi = aqi;
		this.level = level;
		this.description = description;
		this.color = color;
		this.colorHex = colorHex;
		this.co = co;
		this.no2 = no2;
		this.o3 = o3;
		this.pm2_5 = pm2_5;
		this.pm10 = pm10;
	}
	
	// Getters
	public int getAqi() {
		return aqi;
	}
	
	public String getLevel() {
		return level;
	}
	
	public String getDescription() {
		return description;
	}
	
	public String getColor() {
		return color;
	}
	
	public String getColorHex() {
		return colorHex;
	}
	
	public double getCo() {
		return co;
	}
	
	public double getNo2() {
		return no2;
	}
	
	public double getO3() {
		return o3;
	}
	
	public double getPm2_5() {
		return pm2_5;
	}
	
	public double getPm10() {
		return pm10;
	}
	
	// Setters
	public void setAqi(int aqi) {
		this.aqi = aqi;
	}
	
	public void setLevel(String level) {
		this.level = level;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public void setColor(String color) {
		this.color = color;
	}
	
	public void setColorHex(String colorHex) {
		this.colorHex = colorHex;
	}
	
	public void setCo(double co) {
		this.co = co;
	}
	
	public void setNo2(double no2) {
		this.no2 = no2;
	}
	
	public void setO3(double o3) {
		this.o3 = o3;
	}
	
	public void setPm2_5(double pm2_5) {
		this.pm2_5 = pm2_5;
	}
	
	public void setPm10(double pm10) {
		this.pm10 = pm10;
	}
	
	/**
	 * Returns a percentage value for visual progress bar (0-100)
	 * Maps AQI 1-5 to percentage ranges
	 */
	public int getPercentage() {
		switch (aqi) {
			case 1: return 20;  // Good
			case 2: return 40;  // Fair
			case 3: return 60;  // Moderate
			case 4: return 80;  // Poor
			case 5: return 100; // Very Poor
			default: return 0;
		}
	}
	
	@Override
	public String toString() {
		return "AirQuality {" +
				"aqi=" + aqi +
				", level='" + level + '\'' +
				", description='" + description + '\'' +
				", color='" + color + '\'' +
				", pm2_5=" + pm2_5+
				", pm10=" + pm10 +
				'}';
	}
}
