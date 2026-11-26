import hu.nye.progtech.MapReader;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class MapReaderTest {

    @TempDir
    Path tempDir;

    private final MapReader reader = new MapReader();

    @Test
    void rejectLineWithWrongNumberOfFields() throws IOException {
        Path file = tempDir.resolve("invalid.txt");
        Files.writeString(file, "1 1 2 H");

        assertThrows(IOException.class, () -> reader.mapFile(file.toFile()));
    }

    @Test
    void rejectInvalidDirection() throws IOException {
        Path file = tempDir.resolve("direction.txt");
        Files.writeString(file, "1 1 2 X A");

        assertThrows(IOException.class, () -> reader.mapFile(file.toFile()));
    }

    @Test
    void rejectInvalidLength() throws IOException {
        Path file = tempDir.resolve("length.txt");
        Files.writeString(file, "1 1 4 H A");

        assertThrows(IOException.class, () -> reader.mapFile(file.toFile()));
    }

    @Test
    void rejectInvalidOwner() throws IOException {
        Path file = tempDir.resolve("owner.txt");
        Files.writeString(file, "1 1 2 H X");

        assertThrows(IOException.class, () -> reader.mapFile(file.toFile()));
    }

    @Test
    void rejectNonNumericPosition() throws IOException {
        Path file = tempDir.resolve("number.txt");
        Files.writeString(file, "abc 1 2 H A");

        assertThrows(IOException.class, () -> reader.mapFile(file.toFile()));
    }

    @Test
    void rejectMapWithoutTargetVehicles() throws IOException {
        Path file = tempDir.resolve("missing-target.txt");
        Files.writeString(file,
                """
                1 1 2 H A
                2 1 2 H H
                3 1 2 H H
                4 1 2 H H
                5 1 2 H H
                6 1 2 H H
                """);

        assertThrows(IllegalArgumentException.class, () -> reader.mapFile(file.toFile()));
    }

    @Test
    void ignoreEmptyLines() throws IOException {
        Path file = tempDir.resolve("empty-lines.txt");
        Files.writeString(file,
                """

                1 1 2 H A

                2 1 2 H B
                """);

        assertThrows(IllegalArgumentException.class, () -> reader.mapFile(file.toFile()));
    }
}
