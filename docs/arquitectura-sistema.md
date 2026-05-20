# Arquitectura del sistema

El sistema sigue una arquitectura orientada a eventos. Los feeders capturan datos desde fuentes externas y publican eventos en ActiveMQ. El Event Store Builder consume esos eventos y los almacena en un event store append-only. Finalmente, la Business Unit lee eventos históricos, construye el datamart y genera una recomendación para el usuario final.

```mermaid
flowchart LR
    W[weather-feeder] --> TW[Topic Weather - ActiveMQ]
    A[air-quality-feeder] --> TA[Topic AirQuality - ActiveMQ]

    TW --> ESB[event-store-builder]
    TA --> ESB

    ESB --> STORE[(Event Store JSON Lines)]

    STORE --> BU[business-unit]
    BU --> DM[(Datamart SQLite)]
    BU --> CLI[CLI Usuario Final]
```

## Flujo principal

1. `weather-feeder` consulta la API meteorológica.
2. `air-quality-feeder` consulta la API de calidad del aire.
3. Cada feeder publica un evento JSON en ActiveMQ.
4. `event-store-builder` consume los eventos y los guarda en archivos `.events`.
5. `business-unit` lee el histórico del event store.
6. `business-unit` calcula una recomendación.
7. La recomendación se guarda en SQLite y se muestra por consola.