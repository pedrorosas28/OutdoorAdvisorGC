package es.ulpgc.outdooradvisor.airquality;

public class AirQualityController {
    private final AirQualityFeeder feeder;
    private final AirQualityEventPublisher publisher;
    private final String source;

    public AirQualityController(AirQualityFeeder feeder, AirQualityEventPublisher publisher, String source) {
        this.feeder = feeder;
        this.publisher = publisher;
        this.source = source;
    }

    public void run() throws Exception {
        AirQuality airQuality = feeder.fetch();
        AirQualityEvent event = new AirQualityEvent(source, airQuality);
        publisher.publish(event);
    }
}