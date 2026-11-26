package hu.nye.progtech;

public final class Vehicle {
    public String id;
    public int row;
    public int column;
    public int length;
    public boolean horizontal;
    public String owner;
    public boolean exited = false;

    public Vehicle(String id, int row, int column, int length, boolean horizontal, String owner) {

        this.id = id;
        this.row = row;
        this.column = column;
        this.length = length;
        this.horizontal = horizontal;
        this.owner = owner;
    }
}
