import hu.nye.progtech.Board;
import hu.nye.progtech.Vehicle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {
    private Vehicle[] createValidVehicles() {
        return new Vehicle[]{
                new Vehicle("A", 1, 1, 2, true, "A"),
                new Vehicle("B", 6, 1, 2, true, "B"),
                new Vehicle("H1", 2, 7, 2, true, "H"),
                new Vehicle("H2", 3, 6, 2, true, "H"),
                new Vehicle("H3", 4, 5, 2, true, "H"),
                new Vehicle("H4", 5, 6, 2, true, "H")
        };
    }

    @Test
    void createBoardTest() {
        Board board = assertDoesNotThrow(() -> new Board(createValidVehicles()));

        assertEquals(6, board.getRows());
        assertEquals(12, board.getColumns());
        assertEquals(6, board.getVehicles().length);
    }

    @Test
    void rejectNullVehicleArrayTest() {
        assertThrows(IllegalArgumentException.class, () -> new Board(null));
    }

    @Test
    void rejectFewVehicleTest() {
        Vehicle[] vehicles = {
                new Vehicle("A", 1, 1, 2, true, "A"),
                new Vehicle("B", 6, 5, 2, false, "B"),
        };

        assertThrows(IllegalArgumentException.class, () -> new Board(vehicles));
    }

    @Test
    void shouldRejectMissingPlayerTest() {
        Vehicle[] vehicles = {
                new Vehicle("B", 6, 1, 2, true, "B"),
                new Vehicle("H1", 2, 7, 2, true, "H"),
                new Vehicle("H2", 3, 7, 2, true, "H"),
                new Vehicle("H3", 4, 7, 2, true, "H"),
                new Vehicle("H4", 5, 7, 2, true, "H"),
                new Vehicle("H5", 1, 7, 2, true, "H")
        };

        assertThrows(IllegalArgumentException.class, () -> new Board(vehicles));
    }

    @Test
    void rejectInvalidVehicleLengthTest() {
        Vehicle[] vehicles = createValidVehicles();
        vehicles[2] = new Vehicle("H1", 2, 7, 4, true, "H");

        assertThrows(IllegalArgumentException.class, () -> new Board(vehicles));
    }

    @Test
    void invalidOwnerTest() {
        Vehicle[] vehicles = createValidVehicles();
        vehicles[2] = new Vehicle("H1", 2, 7, 2, true, "X");

        assertThrows(IllegalArgumentException.class, () -> new Board(vehicles));
    }

    @Test
    void rejectOutsideVehicleTest() {
        Vehicle[] vehicles = createValidVehicles();
        vehicles[2] = new Vehicle("H1", 2, 12, 3, true, "H");

        assertThrows(IllegalArgumentException.class,
                () -> new Board(vehicles));
    }

    @Test
    void rejectOverlappingVehiclesTest() {
        Vehicle[] vehicles = createValidVehicles();
        vehicles[2] = new Vehicle("H1", 1, 2, 2, true, "H");

        assertThrows(
                IllegalArgumentException.class,
                () -> new Board(vehicles)
        );
    }

    @Test
    void rejectNullVehicleInsideArrayTest() {
        Vehicle[] vehicles = createValidVehicles();
        vehicles[2] = null;

        assertThrows(IllegalArgumentException.class, () -> new Board(vehicles));
    }

    @Test
    void rejectUnknownVehicleTest() {
        Board board = new Board(createValidVehicles());

        assertFalse(board.moveVehicle("UNKNOWN", 1));
    }

    @Test
    void moveVehicleToFreeSpace() {
        Board board = new Board(createValidVehicles());

        assertTrue(board.moveVehicle("H1", 1));
        assertEquals(8, board.getVehicles()[2].column);
    }

    @Test
    void rejectMoveIntoAnotherVehicle() {
        Vehicle[] vehicles = {
                new Vehicle("A", 1, 1, 2, true, "A"),
                new Vehicle("B", 6, 1, 2, true, "B"),
                new Vehicle("H1", 2, 7, 2, true, "H"),
                new Vehicle("H2", 3, 7, 2, true, "H"),
                new Vehicle("H3", 4, 7, 2, true, "H"),
                new Vehicle("H4", 5, 7, 2, true, "H")
        };

        Board board = new Board(vehicles);

        assertFalse(board.moveVehicle("H1", 3));
        assertEquals(7, vehicles[2].column);
    }

    @Test
    void notGameOverAtStart() {
        Board board = new Board(createValidVehicles());

        assertFalse(board.isGameOver());
    }

    @Test
    void finishGameWhenTargetLeavesBoard() {
        Vehicle[] vehicles = createValidVehicles();
        Board board = new Board(vehicles);

        assertTrue(board.moveVehicle("A", 12));
        assertTrue(board.isGameOver());
    }
}
