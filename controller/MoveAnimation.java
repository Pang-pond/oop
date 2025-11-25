package oop.controller;

public class MoveAnimation {

    public int fromRow, fromCol;
    public int toRow, toCol;
    public int value;

    public double animX, animY; // actual drawing coords
    public double targetX, targetY;

    public boolean finished = false;

    public MoveAnimation(int fr, int fc, int tr, int tc, int value) {
        this.fromRow = fr;
        this.fromCol = fc;
        this.toRow = tr;
        this.toCol = tc;
        this.value = value;
    }
}
