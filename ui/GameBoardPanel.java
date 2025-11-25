package oop.ui;

import javax.swing.*;

import oop.logic.Board;
import oop.logic.Direction;
import oop.logic.TileAnim;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GameBoardPanel extends JPanel {

    private Board board;

    private List<TileAnim> anims = new ArrayList<>();
    private boolean animating = false;

    private Timer timer;
    private long startTime;
    private final int ANIM_DURATION = 200; 

    public GameBoardPanel(Board board) {
        this.board = board;
        setPreferredSize(new Dimension(360, 360));
        setBackground(Theme.BOARD_BG);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    public boolean isAnimating() { return animating; }

    public void setBoard(Board board) {
        this.board = board;
        repaint();
    }

    public void resetAnimations() {
    if (timer != null) {
        timer.stop();
    }
    anims.clear();
    animating = false;
    repaint();
}

    // ---------- SMOOTH ANIMATION WITH EASING ----------
    public void playTileAnimations(List<TileAnim> moves, Direction dir, Runnable onDone) {

        anims = moves;
        animating = true;

        int size = board.getSize();
        int gap = 15;

        int boardPx = Math.min(getWidth(), getHeight());
        int tileSize = (boardPx - (gap * (size + 1))) / size;

        // Set start and target positions (constant, NOT updated every frame)
        for (TileAnim a : anims) {

            a.startX = a.startCol * (tileSize + gap) + gap;
            a.startY = a.startRow * (tileSize + gap) + gap;

            a.targetX = a.endCol * (tileSize + gap) + gap;
            a.targetY = a.endRow * (tileSize + gap) + gap;
        }

        startTime = System.currentTimeMillis();

        timer = new Timer(16, e -> {

            long elapsed = System.currentTimeMillis() - startTime;
            double t = Math.min(1.0, (double) elapsed / ANIM_DURATION);

            // Easing function — easeOutCubic
            double p = 1 - Math.pow(1 - t, 3);

            for (TileAnim a : anims) {
                a.animX = a.startX + (a.targetX - a.startX) * p;
                a.animY = a.startY + (a.targetY - a.startY) * p;
            }

            repaint();

            if (t >= 1.0) {
                timer.stop();
                anims.clear();
                animating = false;
                repaint();
                onDone.run();
            }
        });

        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        int size = board.getSize();
        int gap = 15;

        int boardPx = Math.min(getWidth(), getHeight());
        int tileSize = (boardPx - (gap * (size + 1))) / size;

        // Draw normal tiles
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {

                int value = board.getValue(r, c);

                if (isTileMoving(r, c)) continue;

                int x = c * (tileSize + gap) + gap;
                int y = r * (tileSize + gap) + gap;

                drawTile(g2, value, x, y, tileSize);
            }
        }

        // Draw moving tiles on top
        for (TileAnim a : anims) {
            drawTile(g2, a.value, (int) a.animX, (int) a.animY, tileSize);
        }
    }

    private boolean isTileMoving(int r, int c) {
        for (TileAnim a : anims) {
            if (a.endCol == c && a.endRow == r)
                return true;
        }
        return false;
    }

    private void drawTile(Graphics2D g2, int value, int x, int y, int tileSize) {

        if (value == 0)
            g2.setColor(Theme.GRID_BG);
        else
            g2.setColor(Theme.tileColor(value));

        g2.fillRoundRect(x, y, tileSize, tileSize, 15, 15);

        if (value != 0) {
            g2.setColor(Theme.tileTextColor(value));
            g2.setFont(new Font("Arial", Font.BOLD, tileSize / 3));

            String text = String.valueOf(value);
            FontMetrics fm = g2.getFontMetrics();

            int tx = x + (tileSize - fm.stringWidth(text)) / 2;
            int ty = y + (tileSize - fm.getHeight()) / 2 + fm.getAscent();

            g2.drawString(text, tx, ty);
        }
    }
}
