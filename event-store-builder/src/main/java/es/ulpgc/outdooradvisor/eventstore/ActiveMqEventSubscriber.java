package es.ulpgc.outdooradvisor.eventstore;

import org.apache.activemq.ActiveMQConnectionFactory;

import javax.jms.Connection;
import javax.jms.MessageConsumer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

public class ActiveMqEventSubscriber {
    private final String brokerUrl;
    private final String clientId;
    private final FileEventStore eventStore;

    public ActiveMqEventSubscriber(String brokerUrl, String clientId, FileEventStore eventStore) {
        this.brokerUrl = brokerUrl;
        this.clientId = clientId;
        this.eventStore = eventStore;
    }

    public void subscribe(String topicName) throws Exception {
        ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory(brokerUrl);

        Connection connection = factory.createConnection();
        connection.setClientID(clientId + "-" + topicName);

        Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
        Topic topic = session.createTopic(topicName);

        MessageConsumer consumer = session.createDurableSubscriber(topic, topicName + "-event-store-builder");

        consumer.setMessageListener(message -> {
            try {
                if (message instanceof TextMessage textMessage) {
                    String json = textMessage.getText();
                    eventStore.append(topicName, json);
                }
            } catch (Exception e) {
                System.out.println("Error almacenando evento: " + e.getMessage());
            }
        });

        connection.start();

        System.out.println("Suscrito al topic: " + topicName);
    }
}