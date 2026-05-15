# Melbourne Weather Service

A Spring Boot HTTP service that retrieves Melbourne weather data using external weather providers with automatic failover and in-memory caching.

## Features

- REST API endpoint
- Primary weather provider: Weatherstack
- Failover provider: OpenWeatherMap
- Automatic provider failover
- 3-second in-memory cache
- Cached fallback response when providers are unavailable
- Java 17 + Spring Boot 3

---

## API Endpoint

### Request

```bash
GET /v1/weather
```

Example:

```bash
curl http://localhost:8080/v1/weather
```

---

## Sample Response

```json
{
  "wind_speed": 20,
  "temperature_degrees": 29
}
```

---

## Architecture

```text
Controller
    ↓
Service Layer
    ↓
Primary Provider (WeatherStack)
    ↓
Failover Provider (OpenWeatherMap)
    ↓
In-Memory Cache
```

---

## Technologies Used

- Java 17
- Spring Boot 3
- Maven
- REST APIs

---

## How to Run

### 1. Clone Repository

```bash
git clone <repository-url>
```

### 2. Configure API Keys

Update:

```properties
src/main/resources/application.properties
```

Replace:

```properties
weather.weatherstack.access-key=YOUR_WEATHERSTACK_KEY
weather.openweathermap.api-key=YOUR_OPENWEATHERMAP_KEY
```

with valid API keys.

---

### 3. Run Application

```bash
mvn spring-boot:run
```

Application runs on:

```text
http://localhost:8080
```

---

## Failover Behavior

- WeatherStack is used as the primary provider.
- If WeatherStack fails, the service automatically switches to OpenWeatherMap.
- If all providers fail, the latest cached response is returned if available.

---

## Cache Behavior

- Weather responses are cached for 3 seconds.
- Cached responses reduce external API calls and improve reliability.

---

## Future Improvements

- Add unit and integration tests
- Add structured logging
- Add Resilience4j circuit breakers and retries
- Add Docker support
- Add monitoring dashboards
- Externalize cache configuration