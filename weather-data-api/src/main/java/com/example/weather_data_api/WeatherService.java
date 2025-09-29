package com.example.weather_data_api;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class WeatherService {
	
	private final WebClient weatherWebClient;
	private final WebClient geoWebClient;
	
	//constructor injection.
	
	public WeatherService(WebClient weatherWebClient, WebClient geoWebClient) {
		this.weatherWebClient = weatherWebClient;
		this.geoWebClient = geoWebClient;
	}
	//step1 ; COVERT  LOCATION NAME TO LAT/LON
	
	public GeoCodingResponseDTO.Location getCoordinates(String location){
		GeoCodingResponseDTO response = geoWebClient.get()
				.uri(uriBuilder -> uriBuilder.path("/v1/search").queryParam("name",location)
				.queryParam("count",1).queryParam("language","en").build()).retrieve()
				.bodyToMono(GeoCodingResponseDTO.class).block();
		
		return (response!= null && !response.getResults().isEmpty()) ? response.getResults().get(0):null;
	}

	//step 2: get weather data using latitude and longitude;
	
	//https://api.open-meteo.com/v1/forecast?latitude=13.08784&longitude=80.27847&current_weather=true
		
	public WeatherResponseDTO getWeather(String location) {
		
		   GeoCodingResponseDTO.Location coordinates = getCoordinates(location);
		   if(coordinates == null) {
			   return null;
		   }
		   
		   //Json to weather response
		
		   WeatherApiResponseDTO response = weatherWebClient.get()
				   .uri(uriBuilder ->uriBuilder.path("v1/forecast")
							.queryParam("latitude", coordinates.getLatitude()).queryParam("longitude", coordinates.getLongtitude()).queryParam("current_weather","true").build())
				   .retrieve().bodyToMono(WeatherApiResponseDTO.class).block();
			
			WeatherResponseDTO WeatherResponse = response.getCurrentWeather();
			
			// add weather icon and description.
			WeatherResponse.setWeatherDescription(getWeatherDescription(WeatherResponse.getWeathercode()));
			WeatherResponse.setWeatherIcon(getWeatherIcon(WeatherResponse.getWeathercode()));
			
			return WeatherResponse;
	}	
	//map weatherCode to description
	private String getWeatherDescription(int code) {
		Map<Integer,String> weatherDescriptions = Map.ofEntries(
		  	Map.entry(0, "Clear sky"),Map.entry(1, "Mainly clear"),
		  	Map.entry(2, "Partly cloudy"),Map.entry(3, "Overcast"),Map.entry(45, "Fog"),
		    Map.entry(48, "Depositing rime fog"), Map.entry(51, "Light drizzle"),Map.entry(53, "Moderate drizzle"),
		    Map.entry(55, "Heavy drizzle"),Map.entry(56, "Freezing drizzle"),Map.entry(57, "Heavy freezing drizzle"),
		    Map.entry(61, "Light rain"),Map.entry(63, "Moderate rain"),Map.entry(65, "Heavy rain"),
		    Map.entry(80, "Rain showers"),Map.entry(81, "Heavy rain showers"),Map.entry(82, "Violent rain showers"),
		    Map.entry(95, "Thunderstorm"),Map.entry(96, "Thunderstorm with hail"),Map.entry(99, "Severe thunderstorm with hail"));
		
	return weatherDescriptions.getOrDefault(code,"Unknown weather");
	}
	//MAp weather code to Emojis icon
	public String getWeatherIcon(int code) {
		Map<Integer,String> weatherIcons= Map.ofEntries(
 		Map.entry(0, "☀️"),  // Clear sky
	    Map.entry(1, "🌤️"),  // Mainly clear
	    Map.entry(2, "⛅"),   // Partly cloudy
	    Map.entry(3, "☁️"),  // Overcast
	    Map.entry(45, "🌫️"), // Fog
	    Map.entry(48, "🌁"),  // Depositing rime fog
	    Map.entry(51, "🌦️"), // Light drizzle
	    Map.entry(53, "🌧️"), // Moderate drizzle
	    Map.entry(55, "🌧️"), // Heavy drizzle
	    Map.entry(56, "🌨️"), // Freezing drizzle
	    Map.entry(57, "❄️"),  // Heavy freezing drizzle
	    Map.entry(61, "🌧️"), // Light rain
	    Map.entry(63, "🌧️"), // Moderate rain
	    Map.entry(65, "🌧️"), // Heavy rain
	    Map.entry(80, "🌦️"), // Rain showers
	    Map.entry(81, "🌧️"), // Heavy rain showers
	    Map.entry(82, "⛈️"), // Violent rain showers
	    Map.entry(95, "🌩️"), // Thunderstorm
	    Map.entry(96, "⛈️"), // Thunderstorm with hail
	    Map.entry(99, "⛈️"));// Severe thunderstorm with hail
	return weatherIcons.getOrDefault(code, "❓"); // Default icon if code not found
	}
}
