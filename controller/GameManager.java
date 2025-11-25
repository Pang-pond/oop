package oop.controller;

import java.util.List;

import oop.logic.*;

import java.util.Collections;

public class GameManager {

    private Board board;
    private TileSpawner spawner;
    private Score score;

    public GameManager(Board board) {
        this.board = board;
        this.spawner = new TileSpawner();
        this.score = new Score();
    }

    public void startGame() {
        score.resetCurrent();
        spawner.spawn(board);
        spawner.spawn(board);
    }

    public void resetBoard() {
        board = new Board(4);
        score.resetCurrent();
        spawner.spawn(board);
        spawner.spawn(board);
    }

    public Score getScore() {
        return score;
    }

    public Board getBoard() {
        return board;
    }

    // ใช้สำหรับเช็คเฉย ๆ ว่าขยับได้มั้ย (ไม่แตะ board จริง)
    public boolean canMove(Direction dir) {
        Board tmp = board.copy();

        boolean moved = switch (dir) {
            case LEFT  -> tmp.moveLeft();
            case RIGHT -> tmp.moveRight();
            case UP    -> tmp.moveUp();
            case DOWN  -> tmp.moveDown();
        };

        return moved;
    }

    /**
     * ทำ move จริง + คำนวณ animation ในฟังก์ชันเดียว
     * 1 keypress เรียกฟังก์ชันนี้แค่ครั้งเดียวเท่านั้น
     */
    public List<TileAnim> moveWithAnimation(Direction dir) {

        // เก็บสภาพก่อนขยับ
        board.trackBeforeMove();

        boolean moved = switch (dir) {
            case LEFT  -> board.moveLeft();
            case RIGHT -> board.moveRight();
            case UP    -> board.moveUp();
            case DOWN  -> board.moveDown();
        };

        // ถ้าไม่ขยับเลย → ไม่มี animation
        if (!moved) {
            return Collections.emptyList();
        }

        // เก็บสภาพหลังขยับ
        board.trackAfterMove();

        // สร้างรายการการเคลื่อนที่ของ tile
        List<TileAnim> moves = board.getTileMovements(dir);

        // อัปเดตคะแนน + spawn tile ใหม่
        score.add(board.getLastMergeScore());
        spawner.spawn(board);

        return moves;
    }

    public boolean isWin() {
        return board.isWin();
    }

    public boolean isGameOver() {
        return board.isGameOver();
    }
}
