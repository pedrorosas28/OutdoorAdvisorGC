package es.ulpgc.outdooradvisor.business;

public class CliView {
    public void show(OutdoorRecommendation recommendation) {
        System.out.println();
        System.out.println("==============================================");
        System.out.println(" OUTDOOR ADVISOR GC");
        System.out.println("==============================================");
        System.out.println("Localización: " + recommendation.getLocation());
        System.out.println("Timestamp: " + recommendation.getTs());
        System.out.println();
        System.out.println("Datos meteorológicos");
        System.out.println("- Temperatura: " + recommendation.getTemperature() + " ºC");
        System.out.println("- Viento: " + recommendation.getWindSpeed() + " km/h");
        System.out.println("- Precipitación: " + recommendation.getPrecipitation() + " mm");
        System.out.println("- Nubosidad: " + recommendation.getCloudCover() + " %");
        System.out.println();
        System.out.println("Calidad del aire");
        System.out.println("- PM10: " + recommendation.getPm10());
        System.out.println("- PM2.5: " + recommendation.getPm25());
        System.out.println("- NO2: " + recommendation.getNitrogenDioxide());
        System.out.println("- Ozono: " + recommendation.getOzone());
        System.out.println("- Índice UV: " + recommendation.getUvIndex());
        System.out.println();
        System.out.println("Resultado");
        System.out.println("- Puntuación: " + recommendation.getScore());
        System.out.println("- Recomendación: " + recommendation.getStatus());
        System.out.println("- Motivo: " + recommendation.getReason());
        System.out.println("==============================================");
        System.out.println();
    }

    public void showMissingDataMessage() {
        System.out.println("No hay suficientes eventos en el event store para generar una recomendación.");
        System.out.println("Ejecuta primero weather-feeder, air-quality-feeder y event-store-builder.");
    }
}