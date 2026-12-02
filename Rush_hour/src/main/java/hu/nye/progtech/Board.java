package hu.nye.progtech;

import java.util.*;

public class Board {
    public static final int DEFAULT_ROWS = 6;
    public static final int DEFAULT_COLUMNS = 12;
    private final Vehicle[] vehicles;
    private final Exit exit;

    public int getRows() {
        return DEFAULT_ROWS;
    }
    public int getColumns() {
        return DEFAULT_COLUMNS;
    }

    public Board(Vehicle[] vehicles) {
        if (vehicles == null || vehicles.length < 6) {
            throw new IllegalArgumentException(
                    "A pályán legalább 6 járműnek kell lennie!"
            );
        }

        this.vehicles = vehicles;

        validateVehicles();

        this.exit = new Exit(vehicles, DEFAULT_ROWS, DEFAULT_COLUMNS);
    }

    private void validateVehicles() {
        int aCount = 0;
        int bCount = 0;

        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                throw new IllegalArgumentException("A pálya nem tartalmazhat üres járművet!");
            }

            if (vehicle.owner.equals("A")) {
                aCount++;
            } else if (vehicle.owner.equals("B")) {
                bCount++;
            } else if (!vehicle.owner.equals("H")) {
                throw new IllegalArgumentException(
                        "A tulajdonos csak A, B vagy H lehet!");
            }

            if (vehicle.length < 2 || vehicle.length > 3) {
                throw new IllegalArgumentException(
                        "A jármű hossza csak 2 vagy 3 lehet!");
            }

            if (vehicle.column < 1 || vehicle.row < 1) {
                throw new IllegalArgumentException(
                        "A jármű pozíciója érvénytelen!");
            }

            if (vehicle.horizontal) {
                if (vehicle.row > DEFAULT_ROWS ||
                    vehicle.column + vehicle.length - 1 > DEFAULT_COLUMNS) {
                    throw new IllegalArgumentException(
                            "A jármű kilóg a tábláról!");
                }
            } else {
                if (vehicle.column > DEFAULT_COLUMNS ||
                    vehicle.row + vehicle.length - 1 > DEFAULT_ROWS) {
                    throw new IllegalArgumentException("A jármű kilóg a tábláról!");
                }
            }
        }

        if (aCount != 1 || bCount != 1) {
            throw new IllegalArgumentException(
                    "Pontosan egy A és egy B céljármű szükséges!");
        }

        for (int i = 0; i < vehicles.length; i++) {
            for (int j = 0; j < vehicles.length; j++) {
                if (overlaps(vehicles[i], vehicles[j])) {
                    throw new IllegalArgumentException(
                            "A járművek nem fedhetik egymást");
                }
            }
        }
    }

    private boolean overlaps(Vehicle vFirst, Vehicle vSecond) {
        if (vFirst == vSecond) {
            return false;
        }

        for (int i = 0; i < vFirst.length; i++) {
            int firstRow = vFirst.row + (vFirst.horizontal ? 0 : i);
            int firstColumn = vFirst.column + (vFirst.horizontal ? i : 0);

            for (int j = 0; j < vSecond.length; j++) {
                int secondRow = vSecond.row + (vSecond.horizontal ? 0 : j);
                int secondColumn = vSecond.column + (vSecond.horizontal ? j : 0);

                if (firstRow == secondRow && firstColumn == secondColumn) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean moveVehicle(String vehicleId, int steps) {
        if (steps == 0) {
            return false;
        }

        Vehicle vehicle = findVehicle(vehicleId);

        if (vehicle == null || vehicle.exited) {
            return false;
        }

        int direction = Integer.signum(steps);
        int rowChange = vehicle.horizontal ? 0 : direction;
        int columnChange = vehicle.horizontal ? direction : 0;

        int originalRow = vehicle.row;
        int originalColumn = vehicle.column;

        for (int i = 0; i < Math.abs(steps); i++) {
            int nextRow = vehicle.row + rowChange;
            int nextColumn = vehicle.column + columnChange;

            if (!isValidPosition(vehicle, nextRow, nextColumn,
                    rowChange, columnChange)) {
                vehicle.row = originalRow;
                vehicle.column = originalColumn;
                return false;
            }

            vehicle.row = nextRow;
            vehicle.column = nextColumn;

            if (exit.hasExited(vehicle, 0, 1)) {
                vehicle.exited = true;
                return true;
            }
        }

        return true;
    }

    private boolean isValidPosition(Vehicle vehicle, int nextRow,
                                    int nextColumn, int rowChange, int columnChange) {
        for (int i = 0; i < vehicles.length; i++) {
            int row = nextRow + (vehicle.horizontal ? 0 : i);
            int column = nextColumn + (vehicle.horizontal ? i : 0);

            boolean outside = row < 1 || row > DEFAULT_ROWS
                    || column < 1 || column > DEFAULT_COLUMNS;

            if (outside) {
                if (!exit.canLeave(vehicle, rowChange, columnChange)) {
                    return false;
                }
                continue;
            }

            if (isOccupied(row, column, vehicle)) {
                return false;
            }
        }

        return true;
    }

    private boolean isOccupied(int row, int column, Vehicle moveVehicle) {
        for (Vehicle otherVehicle : vehicles) {
            if (otherVehicle == moveVehicle || otherVehicle.exited) {
                continue;
            }

            for (int i = 0; i < otherVehicle.length; i++) {
                int otherRow = otherVehicle.row + (otherVehicle.horizontal ? 0 : i);
                int otherColumn = otherVehicle.column + (otherVehicle.horizontal ? i : 0);

                if (row == otherRow && column == otherColumn) {
                    return true;
                }
            }
        }
        return false;
    }

    private Vehicle findVehicle(String vehicleId) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.id.equals(vehicleId)) {
                return vehicle;
            }
        }
        return null;
    }

    public boolean isGameOver() {
        for (Vehicle vehicle : vehicles) {
            if (exit.hasWon(vehicle)) {
                return true;
            }
        }
        return false;
    }

    public void printBoard() {
        char[][] board = new char[DEFAULT_ROWS][DEFAULT_COLUMNS];

        for (char[] row : board) {
            Arrays.fill(row, '_');
        }

        for (Vehicle vehicle : vehicles) {
            if (vehicle.exited) {
                continue;
            }

            for (int i = 0; i < vehicle.length; i++) {
                int row = vehicle.row - 1 + (vehicle.horizontal ? 0 : i);
                int column = vehicle.column - 1 + (vehicle.horizontal ? i : 0);

                if (row >= 0 && row < DEFAULT_ROWS
                        && column >= 0 && column < DEFAULT_COLUMNS) {
                    board[row][column] = vehicle.owner.charAt(0);
                }
            }
        }

        System.out.print("+ A B C D E F G H I J K L");

        for (int i = 0; i < DEFAULT_ROWS; i++) {
            System.out.print((i + 1) + " ");

            for (int j = 0; j < DEFAULT_COLUMNS; j++) {
                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }
    }

    public Vehicle[] getVehicles() {
        return vehicles;
    }
}
