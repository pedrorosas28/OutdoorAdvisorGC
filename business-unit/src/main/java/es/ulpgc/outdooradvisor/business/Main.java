package es.ulpgc.outdooradvisor.business;

import java.io.FileInputStream;
import java.util.Properties;

public class Main {
    public static void main(String[] args) throws Exception {
        Properties config = new Properties();
        config.load(new FileInputStream("config.properties"));

        HistoricalEventReader eventReader = new HistoricalEventReader(
                config.getProperty("eventstore.path")
        );

        RecommendationRules rules = new RecommendationRules();
        RecommendationService recommendationService = new RecommendationService(rules);

        SqliteDatamart datamart = new SqliteDatamart(
                config.getProperty("datamart.url")
        );

        CliView view = new CliView();

        BusinessController controller = new BusinessController(
                eventReader,
                recommendationService,
                datamart,
                view
        );

        controller.run();
    }
}