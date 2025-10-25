package com.example.demo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteCityRepository extends MongoRepository<FavoriteCity, String> {
	
	List<FavoriteCity> findByUserId(String userId);
	
	Optional<FavoriteCity> findByCityAndUserId(String city, String userId);
	
	@Transactional
	void deleteByCityAndUserId(String city, String userId);
}
