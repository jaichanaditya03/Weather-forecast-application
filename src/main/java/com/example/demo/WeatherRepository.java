package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeatherRepository extends MongoRepository<Weather, String> {
	
	/**
	 * Find weather data by city name
	 * @param city The name of the city
	 * @return Optional containing Weather object if found
	 */
	Optional<Weather> findByCity(String city);
	
	/**
	 * Find all weather records for a specific city
	 * @param city The name of the city
	 * @return List of Weather objects for the city
	 */
	List<Weather> findAllByCity(String city);
	
	/**
	 * Find weather records where temperature is greater than specified value
	 * @param temperature The minimum temperature
	 * @return List of Weather objects
	 */
	List<Weather> findByTemperatureGreaterThan(double temperature);
	
	/**
	 * Find weather records where temperature is less than specified value
	 * @param temperature The maximum temperature
	 * @return List of Weather objects
	 */
	List<Weather> findByTemperatureLessThan(double temperature);
	
	/**
	 * Find weather records by description containing a keyword
	 * @param keyword The keyword to search for in description
	 * @return List of Weather objects
	 */
	List<Weather> findByDescriptionContainingIgnoreCase(String keyword);
	
	/**
	 * Delete all weather records for a specific city
	 * @param city The name of the city
	 */
	void deleteByCity(String city);
	
	/**
	 * Check if weather data exists for a city
	 * @param city The name of the city
	 * @return true if weather data exists, false otherwise
	 */
	boolean existsByCity(String city);
	
	/**
	 * Find top 10 most recent weather records
	 * @return List of recent Weather objects ordered by ID descending
	 */
	List<Weather> findTop10ByOrderByIdDesc();
}
