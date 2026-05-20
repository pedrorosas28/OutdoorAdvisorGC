package es.ulpgc.outdooradvisor.weather;

public class WeatherController {
    private final WeatherFeeder feeder;
    private final WeatherEventPublisher publisher;
    private final String source;

    public WeatherController(WeatherFeeder feeder, WeatherEventPublisher publisher, String source) {
        this.feeder = feeder;
        this.publisher = publisher;
        this.source = source;
    }

    public void run() throws Exception {
        Weather weather = feeder.fetch();
        WeatherEvent event = new WeatherEvent(source, weather);
        publisher.publish(event);
    }
}
