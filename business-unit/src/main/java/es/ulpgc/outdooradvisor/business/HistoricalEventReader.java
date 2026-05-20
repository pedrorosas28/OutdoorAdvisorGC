package es.ulpgc.outdooradvisor.business;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.stream.Stream;

public class HistoricalEventReader {
    private final String eventStorePath;

    public HistoricalEventReader(String eventStorePath) {
        this.eventStorePath = eventStorePath;
    }

    public Optional<WeatherData> readLatestWeather() throws Exception {
        return readLatestEvent("Weather").map(this::toWeatherData);
    }

    public Optional<AirQualityData> readLatestAirQuality() throws Exception {
        return readLatestEvent("AirQuality").map(this::toAirQualityData);
    }

    private Optional<JsonObject> readLatestEvent(String topic) throws Exception {
        Path topicPath = Path.of(eventStorePath, topic);

        if (!Files.exists(topicPath)) return Optional.empty();

        try (Stream<Path> files = Files.walk(topicPath)) {
            Optional<Path> latestFile = files
                    .filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".events"))
                    .sorted((a, b) -> b.toString().compareTo(a.toString()))
                    .findFirst();

            if (latestFile.isEmpty()) return Optional.empty();

            String latestLine = readLastLine(latestFile.get());
            if (latestLine == null || latestLine.isBlank()) return Optional.empty();

            return Optional.of(JsonParser.parseString(latestLine).getAsJsonObject());
        }
    }

    private String readLastLine(Path file) throws Exception {
        String lastLine = null;

        try (BufferedReader reader = new BufferedReader(new FileReader(file.toFile()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) lastLine = line;
            }
        }

        return lastLine;
    }

    private WeatherData toWeatherData(JsonObject event) {
        return new WeatherData(
                event.get("ts").getAsString(),
                event.get("location").getAsString(),
                event.get("temperature").getAsDouble(),
                event.get("windSpeed").getAsDouble(),
                event.get("precipitation").getAsDouble(),
                event.get("cloudCover").getAsDouble()
        );
    }

    private AirQualityData toAirQualityData(JsonObject event) {
        return new AirQualityData(
                event.get("ts").getAsString(),
                event.get("location").getAsString(),
                event.get("pm10").getAsDouble(),
                event.get("pm25").getAsDouble(),
                event.get("nitrogenDioxide").getAsDouble(),
                event.get("ozone").getAsDouble(),
                event.get("uvIndex").getAsDouble()
        );
    }
}