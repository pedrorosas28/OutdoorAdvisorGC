package es.ulpgc.outdooradvisor.business;

public class AirQualityData {
    private final String ts;
    private final String location;
    private final double pm10;
    private final double pm25;
    private final double nitrogenDioxide;
    private final double ozone;
    private final double uvIndex;

    public AirQualityData(String ts, String location, double pm10, double pm25, double nitrogenDioxide, double ozone, double uvIndex) {
        this.ts = ts;
        this.location = location;
        this.pm10 = pm10;
        this.pm25 = pm25;
        this.nitrogenDioxide = nitrogenDioxide;
        this.ozone = ozone;
        this.uvIndex = uvIndex;
    }

    public String getTs() {
        return ts;
    }

    public String getLocation() {
        return location;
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