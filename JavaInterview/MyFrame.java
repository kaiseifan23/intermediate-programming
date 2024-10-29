import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class MyFrame extends JFrame {
    ImageIcon image;
    JLabel displayField;
    MyFrame(){
        this.setTitle("A Picture of Me Eating Ice Cream");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.setSize(600,420);
        this.setVisible(true);

        try{
            image = new ImageIcon(Objects.requireNonNull(getClass().getResource("download.jpg")));
            displayField = new JLabel(image);
            displayField.setText("My favorite flavor is Vanilla!");
            displayField.setHorizontalAlignment(JLabel.CENTER);
            displayField.setVerticalAlignment(JLabel.CENTER);
            displayField.setBounds(0,0,600,420);
            displayField.setHorizontalTextPosition(JLabel.CENTER);
            displayField.setVerticalTextPosition(JLabel.TOP);
            displayField.setFont(new Font("MV Boli", Font.PLAIN, 25));
            displayField.setForeground(new Color(24,200,50));
            displayField.setIconTextGap(50);
            this.add(displayField);
        } catch(Exception e){
            System.out.println("Image cannot be found");

        }
        this.getContentPane().setBackground(new Color(123,50,250));

    }


}

