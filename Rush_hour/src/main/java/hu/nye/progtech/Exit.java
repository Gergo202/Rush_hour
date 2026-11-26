package hu.nye.progtech;

import java.util.HashMap;
import java.util.Map;

public class Exit {
    private final int rows;
    private final int columns;

    private final Map<String, Integer> exitDirections = new HashMap<>();

    public Exit(Vehicle[] vehicles, int rows, int columns) {
        this.rows = rows;
        this.columns = columns;

        for (Vehicle vehicle : vehicles) {
            if (vehicle.owner.equals("A") || vehicle.owner.equals("B")) {
                int direcion;

                if (vehicle.horizontal) {
                    direcion = vehicle.row <= columns / 2 ? 1 : -1;
                } else {
                    direcion = vehicle.column <= rows / 2 ? 1:-1;
                }

                exitDirections.put(vehicle.id, direcion);
            }
        }
    }

    public boolean isExited(Vehicle vehicle, int rowChange, int columnChange) {
        Integer direction = exitDirections.get(vehicle.id);

        if (direction == null) return false;

        if (vehicle.horizontal) {
            return rowChange == 0 && columnChange == direction;
        }

        return columnChange == 0 && rowChange == direction;
    }

    public boolean canLeave(Vehicle vehicle, int rowChange, int columnChange) {
        if (!vehicle.owner.equals("A") && !vehicle.owner.equals("B")) {
            return false;
        }

        return isExited(vehicle, rowChange, columnChange);
    }

    public boolean hasExited(Vehicle vehicle, int i, int i1) {
        if (vehicle.horizontal) {
            return vehicle.row + vehicle.length - 1 < 1
                || vehicle.column > columns;
        }

        return vehicle.row + vehicle.length - 1 < 1
                || vehicle.column > rows;
    }

    public boolean hasWon(Vehicle vehicle) {
        return (vehicle.owner.equals("A") || vehicle.owner.equals("B"))
                && hasExited(vehicle, 0, 1);
    }
}
