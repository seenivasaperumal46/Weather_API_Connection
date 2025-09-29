package com.example.weather_data_api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherResponseDTO {
	
	@JsonProperty("temperature")
	private String temperature;
	
	@JsonProperty("windspeed")
	private double windspeed;
	
	@JsonProperty("weathercode")
	private int weathercode;
	
	public int getWeathercode() {
		return weathercode;
	}
	public void setWeathercode(int weathercode) {
		this.weathercode = weathercode;
	}
	@JsonProperty("time")
	private String time;
	
	private String weatherDescription;
	public String getWeatherDescription() {
		return weatherDescription;
	}
	public void setWeatherDescription(String weatherDescription) {
		this.weatherDescription = weatherDescription;
	}
	private String WeatherIcon;
	public String getWeatherIcon() {
		return WeatherIcon;
	}
	public void setWeatherIcon(String weatherIcon) {
		WeatherIcon = weatherIcon;
	}
	
	
}
