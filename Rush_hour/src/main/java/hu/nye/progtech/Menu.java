package hu.nye.progtech;

import java.sql.SQLException;
import java.util.Map;
import java.util.Scanner;

public class Menu {
    public void menu() {
        Scanner scanner = new Scanner(System.in);
        ScoreRepository score = new ScoreRepository();

        boolean exit = false;

        while (!exit) {
            System.out.print("=======Rush Hour=======\n");
            System.out.print("1 = Játék indítás\n");
            System.out.print("2 = Pálya csinálás\n");
            System.out.print("3 = High score\n");
            System.out.print("4 = Kilépés\n");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    chooseMap(scanner, score);
                    break;
                case "2":
                    MapCreator mapCreator = new MapCreator();
                    mapCreator.createMap();
                    break;
                case "3":
                    showScores(score);
                    break;
                case "4":
                    exit = true;
                    System.out.print("Kilépés...");
                    break;
                default:
                    System.out.print("Érvénytelen választás.\n");
            }
        }
    }

    private void chooseMap(Scanner scanner, ScoreRepository score) {
        System.out.print("Válasz pályát:\n");
        System.out.print("1. Beépített pálya\n");
        System.out.print("2. Elmentett pályák\n");
        System.out.print("0. Vissza\n");

        String choice = scanner.nextLine().trim();

        Vehicle[] vehicles;

        switch (choice) {
            case "1":
                MapDefault mapDefault = new MapDefault();
                vehicles = mapDefault.defaultMap();
                break;
            case "2":
                MapReader mapReader = new MapReader();
                vehicles = mapReader.readMap();
                break;
            case "0":
                return;
            default:
                System.out.print("Érvénytelen választás!\n");
                return;
        }

        if (vehicles == null) {
            System.out.print("Nem sikerült betölteni a pályát!\n");
        }

        System.out.print("Add meg a játékosneved: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            name = "Játékos";
        }

        try {
            Board board = new Board(vehicles);

            Game game = new Game(board, scanner, score, name);

            game.start();

        } catch (IllegalArgumentException e) {
            System.out.println("Hibás pálya: " + e.getMessage());
        }
    }

    private void showScores(ScoreRepository score) {
        System.out.print("\n--- High scores ---");

        try {
            Map<String, Integer> scores = new ScoreRepository().highScores();

            if (scores.isEmpty())
                System.out.print("Még nincs rögzitett győzelem.\n");

            int position = 1;

            for (Map.Entry<String, Integer> entry : scores.entrySet()) {
                System.out.print(position++ + ". " + entry.getKey() + ": "
                        + entry.getValue() + "győzelem\n");

                position++;
            }


        } catch (SQLException e) {
            System.out.print("Nem sikerült lekérdezni az eredményeket: " + e.getMessage());
        }
    }
}
