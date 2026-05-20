package es.ulpgc.outdooradvisor.weather;

public interface WeatherFeeder {
    Weather fetch() throws Exception;
}