package oop.logic;

import java.util.ArrayList;
import java.util.List;

public class Board {

    private int[][] grid;
    private int lastMergeScore = 0;

    // snapshot movement
    private int[][] beforeMove;
    private int[][] afterMove;

    public Board(int size) {
        grid = new int[size][size];
    }

    public int getSize() {
        return grid.length;
    }

    public int getValue(int row, int col) {
        return grid[row][col];
    }

    public void setValue(int row, int col, int value) {
        grid[row][col] = value;
    }

    public int getLastMergeScore() {
        return lastMergeScore;
    }

    // =================== SNAPSHOT ===================

    public void trackBeforeMove() {
        beforeMove = toArray();
    }

    public void trackAfterMove() {
        afterMove = toArray();
    }

    // =================== FIND TILE MOVEMENTS ===================

    public List<TileAnim> getTileMovements(Direction dir) {
        List<TileAnim> list = new ArrayList<>();

        int size = getSize();
        if (beforeMove == null || afterMove == null) return list;

        for (int r1 = 0; r1 < size; r1++) {
            for (int c1 = 0; c1 < size; c1++) {

                int v = beforeMove[r1][c1];
                if (v == 0) continue;

                // หาตำแหน่งที่ไปลง
                outer:
                for (int r2 = 0; r2 < size; r2++) {
                    for (int c2 = 0; c2 < size; c2++) {

                        if (afterMove[r2][c2] == v &&
                            positionMoved(dir, r1, c1, r2, c2)) {

                            list.add(new TileAnim(v, r1, c1, r2, c2));
                            break outer;
                        }
                    }
                }
            }
        }

        return list;
    }

    private boolean positionMoved(Direction dir, int sr, int sc, int er, int ec) {
        return switch (dir) {
            case LEFT  -> ec < sc;
            case RIGHT -> ec > sc;
            case UP    -> er < sr;
            case DOWN  -> er > sr;
        };
    }

    // =================== MOVE ===================

    public boolean moveLeft() {
        boolean moved = false;
        lastMergeScore = 0;

        for (int row = 0; row < getSize(); row++) {
            int[] line = grid[row];

            int[] compressed = compress(line);
            int[] merged = merge(compressed);
            int[] newLine = compress(merged);

            if (!equals(line, newLine)) moved = true;

            grid[row] = newLine.clone();
        }

        return moved;
    }

    public boolean moveRight() {
        reverseRows();
        boolean moved = moveLeft();
        reverseRows();
        return moved;
    }

    public boolean moveUp() {
        transpose();
        boolean moved = moveLeft();
        transpose();
        return moved;
    }

    public boolean moveDown() {
        transpose();
        boolean moved = moveRight();
        transpose();
        return moved;
    }

    // =================== WIN / GAME OVER ===================

    public boolean isWin() {
        for (int r = 0; r < getSize(); r++)
            for (int c = 0; c < getSize(); c++)
                if (grid[r][c] == 2048)
                    return true;

        return false;
    }

    public boolean isFull() {
        for (int r = 0; r < getSize(); r++)
            for (int c = 0; c < getSize(); c++)
                if (grid[r][c] == 0)
                    return false;

        return true;
    }

    public boolean hasMoves() {
        int size = getSize();

        // still has empty
        if (!isFull()) return true;

        // check adj equal tiles
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int v = grid[r][c];

                if (r + 1 < size && grid[r + 1][c] == v) return true;
                if (c + 1 < size && grid[r][c + 1] == v) return true;
            }
        }

        return false;
    }

    public boolean isGameOver() {
        return isFull() && !hasMoves();
    }

    // =================== COPY ===================

    public Board copy() {
        Board b = new Board(getSize());
        for (int r = 0; r < getSize(); r++) {
            for (int c = 0; c < getSize(); c++) {
                b.grid[r][c] = this.grid[r][c];
            }
        }
        b.lastMergeScore = this.lastMergeScore;
        return b;
    }

    // =================== HELPERS ===================

    private int[] compress(int[] line) {
        int[] newLine = new int[line.length];
        int idx = 0;

        for (int num : line)
            if (num != 0)
                newLine[idx++] = num;

        return newLine.clone();
    }

    private int[] merge(int[] line) {
        for (int i = 0; i < line.length - 1; i++) {
            if (line[i] != 0 && line[i] == line[i + 1]) {
                line[i] *= 2;
                lastMergeScore += line[i];
                line[i + 1] = 0;
                i++;  // prevent double merge
            }
        }
        return line;
    }

    private void reverseRows() {
        int size = getSize();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size / 2; c++) {
                int temp = grid[r][c];
                grid[r][c] = grid[r][size - 1 - c];
                grid[r][size - 1 - c] = temp;
            }
        }
    }

    private void transpose() {
        int size = getSize();
        for (int r = 0; r < size; r++) {
            for (int c = r; c < size; c++) {
                int temp = grid[r][c];
                grid[r][c] = grid[c][r];
                grid[c][r] = temp;
            }
        }
    }

    public int[][] toArray() {
        int size = getSize();
        int[][] copy = new int[size][size];
        for (int r = 0; r < size; r++)
            System.arraycopy(grid[r], 0, copy[r], 0, size);

        return copy;
    }

    private boolean equals(int[] a, int[] b) {
        for (int i = 0; i < a.length; i++)
            if (a[i] != b[i])
                return false;

        return true;
    }
}
