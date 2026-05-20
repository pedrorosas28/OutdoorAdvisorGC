package es.ulpgc.outdooradvisor.weather;

public class Weather {
    private final String location;
    private final double latitude;
    private final double longitude;
    private final double temperature;
    private final double windSpeed;
    private final double precipitation;
    private final double cloudCover;

    public Weather(String location, double latitude, double longitude, double temperature, double windSpeed, double precipitation, double cloudCover) {
        this.location = location;
        this.latitude = latitude;
        this.longitude = longitude;
        this.temperature = temperature;
        this.windSpeed = windSpeed;
        this.precipitation = precipitation;
        this.cloudCover = cloudCover;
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