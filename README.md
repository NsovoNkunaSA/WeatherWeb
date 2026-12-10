
# WeatherWeb - Java Weather Application

## About the Project

WeatherWeb is a web-based weather application developed using Java and Spring Boot. It allows users to search for a city and retrieve its current weather information using an external REST API.

The application uses JavaScript to communicate with the Java backend through HTTP requests. The backend retrieves weather information from Open-Meteo and returns the response in JSON format for the frontend to display.

## Features

- Search for weather information by city.
- Retrieve current temperature.
- Display feels-like temperature.
- Display humidity levels.
- Display wind speed.
- Display weather codes and observation time.
- Search using the Enter key or search button.
- Handle invalid city names and failed requests.

## Technologies Used

- Java 21
- Spring Boot 3.5.7
- Maven
- JavaScript
- HTML5
- CSS3
- Jackson (JSON processing)
- RestTemplate (HTTP requests)
- Apache Tomcat (Embedded web server)
- Open-Meteo REST API
- IntelliJ IDEA

## Project Structure

```text
WeatherWeb/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── org/
│       │       └── example/
│       │           ├── Main.java
│       │           └── WeatherController.java
│       │
│       └── resources/
│           ├── application.properties
│           │
│           └── static/
│               ├── index.html
│               ├── css/
│               │   └── styles.css
│               └── javascript/
│                   └── script.js
│
├── postman/
│   └── HTTPmethods.json
│
├── pom.xml
└── README.md
```

## Application Architecture

The application follows a client-server architecture.

1. The user enters a city name on the webpage.
2. JavaScript captures the input.
3. JavaScript sends an HTTP GET request to the Java backend.
4. Spring Boot receives the request through WeatherController.
5. The backend sends requests to the Open-Meteo API.
6. The API returns weather information in JSON format.
7. The backend returns the weather response to JavaScript.
8. JavaScript processes the response and displays the information.

## Backend Components

### Main.java
The main entry point of the application. It starts Spring Boot and the embedded Tomcat web server.

### WeatherController.java
Receives HTTP requests from the frontend, retrieves geographical coordinates through the Geocoding API, and fetches weather information through the Forecast API.

### application.properties
Contains application configuration, including the server port.

Example:

```properties
server.port=8080
```

## Frontend Components

### index.html
Defines the webpage structure, including the city input, search button, and weather results section.

### styles.css
Controls the appearance and layout of the application.

### script.js
Handles user interactions, input validation, HTTP requests using the Fetch API, JSON processing, and displaying weather information.

## API Integration

This project uses the Open-Meteo API.

Geocoding API:
https://geocoding-api.open-meteo.com/v1/search

Weather API:
https://api.open-meteo.com/v1/forecast

The application first retrieves the geographical coordinates (latitude and longitude) of the requested city. These coordinates are then used to retrieve current weather information.

No API key is required for non-commercial use under Open-Meteo's applicable terms.

## How to Run the Project

### Requirements

- Java JDK 21 or later.
- IntelliJ IDEA.
- Maven.
- Internet connection.

### Installation

1. Clone the repository:

```bash
git clone https://github.com/NsovoNkunaSA/WeatherWeb.git
```

2. Open the project in IntelliJ IDEA.

3. Allow Maven to download the project dependencies.

4. Navigate to Main.java.

5. Run the application.

6. Open your browser and visit:

```text
http://localhost:8080
```

7. Enter a city name and click the Search Weather button.

## Example HTTP Request

```http
GET /api/weather?city=Johannesburg
```

The backend retrieves the weather information and returns a JSON response to the frontend.

## What I Learned

Through this project, I gained practical experience in:

- Developing Java applications using Spring Boot.
- Understanding client-server architecture.
- Creating REST endpoints using Spring Boot annotations.
- Handling HTTP GET requests and responses.
- Using JavaScript Fetch API to communicate with a backend.
- Integrating external REST APIs.
- Processing JSON responses using Jackson.
- Understanding embedded Tomcat servers and port configuration.
- Managing dependencies using Maven.
- Connecting frontend applications to Java backend services.

## Future Improvements

- Add weather condition descriptions and icons.
- Display weather forecasts for upcoming days.
- Improve the user interface and responsiveness.
- Add support for multiple weather locations.
- Improve error handling and validation.
- Implement automated backend tests.


<img width="1793" height="866" alt="Screenshot_10-12-2026_153624_localhost" src="https://github.com/user-attachments/assets/405818eb-3d2e-49ca-9df7-94e3a647ff29" />

