import hu.nye.progtech.Exit;
import hu.nye.progtech.Vehicle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ExitTest {
    @Test
    void horizontalExitTest() {
        Vehicle vehicle = new Vehicle("A", 2, 1, 2, true, "A");

        Exit exit = new Exit(new Vehicle[]{vehicle}, 6, 12);

        assertTrue(exit.isExited(vehicle, 0, 1));
        assertTrue(exit.canLeave(vehicle, 0, 1));
    }

    @Test
    void wrongExitTest() {
        Vehicle vehicle = new Vehicle("A", 2, 1, 2, true, "A");

        Exit exit = new Exit(new Vehicle[]{vehicle}, 6, 12);

        assertFalse(exit.isExited(vehicle, 0, -1));
    }

    @Test
    void neutralNotLeaveTest() {
        Vehicle vehicle = new Vehicle("H1", 2, 1, 2, true, "H");

        Exit exit = new Exit(new Vehicle[]{vehicle}, 6, 12);

        assertFalse(exit.isExited(vehicle, 0, 1));
    }

    @Test
    void horizontalDetectedOutsideTest() {
        Vehicle vehicle = new Vehicle("A", 2, 12, 2, true, "A");

        Exit exit = new Exit(new Vehicle[]{vehicle}, 6, 12);

        assertTrue(exit.hasExited(vehicle, 0, 1));
        assertTrue(exit.hasWon(vehicle));
    }

    @Test
    void vehicleWitoutExitTest() {
        Vehicle vehicle = new Vehicle("A", 2, 2, 2, true, "A");

        Vehicle vehicle2 = new Vehicle("H1", 3, 3, 2, true, "H");

        Exit exit = new Exit(new Vehicle[]{vehicle}, 6, 12);

        assertFalse(exit.hasExited(vehicle2, 0, 1));
    }
}
