package es.ulpgc.outdooradvisor.airquality;

public interface AirQualityFeeder {
    AirQuality fetch() throws Exception;
}