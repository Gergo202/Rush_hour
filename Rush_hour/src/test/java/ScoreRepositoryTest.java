import hu.nye.progtech.ScoreRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.sql.SQLException;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ScoreRepositoryTest {

    @TempDir
    Path tempDir;

    private ScoreRepository createRepository() {
        String url = "jdbc:sqlite:"
                + tempDir.resolve("test.db").toAbsolutePath();

        return new ScoreRepository(url);
    }

    @Test
    void recordFirstWin() throws SQLException {
        ScoreRepository repository = createRepository();

        repository.recordWin("Player1");

        Map<String, Integer> scores = repository.highScores();

        assertEquals(1, scores.get("Player1"));
    }

    @Test
    void increaseWinCount() throws SQLException {
        ScoreRepository repository = createRepository();

        repository.recordWin("Player1");
        repository.recordWin("Player1");

        assertEquals(2, repository.highScores().get("Player1"));
    }

    @Test
    void storeDifferentPlayers() throws SQLException {
        ScoreRepository repository = createRepository();

        repository.recordWin("Player1");
        repository.recordWin("Player2");

        Map<String, Integer> scores = repository.highScores();

        assertEquals(2, scores.size());
        assertTrue(scores.containsKey("Player1"));
        assertTrue(scores.containsKey("Player2"));
    }

    @Test
    void sortPlayersByWinsDescending() throws SQLException {
        ScoreRepository repository = createRepository();

        repository.recordWin("Player1");
        repository.recordWin("Player2");
        repository.recordWin("Player2");

        Map<String, Integer> scores = repository.highScores();

        assertEquals("Player2", scores.keySet().iterator().next());
    }

    @Test
    void returnEmptyMapForNewDatabase() throws SQLException {
        ScoreRepository repository = createRepository();

        assertTrue(repository.highScores().isEmpty());
    }
}
