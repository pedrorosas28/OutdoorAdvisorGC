package es.ulpgc.outdooradvisor.weather;

import java.io.FileInputStream;
import java.util.Properties;

public class Main {
    public static void main(String[] args) throws Exception {
        Properties config = new Properties();
        config.load(new FileInputStream("config.properties"));

        WeatherFeeder feeder = new OpenMeteoWeatherFeeder(config);

        WeatherEventPublisher publisher = new WeatherEventPublisher(
                config.getProperty("broker.url"),
                config.getProperty("weather.topic")
        );

        WeatherController controller = new WeatherController(
                feeder,
                publisher,
                config.getProperty("weather.source")
        );

        controller.run();
    }
}