const searchButton = document.getElementById("searchButton");
const cityInput = document.getElementById("cityInput");
const weatherResult = document.getElementById("weatherResult");



async function searchWeather() {


    const city = cityInput.value.trim();


    if (city === "") {
        weatherResult.textContent = "Please enter a city name.";
        return;
    }

    try {

        weatherResult.textContent = "Loading weather...";

        // Send HTTP GET request to Java backend
        const response = await fetch(
            `/api/weather?city=${encodeURIComponent(city)}`
        );

        // Check if the request was successful
        if (!response.ok) {
            throw new Error("City not found or request failed.");
        }

        // Convert response into JSON
        const data = await response.json();

        // Get current weather information
        const current = data.current;

        // Display weather information
        weatherResult.innerHTML = `
            <h2>Weather in ${city}</h2>

            <p>Temperature: ${current.temperature_2m} °C</p>

            <p>Feels Like: ${current.apparent_temperature} °C</p>

            <p>Humidity: ${current.relative_humidity_2m} %</p>

            <p>Wind Speed: ${current.wind_speed_10m} km/h</p>

            <p>Weather Code: ${current.weather_code}</p>

            <p>Time: ${current.time}</p>
        `;

    } catch (error) {


        weatherResult.textContent = error.message;
    }
}



searchButton.addEventListener("click", function() {
    searchWeather();

});



cityInput.addEventListener("keydown", function(event) {

    if (event.key === "Enter") {
        searchWeather();
    }

});