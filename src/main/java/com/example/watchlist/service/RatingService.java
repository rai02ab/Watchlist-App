package com.example.watchlist.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.node.ObjectNode;
@Service
public class RatingService {
	String apiUrl = "https://www.omdbapi.com/?apikey=6698721a&t=";
	
	public String getMovieRating(String title) {
		try {
			RestTemplate template = new RestTemplate();
			
			ResponseEntity<ObjectNode> response = template.getForEntity(apiUrl+title,ObjectNode.class);
		
			ObjectNode jsonObject = response.getBody();
			return jsonObject.path("imdbRating").asText();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Either movie name not available or api is down"+e.getMessage());
			return null;
		}
	}
}
