package oop.logic;

public class Score {

    private int currentScore = 0;
    private int bestScore = 0;

    // รีเฉพาะคะแนนปัจจุบัน ใช้ตอน startGame / resetBoard
    public void resetCurrent() {
        currentScore = 0;
    }

    public void add(int points) {
        currentScore += points;
        if (currentScore > bestScore) {
            bestScore = currentScore;
        }
    }

    public int getCurrentScore() {
        return currentScore;
    }

    public int getBestScore() {
        return bestScore;
    }
}
