package es.ulpgc.outdooradvisor.business;

import java.util.ArrayList;
import java.util.List;

public class RecommendationRules {
    public OutdoorRecommendation evaluate(WeatherData weather, AirQualityData airQuality) {
        int score = 100;
        List<String> reasons = new ArrayList<>();

        if (weather.getPrecipitation() > 0.5) {
            score -= 30;
            reasons.add("precipitación significativa");
        }

        if (weather.getWindSpeed() > 35) {
            score -= 25;
            reasons.add("viento elevado");
        }

        if (weather.getTemperature() < 15) {
            score -= 15;
            reasons.add("temperatura baja");
        }

        if (weather.getTemperature() > 32) {
            score -= 20;
            reasons.add("temperatura alta");
        }

        if (airQuality.getPm25() > 25) {
            score -= 30;
            reasons.add("PM2.5 elevado");
        }

        if (airQuality.getPm10() > 50) {
            score -= 25;
            reasons.add("PM10 elevado");
        }

        if (airQuality.getUvIndex() > 7) {
            score -= 15;
            reasons.add("índice UV alto");
        }

        String status = status(score);
        String reason = reasons.isEmpty()
                ? "Buenas condiciones meteorológicas y calidad del aire aceptable."
                : "Precaución por: " + String.join(", ", reasons) + ".";

        return new OutdoorRecommendation(
                weather.getLocation(),
                weather.getTs(),
                weather.getTemperature(),
                weather.getWindSpeed(),
                weather.getPrecipitation(),
                weather.getCloudCover(),
                airQuality.getPm10(),
                airQuality.getPm25(),
                airQuality.getNitrogenDioxide(),
                airQuality.getOzone(),
                airQuality.getUvIndex(),
                Math.max(score, 0),
                status,
                reason
        );
    }

    private String status(int score) {
        if (score >= 75) return "APTA";
        if (score >= 50) return "PRECAUCION";
        return "NO_RECOMENDABLE";
    }
}