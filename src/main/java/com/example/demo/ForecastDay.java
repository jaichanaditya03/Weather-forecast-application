package com.example.demo;

import java.time.LocalDate;

public class ForecastDay {
	
	private LocalDate date;
	private double tempMin;
	private double tempMax;
	private double humidity;
	private String description;
	private String icon;
	
	// Default constructor
	public ForecastDay() {
	}
	
	// Parameterized constructor
	public ForecastDay(LocalDate date, double tempMin, double tempMax, double humidity, String description, String icon) {
		this.date = date;
		this.tempMin = tempMin;
		this.tempMax = tempMax;
		this.humidity = humidity;
		this.description = description;
		this.icon = icon;
	}
	
	// Getters and Setters
	public LocalDate getDate() {
		return date;
	}
	
	public void setDate(LocalDate date) {
		this.date = date;
	}
	
	public double getTempMin() {
		return tempMin;
	}
	
	public void setTempMin(double tempMin) {
		this.tempMin = tempMin;
	}
	
	public double getTempMax() {
		return tempMax;
	}
	
	public void setTempMax(double tempMax) {
		this.tempMax = tempMax;
	}
	
	public double getHumidity() {
		return humidity;
	}
	
	public void setHumidity(double humidity) {
		this.humidity = humidity;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getIcon() {
		return icon;
	}
	
	public void setIcon(String icon) {
		this.icon = icon;
	}
	
	@Override
	public String toString() {
		return "ForecastDay [date=" + date + ", tempMin=" + tempMin + ", tempMax=" + tempMax + 
		       ", humidity=" + humidity + ", description=" + description + ", icon=" + icon + "]";
	}
}
