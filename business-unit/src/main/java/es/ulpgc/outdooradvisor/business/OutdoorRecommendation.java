package es.ulpgc.outdooradvisor.business;

public class OutdoorRecommendation {
    private final String location;
    private final String ts;
    private final double temperature;
    private final double windSpeed;
    private final double precipitation;
    private final double cloudCover;
    private final double pm10;
    private final double pm25;
    private final double nitrogenDioxide;
    private final double ozone;
    private final double uvIndex;
    private final int score;
    private final String status;
    private final String reason;

    public OutdoorRecommendation(String location, String ts, double temperature, double windSpeed, double precipitation, double cloudCover, double pm10, double pm25, double nitrogenDioxide, double ozone, double uvIndex, int score, String status, String reason) {
        this.location = location;
        this.ts = ts;
        this.temperature = temperature;
        this.windSpeed = windSpeed;
        this.precipitation = precipitation;
        this.cloudCover = cloudCover;
        this.pm10 = pm10;
        this.pm25 = pm25;
        this.nitrogenDioxide = nitrogenDioxide;
        this.ozone = ozone;
        this.uvIndex = uvIndex;
        this.score = score;
        this.status = status;
        this.reason = reason;
    }

    public String getLocation() {
        return location;
    }

    public String getTs() {
        return ts;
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

    public int getScore() {
        return score;
    }

    public String getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }
}