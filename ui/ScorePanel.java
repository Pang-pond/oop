package oop.ui;

import javax.swing.*;
import java.awt.*;

public class ScorePanel extends JPanel {

    private JLabel scoreLabel;

    public ScorePanel() {
        setLayout(new BorderLayout());
        setBackground(Theme.SCORE_BOX_BG); // Light Blue
        setPreferredSize(new Dimension(300, 60));
        
        // Rounded border effect can be done with paintComponent, but for now simple background
        // To match the design "SCORE : 20481" in a box
        
        scoreLabel = new JLabel("SCORE : 0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setForeground(Theme.TEXT_DARK); // Dark Blue text
        
        add(scoreLabel, BorderLayout.CENTER);
    }

    public void updateScore(int score) {
        scoreLabel.setText("SCORE : " + score);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Custom rounded background if needed, but background color is set
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
    }
}
