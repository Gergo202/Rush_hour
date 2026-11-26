package hu.nye.progtech;

import java.sql.SQLException;
import java.util.*;

public class Game {
    private final Board board;
    private final Scanner input;
    private final String name;
    private final Random random;
    private final ScoreRepository scores;

    public Game(Board board, Scanner input, ScoreRepository scores, String name) {
        this.board  = board;
        this.input = input;
        this.scores = scores;
        this.name = name;
        this.random = new Random();
    }

    public void start() {
        boolean playerTurn = true;

        while (!board.isGameOver()) {
            board.printBoard();

            if (playerTurn) humanTurn();
            else aiTurn();

            playerTurn = !playerTurn;
        }

        board.printBoard();
        saveWinner();
    }

    private void humanTurn() {
        System.out.print("Te következel\n");
        System.out.print("Jármű azonosító (sor, oszlop): ");
        String id = input.nextLine();

        System.out.print("Lépések száma: ");

        try {
            int steps = Integer.parseInt(input.nextLine());
            if (!board.moveVehicle(id, steps)) {
                System.out.print("Érvénytelen lépés!");
            }
        } catch (NumberFormatException ex) {
            System.out.print("Hibás lépésszám!");
        }
    }

    private void aiTurn() {
        System.out.print("Az AI követzezik.\n");

        List<Move> possibleMoves = new ArrayList<>();

        for (Vehicle vehicle : board.getVehicles()) {
            if (!vehicle.exited) {
                possibleMoves.add(new Move(vehicle.id, 1));
                possibleMoves.add(new Move(vehicle.id, -1));
            }
        }

        Collections.shuffle(possibleMoves, random);

        for (Move move : possibleMoves) {
            if (board.moveVehicle(move.vehicleId, move.steps)) {
                System.out.print("Az AI lépett: " + move.vehicleId);
                return;
            }
        }

        System.out.print("Az AI nem talált lehetséges lépést.\n");
    }

    private void saveWinner() {
        for (Vehicle vehicle : board.getVehicles()) {
            if (vehicle.exited) {
                String winner;

                if (vehicle.owner.equals("A")) {
                    winner = name;
                    System.out.println(name + " nyert!");
                } else if (vehicle.owner.equals("B")) {
                    winner = "AI";
                    System.out.println("Az AI nyert!");
                } else {
                    continue;
                }

                try {
                    scores.recordWin(winner);
                    System.out.println("Az eredmény elmentve.");
                } catch (SQLException e) {
                    System.out.println(
                            "Nem sikerült elmenteni az eredményt: "
                                    + e.getMessage()
                    );
                }
                return;
            }
        }
    }

    private record Move(String vehicleId, int steps) {
    }
}
