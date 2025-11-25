package oop.logic;

public class TileAnim {

    public int value;

    // start & end grid positions
    public int startRow, startCol;
    public int endRow, endCol;

    // animation pixel positions (dynamic)
    public double animX, animY;

    // start & target pixel positions (fixed)
    public double startX, startY;
    public double targetX, targetY;

    public TileAnim(int value, int sr, int sc, int er, int ec) {
        this.value = value;

        this.startRow = sr;
        this.startCol = sc;
        this.endRow = er;
        this.endCol = ec;
    }
}
