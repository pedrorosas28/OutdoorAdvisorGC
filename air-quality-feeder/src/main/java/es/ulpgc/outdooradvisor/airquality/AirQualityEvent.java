package es.ulpgc.outdooradvisor.airquality;

import java.time.Instant;
import java.util.UUID;

public class AirQualityEvent {
    private final String eventId;
    private final String ts;
    private final String ss;
    private final String location;
    private final double latitude;
    private final double longitude;
    private final double pm10;
    private final double pm25;
    private final double nitrogenDioxide;
    private final double ozone;
    private final double uvIndex;

    public AirQualityEvent(String source, AirQuality airQuality) {
        this.eventId = UUID.randomUUID().toString();
        this.ts = Instant.now().toString();
        this.ss = source;
        this.location = airQuality.getLocation();
        this.latitude = airQuality.getLatitude();
        this.longitude = airQuality.getLongitude();
        this.pm10 = airQuality.getPm10();
        this.pm25 = airQuality.getPm25();
        this.nitrogenDioxide = airQuality.getNitrogenDioxide();
        this.ozone = airQuality.getOzone();
        this.uvIndex = airQuality.getUvIndex();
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

    public double getPm10() {
        return pm10;
    }

    public double getPm25() {
        return pm25;
    }

    public double getNitrogenDioxide() {
        return nitrogenDioxide;
    }

    public double getOzone() {
        return ozone;
    }

    public double getUvIndex() {
        return uvIndex;
    }
}