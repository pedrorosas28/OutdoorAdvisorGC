# OutdoorAdvisorGC

## 1. Descripción general

OutdoorAdvisorGC es una aplicación desarrollada en Java para capturar, almacenar y explotar datos meteorológicos y de calidad del aire con el objetivo de recomendar si una actividad al aire libre es adecuada en una localización concreta.

El sistema se ha construido siguiendo una arquitectura modular basada en eventos. Los módulos de captura publican eventos en ActiveMQ, el módulo Event Store Builder almacena los eventos de forma persistente y la unidad de negocio construye un datamart para generar una recomendación final.

## 2. Problema abordado

Un usuario que quiere realizar actividades al aire libre normalmente debe consultar varias fuentes por separado: previsión meteorológica, viento, lluvia, contaminación atmosférica e índice UV. Esa información aparece como datos aislados y requiere interpretación manual.

Este proyecto resuelve ese problema combinando datos meteorológicos y de calidad del aire para producir una recomendación directa:

- APTA
- PRECAUCIÓN
- NO_RECOMENDABLE

## 3. Propuesta de valor

La propuesta de valor está en la Business Unit. La aplicación no se limita a mostrar datos de dos fuentes externas, sino que los combina, los transforma y aplica reglas de decisión para generar una recomendación útil para el usuario.

Fórmula aplicada:

```text
Datos meteorológicos + calidad del aire + reglas de decisión = recomendación para actividades al aire libre
```

## 4. Fuentes de datos

### 4.1 Open-Meteo Weather API

Fuente utilizada para obtener datos meteorológicos:

- temperatura
- velocidad del viento
- precipitación
- nubosidad

### 4.2 Open-Meteo Air Quality API

Fuente utilizada para obtener datos de calidad del aire:

- PM10
- PM2.5
- dióxido de nitrógeno
- ozono
- índice UV

Aunque ambas fuentes pertenecen al ecosistema Open-Meteo, se tratan como fuentes independientes porque usan endpoints distintos, modelos de datos distintos y topics diferentes dentro de ActiveMQ.

## 5. Arquitectura del sistema

El sistema sigue una arquitectura orientada a eventos:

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

## 6. Estructura del repositorio

```text
OutdoorAdvisorGC/
│
├── README.md
├── pom.xml
├── config.properties
│
├── weather-feeder/
├── air-quality-feeder/
├── event-store-builder/
├── business-unit/
│
├── eventstore/
│   ├── Weather/
│   └── AirQuality/
│
├── data/
│   └── datamart.db
│
└── docs/
```

## 7. Módulos del proyecto

### 7.1 weather-feeder

Responsabilidad:

1. Consultar la API meteorológica.
2. Transformar la respuesta JSON externa a un modelo interno `Weather`.
3. Crear un evento `WeatherEvent`.
4. Publicar el evento en el topic `Weather` de ActiveMQ.

Ejemplo de evento:

```json
{
  "eventId": "925dc448-17c5-4af5-88d0-5e63a6b7b472",
  "ts": "2026-05-19T18:22:32.553765900Z",
  "ss": "openmeteo-weather-feeder",
  "location": "Las Palmas de Gran Canaria",
  "latitude": 28.1235,
  "longitude": -15.4363,
  "temperature": 19.2,
  "windSpeed": 15.2,
  "precipitation": 0.0,
  "cloudCover": 8.0
}
```

### 7.2 air-quality-feeder

Responsabilidad:

1. Consultar la API de calidad del aire.
2. Transformar la respuesta JSON externa a un modelo interno `AirQuality`.
3. Crear un evento `AirQualityEvent`.
4. Publicar el evento en el topic `AirQuality` de ActiveMQ.

Ejemplo de evento:

```json
{
  "eventId": "adc312db-180b-4f88-b9bb-400a70a67476",
  "ts": "2026-05-19T18:23:53.973107200Z",
  "ss": "openmeteo-airquality-feeder",
  "location": "Las Palmas de Gran Canaria",
  "latitude": 28.1235,
  "longitude": -15.4363,
  "pm10": 12.8,
  "pm25": 7.5,
  "nitrogenDioxide": 0.8,
  "ozone": 84.0,
  "uvIndex": 0.0
}
```

### 7.3 event-store-builder

Responsabilidad:

1. Suscribirse a los topics `Weather` y `AirQuality`.
2. Consumir eventos desde ActiveMQ.
3. Guardar cada evento en formato JSON Lines.
4. Mantener una estructura append-only.

Estructura usada:

```text
eventstore/{topic}/{source}/{YYYYMMDD}.events
```

Ejemplo:

```text
eventstore/Weather/openmeteo-weather-feeder/20260519.events
eventstore/AirQuality/openmeteo-airquality-feeder/20260519.events
```

### 7.4 business-unit

Responsabilidad:

1. Leer eventos históricos desde el event store.
2. Transformar eventos en modelos internos de negocio.
3. Aplicar reglas de recomendación.
4. Guardar el resultado en un datamart SQLite.
5. Mostrar la recomendación por consola.

## 8. Event Store

El event store almacena todos los eventos recibidos de forma append-only. Cada línea del archivo `.events` contiene un evento JSON completo.

Esto permite:

- mantener histórico;
- conservar trazabilidad;
- reconstruir el datamart;
- separar captura de explotación;
- desacoplar productores y consumidores.

## 9. Datamart

El datamart se implementa en SQLite. Contiene una vista optimizada para responder a la consulta final del usuario.

Tabla principal:

