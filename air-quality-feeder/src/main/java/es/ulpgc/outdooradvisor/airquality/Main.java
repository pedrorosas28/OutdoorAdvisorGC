package es.ulpgc.outdooradvisor.airquality;

import java.io.FileInputStream;
import java.util.Properties;

public class Main {
    public static void main(String[] args) throws Exception {
        Properties config = new Properties();
        config.load(new FileInputStream("config.properties"));

        AirQualityFeeder feeder = new OpenMeteoAirQualityFeeder(config);

        AirQualityEventPublisher publisher = new AirQualityEventPublisher(
                config.getProperty("broker.url"),
                config.getProperty("airquality.topic")
        );

        AirQualityController controller = new AirQualityController(
                feeder,
                publisher,
                config.getProperty("airquality.source")
        );

        controller.run();
    }
}