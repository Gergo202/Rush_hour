import hu.nye.progtech.Vehicle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {
    @Test
    void constructorTest() {
        Vehicle vehicle = new Vehicle(
                "A1", 2, 3, 2, true, "A");

        assertEquals("A1", vehicle.id);
        assertEquals(2, vehicle.row);
        assertEquals(3, vehicle.column);
        assertEquals(2, vehicle.length);
        assertTrue(vehicle.horizontal);
        assertEquals("A", vehicle.owner);
        assertFalse(vehicle.exited);
    }
}
