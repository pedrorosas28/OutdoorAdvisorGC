# Arquitectura de la aplicación

La aplicación se organiza en cuatro módulos Maven independientes. Cada módulo tiene una responsabilidad concreta para mantener alta cohesión y bajo acoplamiento.

```mermaid
flowchart TB
    subgraph WF[weather-feeder]
        WF1[OpenMeteoWeatherFeeder]
        WF2[Weather]
        WF3[WeatherEvent]
        WF4[WeatherEventPublisher]
        WF5[WeatherController]
    end

    subgraph AQ[air-quality-feeder]
        AQ1[OpenMeteoAirQualityFeeder]
        AQ2[AirQuality]
        AQ3[AirQualityEvent]
        AQ4[AirQualityEventPublisher]
        AQ5[AirQualityController]
    end

    subgraph ESB[event-store-builder]
        ESB1[ActiveMqEventSubscriber]
        ESB2[FileEventStore]
        ESB3[EventStoreBuilder]
    end

    subgraph BU[business-unit]
        BU1[HistoricalEventReader]
        BU2[RecommendationRules]
        BU3[RecommendationService]
        BU4[SqliteDatamart]
        BU5[CliView]
        BU6[BusinessController]
    end

    WF4 --> MQ[ActiveMQ]
    AQ4 --> MQ
    MQ --> ESB1
    ESB2 --> STORE[(eventstore)]
    STORE --> BU1
    BU3 --> BU4
    BU6 --> BU5
```

## Decisiones de diseño

- Los feeders no conocen el event store ni la business unit.
- El event store no interpreta los datos; solo los almacena.
- La business unit no consulta directamente las APIs externas.
- La comunicación entre módulos se realiza mediante eventos.
- El datamart contiene la vista preparada para el usuario final.