package hu.nye.progtech;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;

public class MapReader {
    public Vehicle[] readMap() {
        File dir = new File("resources");
        File[] files = dir.listFiles(File::isFile);

        if (files == null || files.length == 0) {
            System.out.print("Nem található pályafájl!\n");
            return null;
        }

        Arrays.sort(files);
        System.out.print("Válassz pályát: ");

        for (int i = 0; i < files.length; i++) {
            System.out.print((i + 1) + " " + files[i].getName());
        }

        System.out.print("0. Vissza");

        try {
            int choice = Integer.parseInt(scannerInput());

            if (choice == 0) {
                return null;
            }

            if (choice < 0 || choice > files.length) {
                System.out.print("Hibás választás!\n");
                return null;
            }

            return mapFile(files[choice - 1]);

        } catch (NumberFormatException | IOException e) {
            System.out.print("Hiba a pálya betöltésekor: " + e.getMessage());
            return null;
        }
    }

    private String scannerInput() {
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }

    public Vehicle[] mapFile(File file) throws IOException {
        List<String> lines = Files.readAllLines(file.toPath());
        List<Vehicle> vehicles = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();

            if (line.isEmpty()) {
                continue;
            }

            String[] data = line.split("\\s+");

            if (data.length != 5) {
                throw new IOException("Hibás adatsor a(z) " + (i + 1) + ". sorban!");
            }

            try {
                int row = Integer.parseInt(data[0]);
                int column = Integer.parseInt(data[1]);
                int length = Integer.parseInt(data[2]);

                String direction = data[3].toUpperCase();
                String owner = data[4].toUpperCase();

                if (!direction.equals("H")
                        && !direction.equals("V")) {
                    throw new IllegalArgumentException("Az irány csak H vagy V lehet!");
                }

                if (length != 2 && length != 3) {
                    throw new IllegalArgumentException("A jármű hossza csak 2 vagy 3 lehet!");
                }

                if (!owner.equals("A") && !owner.equals("B")
                        && !owner.equals("H")) {
                    throw new IllegalArgumentException("A tulajdonos csak A, B vagy H lehet!");
                }

                boolean horizontal = direction.equals("H");
                String id = String.valueOf(vehicles.size() + 1);

                vehicles.add(new Vehicle(id, row, column, length, horizontal, owner));

            } catch (IllegalArgumentException e) {
                throw new IOException("Hibás adat a(z) " + (i + 1)
                        + ". sorban: " + e.getMessage(), e);
            }
        }

        Vehicle[] result = vehicles.toArray(new Vehicle[0]);

        new Board(result);
        return result;
    }
}
