package oop.ui;

import javax.swing.*;

import oop.controller.GameManager;

import java.awt.*;

public class NewTopBarPanel extends JPanel {

    private JLabel bestLabel;

    public NewTopBarPanel(GameManager manager) {

        setLayout(new BorderLayout());
        setBackground(Theme.HEADER_BG);
        setPreferredSize(new Dimension(400, 70));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Left: Home Icon (Simulated with button or label)
        JLabel homeIcon = new JLabel("HOME"); 
        homeIcon.setFont(new Font("Arial", Font.BOLD, 20));
        homeIcon.setForeground(Theme.TEXT_WHITE);
        add(homeIcon, BorderLayout.WEST);

        // Right: Best Score with Crown
        JPanel bestPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        bestPanel.setOpaque(false);

        JLabel crownIcon = new JLabel("\uD83D\uDC51"); // Crown Unicode
        crownIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 30));
        crownIcon.setForeground(new Color(0xFFD700)); // Gold color for crown

        bestLabel = new JLabel("0");
        bestLabel.setFont(new Font("Arial", Font.BOLD, 24));
        bestLabel.setForeground(Theme.TEXT_WHITE);

        // Background for Best Score (Rounded Blue Pill)
        JPanel scoreContainer = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.SCORE_BOX_BG); // Light Blue
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };
        scoreContainer.setOpaque(false);
        scoreContainer.setPreferredSize(new Dimension(140, 40));
        scoreContainer.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        scoreContainer.add(crownIcon);
        scoreContainer.add(bestLabel);

        bestPanel.add(scoreContainer);
        add(bestPanel, BorderLayout.EAST);
    }

    public void updateBest(int bestScore) {
        bestLabel.setText(String.valueOf(bestScore));
    }
}
