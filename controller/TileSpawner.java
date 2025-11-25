package oop.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import oop.logic.Board;

public class TileSpawner {

    private Random rand = new Random();

    public void spawn(Board board) {
        List<int[]> empty = new ArrayList<>();

        for (int r = 0; r < board.getSize(); r++) {
            for (int c = 0; c < board.getSize(); c++) {
                if (board.getValue(r, c) == 0)
                    empty.add(new int[]{r, c});
            }
        }

        if (empty.isEmpty()) return;

        int[] pos = empty.get(rand.nextInt(empty.size()));
        int value = rand.nextDouble() < 0.9 ? 2 : 4;

        board.setValue(pos[0], pos[1], value);
    }
}
