package es.ulpgc.outdooradvisor.airquality;

import com.google.gson.Gson;
import org.apache.activemq.ActiveMQConnectionFactory;

import javax.jms.Connection;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

public class AirQualityEventPublisher {
    private final String brokerUrl;
    private final String topicName;
    private final Gson gson;

    public AirQualityEventPublisher(String brokerUrl, String topicName) {
        this.brokerUrl = brokerUrl;
        this.topicName = topicName;
        this.gson = new Gson();
    }

    public void publish(AirQualityEvent event) throws Exception {
        ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory(brokerUrl);

        Connection connection = null;
        Session session = null;
        MessageProducer producer = null;

        try {
            connection = factory.createConnection();
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Topic topic = session.createTopic(topicName);
            producer = session.createProducer(topic);

            String json = gson.toJson(event);
            TextMessage message = session.createTextMessage(json);

            producer.send(message);

            System.out.println("Evento AirQuality publicado:");
            System.out.println(json);
        } finally {
            if (producer != null) producer.close();
            if (session != null) session.close();
            if (connection != null) connection.close();
        }
    }
}