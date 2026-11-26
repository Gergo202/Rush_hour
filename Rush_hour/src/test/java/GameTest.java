import hu.nye.progtech.Board;
import hu.nye.progtech.Game;
import hu.nye.progtech.ScoreRepository;
import hu.nye.progtech.Vehicle;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    static class TestScoreRepository extends ScoreRepository {
        private String recordedWinner;

        TestScoreRepository() {
            super("jdbc:sqlite::memory:");
        }

        @Override
        public void recordWin(String player) {
            recordedWinner = player;
        }
    }

    private Vehicle[] createVehicles() {
        return new Vehicle[]{
                new Vehicle("A", 1, 11, 2, true, "A"),
                new Vehicle("B", 6, 1, 2, true, "B"),
                new Vehicle("H1", 2, 7, 2, true, "H"),
                new Vehicle("H2", 3, 7, 2, true, "H"),
                new Vehicle("H3", 4, 7, 2, true, "H"),
                new Vehicle("H4", 5, 7, 2, true, "H")
        };
    }

    @Test
    void saveHumanWinnerTargetLeavesBoard() {
        Board board = new Board(createVehicles());
        TestScoreRepository repository = new TestScoreRepository();

        Scanner scanner = new Scanner("A\n2\n");

        Game game = new Game(
                board,
                scanner,
                repository,
                "TesztJátékos"
        );

        game.start();

        assertTrue(board.isGameOver());
        assertEquals("TesztJátékos", repository.recordedWinner);
    }
}
