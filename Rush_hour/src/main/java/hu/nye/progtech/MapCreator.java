package hu.nye.progtech;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MapCreator {
    public void createMap() {
        Scanner scanner = new Scanner(System.in);
        List<Vehicle> vehicles = new ArrayList<>();

        System.out.print("Pályakészítő\n");
        System.out.print("Add meg a járműveket\n");
        System.out.print("Jármű adatai: sor oszlop hossz vízszintes/függőleges(H vagy V) járműtulajdonos(A, B, vagy H)\n");
        System.out.print("Kilépéshez írj 0-t\n");

        while (true) {
            System.out.print("> ");
            String line = scanner.nextLine().trim();

            if (line.equals("0"))
                break;

            String[] p = line.split("\\s+");

            if (p.length != 5) {
                System.out.print("Pontosan 5 adat szükséges.\n");
                continue;
            }

            int row, column, length;

            try {
                row = Integer.parseInt(p[0]);
                column = Integer.parseInt(p[1]);
                length = Integer.parseInt(p[2]);
            } catch (NumberFormatException e) {
                System.out.print("A sor, oszlop és hosszúság csak egész szám lehet!\n");
                continue;
            }

            String dir = p[3].toUpperCase();
            String owner = p[4].toUpperCase();

            if (row < 1 ||  row > 6) {
                System.out.print("A sorok 1 és 6 között lehet.\n");
                continue;
            }

            if (column < 1 ||  column > 12) {
                System.out.print("Az oszlopok 1 és 12 között lehet.\n");
                continue;
            }

            if (length < 2 ||  length > 3) {
                System.out.print("A jármű hossza csak 2 vagy 3 lehet.\n");
            }

            if (!dir.equals("V") &&  !dir.equals("H")) {
                System.out.print("Az irány H vagy V legyen.\n");
                continue;
            }

            if (!owner.equals("A") && !owner.equals("B") && !owner.equals("H")) {
                System.out.print("A tulajdonos csak A, B vagy H lehet.");
                continue;
            }

            boolean horizontal = dir.equals("H");

            if (horizontal && column + length - 1 > 12 || !horizontal && row + length - 1 > 6) {
                System.out.print("A jármű túnyúlik!");
                continue;
            }

            if (owner.equals("A") && containsOwner(vehicles, "A")) {
                System.out.print("Már van A játékos!");
                continue;
            } else if (owner.equals("B") && containsOwner(vehicles, "B")) {
                System.out.print("Már van B játékos!");
                continue;
            }

            String id = String.valueOf(vehicles.size() + 1);

            Vehicle vehicle = new Vehicle(id, row, column, length, horizontal, owner);

            vehicles.add(vehicle);

            System.out.print("Jármű hozzáadva!");
        }

        if (vehicles.size() < 6) {
            System.out.print("A pályához legalább 6 jármű szükséges!\n");
            return;
        }

        if (!containsOwner(vehicles, "A") || !containsOwner(vehicles, "B")) {
            System.out.print("A pályán pontosan egy A és egy B játékosnak kell lennie!\n");
            return;
        }

        try {
            new Board(vehicles.toArray(new Vehicle[0]));
        } catch (IllegalArgumentException e) {
            System.out.print("Hibás pálya: " + e.getMessage());
            return;
        }

        System.out.print("Elmented a pályát?\n 1. Igen; 2. Nem\n");
        String saveChoice = scanner.nextLine().trim();

        if (saveChoice.equals("1")) {
            System.out.print("Add meg a fájl nevét: ");
            String filename = scanner.nextLine().trim();

            if (filename.isEmpty() || filename.contains("/") ||
                filename.contains("\\") || filename.contains("..")) {
                System.out.print("Érvénytelen fájlnév!\n");
                return;
            }

            try {
                saveMap(vehicles, filename + ".txt");
                System.out.println("A pálya mentése sikeres!");
            } catch (IOException e) {
                System.out.println("Hiba a mentéskor: " + e.getMessage());
            }
        } else {
            System.out.print("A pálya nem lett elmentve.\n");
        }
    }

    private boolean containsOwner(List<Vehicle> vehicles, String owner) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.owner.equals(owner)) {
                return true;
            }
        }
        return false;
    }

    private void saveMap(List<Vehicle> vehicleData, String filename) throws IOException {
        Path path = Paths.get("resources");
        Files.createDirectories(path);
        Path file = path.resolve(filename);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (Vehicle vehicle : vehicleData) {
                String direction = vehicle.horizontal? "H":"V";

                writer.write(vehicle.row + " " + vehicle.column + " " +
                        vehicle.length + " " + direction + " " + vehicle.owner);

                writer.newLine();
            }
        }
    }
}
