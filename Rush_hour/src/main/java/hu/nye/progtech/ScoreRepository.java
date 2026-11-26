package hu.nye.progtech;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class ScoreRepository {
    private final String url;

    public ScoreRepository() {
        this ("jdbc:sqlite:resources/score.db");
    }

    public ScoreRepository(String url) {
        this.url = url;
    }

    private Connection connection() throws SQLException {
        if (url.startsWith("jdbc:sqlite:resources/")) {
            try {
                Files.createDirectories(Path.of("resources"));
            } catch (java.io.IOException e) {
                throw new SQLException("Nem hozható létre a resources könyvtár.", e);
            }
        }

        Connection connection = DriverManager.getConnection(url);

        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS scores (player " +
                    "TEXT PRIMARY KEY, wins INTEGER NOT NULL DEFAULT 0)");
        }
        return connection;
    }

    public void recordWin (String player) throws SQLException {
        String sql = "INSERT INTO scores(player, wins) VALUES(?, 1) ON CONFLICT(player)" +
                "DO UPDATE SET wins = wins + 1";

        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, player);
                statement.executeUpdate();
        }
    }

    public Map<String, Integer> highScores () throws SQLException {
        Map<String, Integer> result = new LinkedHashMap<>();
        String sql = "SELECT player, wins FROM scores ORDER BY wins DESC, player ASC";

        try (Connection connection = connection();
             Statement s = connection.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            while (r.next())
                result.put(r.getString("player"), r.getInt("wins"));
        }

        return result;
    }
}
