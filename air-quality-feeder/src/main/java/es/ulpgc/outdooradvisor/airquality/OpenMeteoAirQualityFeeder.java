package es.ulpgc.outdooradvisor.airquality;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Properties;

public class OpenMeteoAirQualityFeeder implements AirQualityFeeder {
    private final Properties config;

    public OpenMeteoAirQualityFeeder(Properties config) {
        this.config = config;
    }

    @Override
    public AirQuality fetch() throws Exception {
        String location = config.getProperty("location.name");
        double latitude = Double.parseDouble(config.getProperty("location.latitude"));
        double longitude = Double.parseDouble(config.getProperty("location.longitude"));

        String url = "https://air-quality-api.open-meteo.com/v1/air-quality"
                + "?latitude=" + latitude
                + "&longitude=" + longitude
                + "&hourly=pm10,pm2_5,nitrogen_dioxide,ozone,uv_index";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JsonObject root = JsonParser.parseString(response.body()).getAsJsonObject();
        JsonObject hourly = root.getAsJsonObject("hourly");

        double pm10 = firstValue(hourly.getAsJsonArray("pm10"));
        double pm25 = firstValue(hourly.getAsJsonArray("pm2_5"));
        double nitrogenDioxide = firstValue(hourly.getAsJsonArray("nitrogen_dioxide"));
        double ozone = firstValue(hourly.getAsJsonArray("ozone"));
        double uvIndex = firstValue(hourly.getAsJsonArray("uv_index"));

        return new AirQuality(location, latitude, longitude, pm10, pm25, nitrogenDioxide, ozone, uvIndex);
    }

    private double firstValue(JsonArray array) {
        if (array == null || array.isEmpty() || array.get(0).isJsonNull()) return 0.0;
        return array.get(0).getAsDouble();
    }
}