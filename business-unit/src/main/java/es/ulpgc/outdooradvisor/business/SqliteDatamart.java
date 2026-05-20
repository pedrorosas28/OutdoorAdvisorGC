package es.ulpgc.outdooradvisor.business;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Instant;
import java.util.Optional;

public class SqliteDatamart {
    private final String url;

    public SqliteDatamart(String url) {
        this.url = url;
    }

    public void initialize() throws Exception {
        try (Connection connection = DriverManager.getConnection(url);
             Statement statement = connection.createStatement()) {

            statement.execute("""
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
                    )
                    """);
        }
    }

    public void save(OutdoorRecommendation recommendation) throws Exception {
        String sql = """
                INSERT INTO outdoor_recommendations (
                    location,
                    ts,
                    temperature,
                    wind_speed,
                    precipitation,
                    cloud_cover,
                    pm10,
                    pm25,
                    nitrogen_dioxide,
                    ozone,
                    uv_index,
                    score,
                    status,
                    reason,
                    updated_at
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DriverManager.getConnection(url);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, recommendation.getLocation());
            statement.setString(2, recommendation.getTs());
            statement.setDouble(3, recommendation.getTemperature());
            statement.setDouble(4, recommendation.getWindSpeed());
            statement.setDouble(5, recommendation.getPrecipitation());
            statement.setDouble(6, recommendation.getCloudCover());
            statement.setDouble(7, recommendation.getPm10());
            statement.setDouble(8, recommendation.getPm25());
            statement.setDouble(9, recommendation.getNitrogenDioxide());
            statement.setDouble(10, recommendation.getOzone());
            statement.setDouble(11, recommendation.getUvIndex());
            statement.setInt(12, recommendation.getScore());
            statement.setString(13, recommendation.getStatus());
            statement.setString(14, recommendation.getReason());
            statement.setString(15, Instant.now().toString());

            statement.executeUpdate();
        }
    }

    public Optional<OutdoorRecommendation> findLatest() throws Exception {
        String sql = """
                SELECT *
                FROM outdoor_recommendations
                ORDER BY id DESC
                LIMIT 1
                """;

        try (Connection connection = DriverManager.getConnection(url);
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            if (!resultSet.next()) return Optional.empty();

            return Optional.of(new OutdoorRecommendation(
                    resultSet.getString("location"),
                    resultSet.getString("ts"),
                    resultSet.getDouble("temperature"),
                    resultSet.getDouble("wind_speed"),
                    resultSet.getDouble("precipitation"),
                    resultSet.getDouble("cloud_cover"),
                    resultSet.getDouble("pm10"),
                    resultSet.getDouble("pm25"),
                    resultSet.getDouble("nitrogen_dioxide"),
                    resultSet.getDouble("ozone"),
                    resultSet.getDouble("uv_index"),
                    resultSet.getInt("score"),
                    resultSet.getString("status"),
                    resultSet.getString("reason")
            ));
        }
    }
}