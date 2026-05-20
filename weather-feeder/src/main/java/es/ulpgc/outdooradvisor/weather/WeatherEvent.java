package es.ulpgc.outdooradvisor.weather;

import java.time.Instant;
import java.util.UUID;

public class WeatherEvent {
    private final String eventId;
    private final String ts;
    private final String ss;
    private final String location;
    private final double latitude;
    private final double longitude;
    private final double temperature;
    private final double windSpeed;
    private final double precipitation;
    private final double cloudCover;

    public WeatherEvent(String source, Weather weather) {
        this.eventId = UUID.randomUUID().toString();
        this.ts = Instant.now().toString();
        this.ss = source;
        this.location = weather.getLocation();
        this.latitude = weather.getLatitude();
        this.longitude = weather.getLongitude();
        this.temperature = weather.getTemperature();
        this.windSpeed = weather.getWindSpeed();
        this.precipitation = weather.getPrecipitation();
        this.cloudCover = weather.getCloudCover();
    }

    public String getEventId() {
        return eventId;
    }

    public String getTs() {
        return ts;
    }

    public String getSs() {
        return ss;
    }

    public String getLocation() {
        return location;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public double getPrecipitation() {
        return precipitation;
    }

    public double getCloudCover() {
        return cloudCover;
    }
}