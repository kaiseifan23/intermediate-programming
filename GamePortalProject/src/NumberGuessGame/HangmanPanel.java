package NumberGuessGame;

import javax.swing.*;
import java.awt.*;


class HangmanPanel extends JPanel {
    //setting the attempts to 6
    private int attempts = 6;

    public HangmanPanel() {

    }
    //setter--this repaints and checks the conditionals when called
    public void setAttempts(int attempts) {
        this.attempts = attempts;
        repaint();  // repaints the panel to update the drawing
    }
    //paintComponent to make the graphics
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);  // JPanel paints from the higher class

        // calling the drawHangman
        drawHangman(g);
    }

    // Depending on the number of attempts, slowly progresses the hangman.
    private void drawHangman(Graphics g) {
        g.setColor(Color.BLACK);
        // Draw the gallows
        g.drawLine(100, 300, 100, 50); // Vertical post
        g.drawLine(100, 50, 200, 50);  // Horizontal post
        g.drawLine(200, 50, 200, 80);  // Rope
        //Multiple tries to check the right dimensions
        if (attempts <= 5) {  // Head
            g.drawOval(180, 80, 40, 40);
        }
        if (attempts <= 4) {  // Body
            g.drawLine(200, 120, 200, 180);
        }
        if (attempts <= 3) {  // Left arm
            g.drawLine(200, 140, 160, 170);
        }
        if (attempts <= 2) {  // Right arm
            g.drawLine(200, 140, 240, 170);
        }
        if (attempts <= 1) {  // Left leg
            g.drawLine(200, 180, 160, 230);
        }
        if (attempts <= 0) {  // Right leg
            g.drawLine(200, 180, 240, 230);
        }
    }

}
