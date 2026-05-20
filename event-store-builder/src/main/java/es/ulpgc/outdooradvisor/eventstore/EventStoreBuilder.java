package es.ulpgc.outdooradvisor.eventstore;

public class EventStoreBuilder {
    private final ActiveMqEventSubscriber subscriber;
    private final String weatherTopic;
    private final String airQualityTopic;

    public EventStoreBuilder(ActiveMqEventSubscriber subscriber, String weatherTopic, String airQualityTopic) {
        this.subscriber = subscriber;
        this.weatherTopic = weatherTopic;
        this.airQualityTopic = airQualityTopic;
    }

    public void start() throws Exception {
        subscriber.subscribe(weatherTopic);
        subscriber.subscribe(airQualityTopic);

        System.out.println("Event Store Builder iniciado.");
        System.out.println("Esperando eventos. Pulsa Ctrl+C para detener.");
        Thread.currentThread().join();
    }
}