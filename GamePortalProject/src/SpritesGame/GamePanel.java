package SpritesGame;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Random;

import static SpritesGame.Constants.Directions.*;
import static SpritesGame.Constants.PlayerConstants.*;

public class GamePanel extends JPanel {
    private MouseInputs mouseInputs;
    private float xDelta = 100, yDelta = 100;
    private BufferedImage image;
    private BufferedImage[][] animations;
    private int aniTick, aniIndex, aniSpeed = 15;
    private int playerAction = IDLE;
    private int playerDir = -1;
    private boolean moving = false;
    private float totalDistance = 0;
    private float prevX = xDelta;
    private float prevY = yDelta;
    private int x_coordinate;
    private int y_coordinate;
    private int width = 50;
    private int height = 50;
    private boolean gameOver = false;
    private int boxTimer = 0;
    private int count = 0;
    private int boxDelay = 300;
    Random r = new Random();


    public GamePanel() {
        mouseInputs = new MouseInputs(this);
        importImage();
        loadAnimations();
        setPanelSize();
        addKeyListener(new KeyboardInputs(this));
        addMouseListener(mouseInputs);
        addMouseMotionListener(mouseInputs);


    }

    private void loadAnimations() {
        animations = new BufferedImage[9][6];
        for(int j = 0; j < animations.length; j++) {
            for (int i = 0; i < animations[j].length; i++) {
                animations[j][i] = image.getSubimage(i * 64, j * 40, 64, 40);
            }
        }
    }

    private void importImage() {
        InputStream is = getClass().getResourceAsStream("/SpritesGame/player_sprites.png");
        try {
            image = ImageIO.read(is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                is.close();
            } catch(IOException e){
                e.printStackTrace();
            }
        }

    }

    private void setPanelSize() {
        Dimension size = new Dimension(1280, 800);
        setPreferredSize(size);
    }

    public void setDirections(int direction){
        this.playerDir = direction;
        moving = true;

    }
    public void setMoving(boolean moving){
        this.moving = moving;
    }

    private void updateAnimationTick() {
        aniTick++;
        if(aniTick >= aniSpeed){
            aniTick = 0;
            aniIndex++;
            if(aniIndex >= GetSpriteAmount(playerAction)){
                aniIndex = 0;
            }
        }
    }
    private void setAnimation() {
        if(moving){
            playerAction = RUNNING;
        } else {
            playerAction = IDLE;
        }
    }
    private void updatePos() {
        if(moving){
            switch(playerDir){
                case LEFT:
                    xDelta-=5;
                    break;
                case UP:
                    yDelta-=5;
                    break;
                case RIGHT:
                    xDelta+=5;
                    break;
                case DOWN:
                    yDelta+=5;
                    break;
            }
        }
    }
    public void updateGame(){
        if (gameOver){
            return;
        }
        updateAnimationTick();
        setAnimation();
        updatePos();

        float dx = xDelta - prevX;
        float dy = yDelta - prevY;
        totalDistance += Math.sqrt(dx * dx + dy * dy);

        prevX = xDelta;
        prevY = yDelta;

        boxTimer++;
        count++;
        if (boxTimer >= boxDelay) {
            x_coordinate = r.nextInt(0, 1230);
            y_coordinate = r.nextInt(0, 750);
            boxTimer = 0;
        }
        if (count % 720 == 0){
            boxDelay -= 30;
        }
        if (Math.abs(xDelta - x_coordinate) < 10 && Math.abs(yDelta - y_coordinate) < 10) {
            x_coordinate = (int) xDelta;
            y_coordinate = (int) yDelta;
            gameOver = true;
            repaint();
        }


    }


        public void paintComponent (Graphics g){
            super.paintComponent(g);
            g.drawImage(animations[playerAction][aniIndex], (int) xDelta,(int) yDelta, 256,160, null);

                g.setColor(Color.RED);
                g.fillRect(x_coordinate, y_coordinate, width, height);

                g.setColor(Color.BLACK);
                g.setFont(new Font("Arial", Font.BOLD, 24));
                g.drawString("Score: " + (int) totalDistance, 20, 30);

                if (gameOver) {
                    g.setFont(new Font("Arial", Font.BOLD, 60));
                    g.drawString("Game Over", getWidth() / 2 - 150, getHeight() / 2);
                    g.setFont(new Font("Arial", Font.PLAIN, 12));
                    g.drawString("It hit you! P.S: It was so fast that you couldn't see.", getWidth()/2 -120, getHeight()/2 + 30);
            }

        }
    public String getFinalScore() {
            return Integer.toString((int) totalDistance);

    }
    public boolean isGameOver() {
        return gameOver;
    }

}

