# Diagrama de clases

```mermaid
classDiagram
    class WeatherFeeder {
        <<interface>>
        +fetch() Weather
    }

    class OpenMeteoWeatherFeeder {
        -Properties config
        +fetch() Weather
    }

    class Weather {
        -String location
        -double temperature
        -double windSpeed
        -double precipitation
        -double cloudCover
    }

    class WeatherEvent {
        -String eventId
        -String ts
        -String ss
        -String location
    }

    class WeatherEventPublisher {
        -String brokerUrl
        -String topicName
        +publish(WeatherEvent event)
    }

    class WeatherController {
        -WeatherFeeder feeder
        -WeatherEventPublisher publisher
        +run()
    }

    class AirQualityFeeder {
        <<interface>>
        +fetch() AirQuality
    }

    class OpenMeteoAirQualityFeeder {
        -Properties config
        +fetch() AirQuality
    }

    class AirQuality {
        -String location
        -double pm10
        -double pm25
        -double nitrogenDioxide
        -double ozone
        -double uvIndex
    }

    class AirQualityEvent {
        -String eventId
        -String ts
        -String ss
        -String location
    }

    class AirQualityEventPublisher {
        -String brokerUrl
        -String topicName
        +publish(AirQualityEvent event)
    }

    class AirQualityController {
        -AirQualityFeeder feeder
        -AirQualityEventPublisher publisher
        +run()
    }

    class FileEventStore {
        -String basePath
        +append(String topic, String json)
    }

    class ActiveMqEventSubscriber {
        -String brokerUrl
        -String clientId
        +subscribe(String topicName)
    }

    class EventStoreBuilder {
        -ActiveMqEventSubscriber subscriber
        +start()
    }

    class HistoricalEventReader {
        -String eventStorePath
        +readLatestWeather()
        +readLatestAirQuality()
    }

    class RecommendationRules {
        +evaluate(WeatherData weather, AirQualityData airQuality)
    }

    class RecommendationService {
        -RecommendationRules rules
        +recommend(WeatherData weather, AirQualityData airQuality)
    }

    class SqliteDatamart {
        -String url
        +initialize()
        +save(OutdoorRecommendation recommendation)
        +findLatest()
    }

    class CliView {
        +show(OutdoorRecommendation recommendation)
        +showMissingDataMessage()
    }

    class BusinessController {
        -HistoricalEventReader eventReader
        -RecommendationService recommendationService
        -SqliteDatamart datamart
        -CliView view
        +run()
    }

    WeatherFeeder <|.. OpenMeteoWeatherFeeder
    WeatherController --> WeatherFeeder
    WeatherController --> WeatherEventPublisher
    WeatherController --> WeatherEvent
    WeatherEvent --> Weather

    AirQualityFeeder <|.. OpenMeteoAirQualityFeeder
    AirQualityController --> AirQualityFeeder
    AirQualityController --> AirQualityEventPublisher
    AirQualityController --> AirQualityEvent
    AirQualityEvent --> AirQuality

    EventStoreBuilder --> ActiveMqEventSubscriber
    ActiveMqEventSubscriber --> FileEventStore

    BusinessController --> HistoricalEventReader
    BusinessController --> RecommendationService
    BusinessController --> SqliteDatamart
    BusinessController --> CliView
    RecommendationService --> RecommendationRules
```