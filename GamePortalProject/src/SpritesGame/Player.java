package SpritesGame;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class Player extends Entity {
    private BufferedImage[][] animations;
    public Player(float x, float y) {
        super(x, y);
    }
    public void update(){

    }
    public void render(){

    }
    private void loadAnimations() {
        InputStream is = getClass().getResourceAsStream("/player_sprites.png");
        try {
            BufferedImage image = ImageIO.read(is);
            animations = new BufferedImage[9][6];
            for(int j = 0; j < animations.length; j++) {
                for (int i = 0; i < animations[j].length; i++) {
                    animations[j][i] = image.getSubimage(i * 64, j * 40, 64, 40);
                }
            }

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
}
