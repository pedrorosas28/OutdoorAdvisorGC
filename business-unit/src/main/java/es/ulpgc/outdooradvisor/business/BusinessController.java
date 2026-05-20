package es.ulpgc.outdooradvisor.business;

import java.util.Optional;

public class BusinessController {
    private final HistoricalEventReader eventReader;
    private final RecommendationService recommendationService;
    private final SqliteDatamart datamart;
    private final CliView view;

    public BusinessController(HistoricalEventReader eventReader, RecommendationService recommendationService, SqliteDatamart datamart, CliView view) {
        this.eventReader = eventReader;
        this.recommendationService = recommendationService;
        this.datamart = datamart;
        this.view = view;
    }

    public void run() throws Exception {
        datamart.initialize();

        Optional<WeatherData> weather = eventReader.readLatestWeather();
        Optional<AirQualityData> airQuality = eventReader.readLatestAirQuality();

        if (weather.isEmpty() || airQuality.isEmpty()) {
            Optional<OutdoorRecommendation> latestRecommendation = datamart.findLatest();

            if (latestRecommendation.isPresent()) {
                view.show(latestRecommendation.get());
            } else {
                view.showMissingDataMessage();
            }

            return;
        }

        OutdoorRecommendation recommendation = recommendationService.recommend(
                weather.get(),
                airQuality.get()
        );

        datamart.save(recommendation);
        view.show(recommendation);
    }
}