package es.ulpgc.outdooradvisor.eventstore;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class FileEventStore {
    private final String basePath;

    public FileEventStore(String basePath) {
        this.basePath = basePath;
    }

    public void append(String topic, String json) throws Exception {
        JsonObject event = JsonParser.parseString(json).getAsJsonObject();

        String source = event.get("ss").getAsString();
        String timestamp = event.get("ts").getAsString();
        String date = formatDate(timestamp);

        Path directory = Path.of(basePath, topic, source);
        Files.createDirectories(directory);

        Path file = directory.resolve(date + ".events");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file.toFile(), true))) {
            writer.write(json);
            writer.newLine();
        }

        System.out.println("Evento guardado en: " + file);
    }

    private String formatDate(String timestamp) {
        Instant instant = Instant.parse(timestamp);
        return DateTimeFormatter.ofPattern("yyyyMMdd")
                .withZone(ZoneOffset.UTC)
                .format(instant);
    }
}