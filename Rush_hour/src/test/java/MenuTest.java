import hu.nye.progtech.Menu;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class MenuTest {

    @Test
    void exitWhenUserSelectsFour() {
        InputStream originalInput = System.in;

        try {
            System.setIn(
                    new ByteArrayInputStream("4\n".getBytes())
            );

            Menu menu = new Menu();

            assertDoesNotThrow(menu::menu);

        } finally {
            System.setIn(originalInput);
        }
    }

    @Test
    void handleInvalidMenuChoice() {
        InputStream originalInput = System.in;

        try {
            System.setIn(
                    new ByteArrayInputStream("9\n4\n".getBytes())
            );

            Menu menu = new Menu();

            assertDoesNotThrow(menu::menu);

        } finally {
            System.setIn(originalInput);
        }
    }
}
