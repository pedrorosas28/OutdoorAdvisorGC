package es.ulpgc.outdooradvisor.business;

public class RecommendationService {
    private final RecommendationRules rules;

    public RecommendationService(RecommendationRules rules) {
        this.rules = rules;
    }

    public OutdoorRecommendation recommend(WeatherData weather, AirQualityData airQuality) {
        return rules.evaluate(weather, airQuality);
    }
}