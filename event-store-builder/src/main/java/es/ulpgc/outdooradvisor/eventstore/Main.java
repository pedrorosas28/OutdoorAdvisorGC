package es.ulpgc.outdooradvisor.eventstore;

import java.io.FileInputStream;
import java.util.Properties;

public class Main {
    public static void main(String[] args) throws Exception {
        Properties config = new Properties();
        config.load(new FileInputStream("config.properties"));

        FileEventStore eventStore = new FileEventStore(
                config.getProperty("eventstore.path")
        );

        ActiveMqEventSubscriber subscriber = new ActiveMqEventSubscriber(
                config.getProperty("broker.url"),
                "event-store-builder",
                eventStore
        );

        EventStoreBuilder builder = new EventStoreBuilder(
                subscriber,
                config.getProperty("weather.topic"),
                config.getProperty("airquality.topic")
        );

        builder.start();
    }
}