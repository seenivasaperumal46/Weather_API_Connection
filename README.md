# 🌦️ Weather Data API

✅A Spring Boot project that fetches real-time weather data using **Spring WebClient**. This project demonstrates how to consume external APIs in Java, handle responses, and expose them through a REST controller.

---

## 🚀 Features

* Built with **Spring Boot**
* Uses **Spring WebClient** for non-blocking API calls
* REST API endpoints to fetch weather information
* Configurable base URL for external weather API
* Clean and modular structure

---

## 📂 Project Structure

```
src/main/java/com/example/weatherapi
 ├── WeatherDataApiApplication.java       # Main Spring Boot application
 ├── controller
 │    └── WeatherController.java          # REST endpoints
 ├── service
 │    └── WeatherService.java             # Business logic (calls API via WebClient)
 ├── dto
 │    └── WeatherResponseDto.java         # Data Transfer Object for response
 ├── config
 │    └── WebClientConfig.java            # WebClient bean configuration

```

---

## ⚙️ Tech Stack

* **Java 17+**
* **Spring Boot 3.x**
* **Spring WebFlux (WebClient)**
* **Maven**

---

## ▶️ How to Run

### 1. Clone the repo

```bash
git clone https://github.com/your-username/weather-data-api.git
cd weather-data-api
```

### 2. Build the project

```bash
mvn clean install
```

### 3. Run the application

```bash
mvn spring-boot:run
```

By default, the server starts on **port 8080**.

---

## 🌍 API Endpoints

### Get Weather Data

```
GET /api/weather?location={cityName}
```

**Example Request:**

```
GET http://localhost:8080/weather?location=Chennai
```

**Example Response:**

```json
{
    "weatherDescription": "Partly cloudy",
    "weatherIcon": "⛅",
    "temperature": "31.9",
    "windspeed": 5.5,
    "weathercode": 2,
    "time": "2025-09-29T17:00"
}
```

---

## 🔧 Configuration

You can set your external weather API URL in `application.properties`:

```properties
spring.application.name=weather-data-api
server.port=8080

```

---

## 📌 Future Enhancements

* Add caching for frequently requested cities
* Provide 7-day weather forecast endpoint
* Swagger/OpenAPI documentation

---

