package es.ulpgc.outdooradvisor.airquality;

public class AirQuality {
    private final String location;
    private final double latitude;
    private final double longitude;
    private final double pm10;
    private final double pm25;
    private final double nitrogenDioxide;
    private final double ozone;
    private final double uvIndex;

    public AirQuality(String location, double latitude, double longitude, double pm10, double pm25, double nitrogenDioxide, double ozone, double uvIndex) {
        this.location = location;
        this.latitude = latitude;
        this.longitude = longitude;
        this.pm10 = pm10;
        this.pm25 = pm25;
        this.nitrogenDioxide = nitrogenDioxide;
        this.ozone = ozone;
        this.uvIndex = uvIndex;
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
