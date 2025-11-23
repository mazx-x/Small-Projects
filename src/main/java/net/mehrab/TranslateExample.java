package net.mehrab;

import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class TranslateExample extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Draw a red rectangle at the original origin (0,0)
        g2d.setColor(java.awt.Color.RED);
        g2d.drawRect(0, 0, 50, 50);

        // Translate the coordinate system
        g2d.translate(100, 100);

        // Draw a blue rectangle at the *new* origin (which is (100,100) in original coordinates)
        g2d.setColor(java.awt.Color.BLUE);
        g2d.drawRect(0, 0, 50, 50);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Translate Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new TranslateExample());
        frame.setSize(300, 250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
