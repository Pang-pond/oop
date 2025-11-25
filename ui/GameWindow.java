package oop.ui;

import javax.swing.*;

import oop.controller.GameManager;
import oop.logic.Board;
import oop.logic.Direction;
import oop.logic.TileAnim;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

public class GameWindow extends JFrame {

    private GameManager manager;
    private GameBoardPanel boardPanel;

    private NewTopBarPanel topBar;
    private ScorePanel scorePanel;

    private boolean winShown = false;
    private boolean overShown = false;

    public GameWindow() {
        setTitle("2048 Blue Edition");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(420, 720);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout());

        // Logic
        manager = new GameManager(new Board(4));
        manager.startGame();

        // Top bar
        topBar = new NewTopBarPanel(manager);
        add(topBar, BorderLayout.NORTH);

        // Center + Score
        scorePanel = new ScorePanel();

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        center.add(scorePanel, BorderLayout.NORTH);

        // Board panel
        boardPanel = new GameBoardPanel(manager.getBoard());

        JPanel bp = new JPanel(new GridBagLayout());
        bp.setOpaque(false);
        bp.add(boardPanel);

        center.add(bp, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        // Bottom buttons
        CustomButton restart = new CustomButton("RESTART");
        restart.addActionListener(e -> {
            boardPanel.resetAnimations();
            manager.resetBoard();
            boardPanel.setBoard(manager.getBoard());
            winShown = false;
            overShown = false;
            updateUI();

            GameWindow.this.requestFocusInWindow();
        });

        CustomButton stop = new CustomButton("STOP");
        stop.addActionListener(e -> System.exit(0));

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 20));
        bottom.add(restart);
        bottom.add(stop);

        add(bottom, BorderLayout.SOUTH);

        updateUI();

        // Key listener
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (boardPanel.isAnimating())
                    return;

                Direction dir = switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT, KeyEvent.VK_A -> Direction.LEFT;
                    case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> Direction.RIGHT;
                    case KeyEvent.VK_UP, KeyEvent.VK_W -> Direction.UP;
                    case KeyEvent.VK_DOWN, KeyEvent.VK_S -> Direction.DOWN;
                    default -> null;
                };

                if (dir == null)
                    return;

                // ทำ move จริง + ได้ list animation กลับมา (ทำแค่ครั้งเดียว)
                List<TileAnim> moves = manager.moveWithAnimation(dir);
                if (moves.isEmpty())
                    return; // ขยับไม่ได้จริง

                // เล่น animation จาก before -> after
                boardPanel.playTileAnimations(moves, dir, () -> {
                    updateUI();
                    checkEnd();
                });
            }
        });

        setFocusable(true);
        requestFocusInWindow();
    }

    private void updateUI() {
        scorePanel.updateScore(manager.getScore().getCurrentScore());
        topBar.updateBest(manager.getScore().getBestScore());
        boardPanel.repaint();
    }

    private void checkEnd() {
        if (!winShown && manager.isWin()) {
            winShown = true;
            CustomPopupDialog.showWin(this);
        }

        if (!overShown && manager.isGameOver()) {
            overShown = true;
            CustomPopupDialog.showGameOver(this);
        }
    }
}
