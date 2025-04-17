package SuperStore;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Person extends JPanel {
    private JPanel imagePanel;

    public Person(String imagePath, Frame frame) {
        setLayout(null);
        imagePanel = new JPanel() {
            private BufferedImage image;

            {
                try {
                    image = ImageIO.read(new File(imagePath));
                } catch (IOException e) {
                    System.out.println("Image not found: " + e.getMessage());
                }
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (image != null) {
                    g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };

        imagePanel.setBounds(50, 50, 100, 100); // Default size (you can change it)
        imagePanel.setBackground(Color.WHITE);
        add(imagePanel);
        frame.add(imagePanel);
    }
    public void Revalidate() {
        imagePanel.revalidate();
    }
    public JPanel getImagePanel() {
        return imagePanel;
    }
}