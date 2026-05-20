package es.ulpgc.outdooradvisor.business;

public class WeatherData {
    private final String ts;
    private final String location;
    private final double temperature;
    private final double windSpeed;
    private final double precipitation;
    private final double cloudCover;

    public WeatherData(String ts, String location, double temperature, double windSpeed, double precipitation, double cloudCover) {
        this.ts = ts;
        this.location = location;
        this.temperature = temperature;
        this.windSpeed = windSpeed;
        this.precipitation = precipitation;
        this.cloudCover = cloudCover;
    }

    public String getTs() {
        return ts;
    }

    public String getLocation() {
        return location;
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