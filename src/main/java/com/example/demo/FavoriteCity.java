package com.example.demo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "favorite_cities")
public class FavoriteCity {
	
	@Id
	private String id;
	private String city;
	private String userId; // For future multi-user support, for now we'll use "default"
	private LocalDateTime addedAt;
	
	// Default constructor
	public FavoriteCity() {
		this.addedAt = LocalDateTime.now();
	}
	
	// Parameterized constructor
	public FavoriteCity(String city, String userId) {
		this.city = city;
		this.userId = userId;
		this.addedAt = LocalDateTime.now();
	}
	
	// Getters and Setters
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getCity() {
		return city;
	}
	
	public void setCity(String city) {
		this.city = city;
	}
	
	public String getUserId() {
		return userId;
	}
	
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	public LocalDateTime getAddedAt() {
		return addedAt;
	}
	
	public void setAddedAt(LocalDateTime addedAt) {
		this.addedAt = addedAt;
	}
	
	@Override
	public String toString() {
		return "FavoriteCity [id=" + id + ", city=" + city + ", userId=" + userId + ", addedAt=" + addedAt + "]";
	}
}
