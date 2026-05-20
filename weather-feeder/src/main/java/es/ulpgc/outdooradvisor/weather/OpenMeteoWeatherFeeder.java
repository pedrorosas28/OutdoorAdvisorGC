package es.ulpgc.outdooradvisor.weather;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Properties;

public class OpenMeteoWeatherFeeder implements WeatherFeeder {
    private final Properties config;

    public OpenMeteoWeatherFeeder(Properties config) {
        this.config = config;
    }

    @Override
    public Weather fetch() throws Exception {
        String location = config.getProperty("location.name");
        double latitude = Double.parseDouble(config.getProperty("location.latitude"));
        double longitude = Double.parseDouble(config.getProperty("location.longitude"));

        String url = "https://api.open-meteo.com/v1/forecast"
                + "?latitude=" + latitude
                + "&longitude=" + longitude
                + "&current=temperature_2m,wind_speed_10m,precipitation,cloud_cover";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JsonObject root = JsonParser.parseString(response.body()).getAsJsonObject();
        JsonObject current = root.getAsJsonObject("current");

        double temperature = current.get("temperature_2m").getAsDouble();
        double windSpeed = current.get("wind_speed_10m").getAsDouble();
        double precipitation = current.get("precipitation").getAsDouble();
        double cloudCover = current.get("cloud_cover").getAsDouble();

        return new Weather(location, latitude, longitude, temperature, windSpeed, precipitation, cloudCover);
    }
}