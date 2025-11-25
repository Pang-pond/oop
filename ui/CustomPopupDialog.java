package oop.ui;

import javax.swing.*;
import java.awt.*;

public class CustomPopupDialog extends JDialog {

    public CustomPopupDialog(JFrame parent, String title, String message, Color bgColor) {
        super(parent, title, true);

        setLayout(new BorderLayout());
        setSize(320, 200);
        setLocationRelativeTo(parent);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(bgColor);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(panel, BorderLayout.CENTER);

        JLabel label = new JLabel("<html><center>" + message.replace("\n", "<br>") + "</center></html>");
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(Color.WHITE);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(label, BorderLayout.CENTER);

        JButton okBtn = new JButton("OK");
        okBtn.setFont(new Font("Arial", Font.BOLD, 16));
        okBtn.setForeground(Color.WHITE);
        okBtn.setBackground(new Color(0x154c79));
        okBtn.setFocusPainted(false);
        okBtn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        okBtn.addActionListener(e -> dispose());

        JPanel btnWrap = new JPanel();
        btnWrap.setBackground(bgColor);
        btnWrap.add(okBtn);

        panel.add(btnWrap, BorderLayout.SOUTH);
    }

    public static void showWin(JFrame parent) {
        Color bg = new Color(0x0B8E4F); // เขียวสวย
        CustomPopupDialog dialog = new CustomPopupDialog(
                parent,
                "YOU WIN! 🎉",
                "Congratulations!\nYou reached 2048! 🎉",
                bg
        );
        dialog.setVisible(true);
    }

    public static void showGameOver(JFrame parent) {
        Color bg = new Color(0xB3261E); // แดง Game Over
        CustomPopupDialog dialog = new CustomPopupDialog(
                parent,
                "GAME OVER 💀",
                "No moves left...\nTry again!",
                bg
        );
        dialog.setVisible(true);
    }
}
