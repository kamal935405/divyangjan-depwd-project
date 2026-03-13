package com.divyangjan.controllers;


import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
	
	
	
	@GetMapping("/")
	public String HomePage(HttpSession session,HttpServletRequest request, Model model) 
	{
		 String url = "https://wb.pmgatishakti.gov.in/mosje-api/token"; 

	        // Create the request body
	        Map<String, String> requestBody = new HashMap<>();
	        requestBody.put("username", "mosje-user"); 
	        requestBody.put("password", "Mosje#@2025"); 

	        // Create headers
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);

	        // Create the HTTP entity
	     
	        // Create the HTTP entity
	        HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(requestBody, headers);

	        // Use RestTemplate to send the request
	        RestTemplate restTemplate = new RestTemplate();

	        try {
	            // Send the POST request
	        	// Extract the token from the JSON response
	        	
	        	 ResponseEntity<String> response = restTemplate.exchange(
	        	            url,
	        	            HttpMethod.POST,
	        	            requestEntity,
	        	            String.class
	        	        );
	        	
	            String responseBody = response.getBody();
	            ObjectMapper objectMapper = new ObjectMapper();
	            JsonNode rootNode = objectMapper.readTree(responseBody);

	            if (rootNode.has("token")) {
	                String token = rootNode.get("token").asText();
	                model.addAttribute("tokenResponse", token); // Pass only the token
	            } else {
	                model.addAttribute("error", "Token not found in response.");
	            }

	            return "users/index"; 

	        } catch (Exception ex) {
	            model.addAttribute("error", "Error fetching token: " + ex.getMessage());
	            return "errorView"; 
	        }
	}
	

}