```sql
CREATE TABLE IF NOT EXISTS outdoor_recommendations (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    location TEXT NOT NULL,
    ts TEXT NOT NULL,
    temperature REAL,
    wind_speed REAL,
    precipitation REAL,
    cloud_cover REAL,
    pm10 REAL,
    pm25 REAL,
    nitrogen_dioxide REAL,
    ozone REAL,
    uv_index REAL,
    score INTEGER NOT NULL,
    status TEXT NOT NULL,
    reason TEXT NOT NULL,
    updated_at TEXT NOT NULL
);
```

## 10. Reglas de recomendación

La recomendación parte de una puntuación inicial de 100 puntos.

Penalizaciones:

- precipitación superior a 0.5 mm: -30
- viento superior a 35 km/h: -25
- temperatura inferior a 15 ºC: -15
- temperatura superior a 32 ºC: -20
- PM2.5 superior a 25: -30
- PM10 superior a 50: -25
- índice UV superior a 7: -15

Clasificación:

- score >= 75: APTA
- score entre 50 y 74: PRECAUCIÓN
- score < 50: NO_RECOMENDABLE

## 11. Ejemplo de salida

```text
==============================================
 OUTDOOR ADVISOR GC
==============================================
Localización: Las Palmas de Gran Canaria
Timestamp: 2026-05-19T18:22:32.553765900Z

Datos meteorológicos
- Temperatura: 19.2 ºC
- Viento: 15.2 km/h
- Precipitación: 0.0 mm
- Nubosidad: 8.0 %

Calidad del aire
- PM10: 12.8
- PM2.5: 7.5
- NO2: 0.8
- Ozono: 84.0
- Índice UV: 0.0

Resultado
- Puntuación: 100
- Recomendación: APTA
- Motivo: Buenas condiciones meteorológicas y calidad del aire aceptable.
==============================================
```

## 12. Principios y patrones aplicados

### Separación de responsabilidades

Cada módulo tiene una responsabilidad concreta:

- `weather-feeder`: captura meteorológica.
- `air-quality-feeder`: captura de calidad del aire.
- `event-store-builder`: almacenamiento de eventos.
- `business-unit`: explotación y recomendación.

### Alta cohesión y bajo acoplamiento

Cada módulo agrupa elementos relacionados con una única función y se comunica con otros módulos mediante eventos, no mediante llamadas directas.

### Programación contra interfaces

Los feeders se definen mediante interfaces:

- `WeatherFeeder`
- `AirQualityFeeder`

Esto permite sustituir la fuente concreta sin modificar el controlador.

### Publisher/Subscriber

Los feeders publican eventos en topics de ActiveMQ y el `event-store-builder` se suscribe a ellos. Este patrón desacopla productores y consumidores.

### Event Sourcing

Los cambios relevantes del sistema se almacenan como eventos inmutables en un event store append-only.

### Datamart

La unidad de negocio construye una vista preparada para consulta final, evitando consultar directamente eventos crudos.

### Clean Code

Se han usado nombres significativos, clases pequeñas y responsabilidades separadas. Se evita concentrar toda la lógica en una única clase.

## 13. Requisitos

- Java 21 o superior
- IntelliJ IDEA
- Maven
- Apache ActiveMQ Classic
- SQLite JDBC
- Conexión a Internet para consultar las APIs externas

## 14. Configuración

Archivo `config.properties`:

```properties
broker.url=tcp://localhost:61616

location.name=Las Palmas de Gran Canaria
location.latitude=28.1235
location.longitude=-15.4363

eventstore.path=eventstore
datamart.url=jdbc:sqlite:data/datamart.db

weather.topic=Weather
airquality.topic=AirQuality

weather.source=openmeteo-weather-feeder
airquality.source=openmeteo-airquality-feeder
```

## 15. Ejecución

### 15.1 Arrancar ActiveMQ

Desde la carpeta `bin` de ActiveMQ:

```powershell
.\activemq.bat console
```

La consola web queda disponible en:

```text
http://localhost:8161/admin
```

Credenciales habituales:

```text
admin / admin
```

### 15.2 Ejecutar event-store-builder

Ejecutar la clase:

```text
event-store-builder/src/main/java/es/ulpgc/outdooradvisor/eventstore/Main.java
```

Salida esperada:

```text
Suscrito al topic: Weather
Suscrito al topic: AirQuality
Event Store Builder iniciado.
Esperando eventos. Pulsa Ctrl+C para detener.
```

### 15.3 Ejecutar weather-feeder

Ejecutar la clase:

```text
weather-feeder/src/main/java/es/ulpgc/outdooradvisor/weather/Main.java
```

### 15.4 Ejecutar air-quality-feeder

Ejecutar la clase:

```text
air-quality-feeder/src/main/java/es/ulpgc/outdooradvisor/airquality/Main.java
```

### 15.5 Ejecutar business-unit

Ejecutar la clase:

```text
business-unit/src/main/java/es/ulpgc/outdooradvisor/business/Main.java
```

La salida mostrará la recomendación calculada.

## 16. Limitaciones

- La aplicación está preparada como proyecto local de demostración.
- La recomendación se basa en reglas simples y no en un modelo predictivo avanzado.
- La Business Unit lee el último evento disponible de cada fuente.
- La interfaz final es CLI, no web.

## 17. Posibles mejoras

- Añadir API REST para consultar recomendaciones.
- Añadir más localizaciones.
- Incorporar histórico por horas o días.
- Añadir visualizaciones.
- Usar reglas sanitarias oficiales para calidad del aire.
- Añadir tests unitarios completos.
- Añadir GitHub Actions para compilar automáticamente.

## 18. Autores

- Pedro Rosas****