package SpritesGame;

import Game.GameWriteable;

public class SpriteGame implements Runnable, GameWriteable {
    private GameWindow gameWindow;
    private GamePanel panel;
    private Thread gameThread;
    private final int FPS_SET = 120;
    private final int UPS_SET = 200;

    public SpriteGame(){

    }
    public void startGameLoop(){
        gameThread = new Thread(this);
        gameThread.start();
    }
    public void update(){
        panel.updateGame();
    }

    @Override
    public void run() {
        double timePerFrame = 1000000000.0 / FPS_SET;
        double timePerUpdate = 1000000000.0 / UPS_SET;
        long now = System.nanoTime();

        long previousTime = System.nanoTime();

        int frames = 0;
        int updates = 0;
        long lastCheck = System.currentTimeMillis();
        double deltaU = 0;
        double deltaF = 0;

        while (!panel.isGameOver()) {
            long currentTime = System.nanoTime();
            deltaU += (currentTime - previousTime)/timePerUpdate;
            deltaF += (currentTime - previousTime)/timePerFrame;
            previousTime = currentTime;
            if(deltaU >= 1){
                update();
                updates++;
                deltaU--;
            }
            if (deltaF >= 1) {
                panel.repaint();
                frames++;
                deltaF--;
            }

            if (System.currentTimeMillis() - lastCheck >= 1000) {
                lastCheck = System.currentTimeMillis();
                System.out.println("FPS: " + frames + " | UPS: " + updates);
                frames = 0;
                updates = 0;

            }

        }
        panel.repaint(); // Final paint to show "Game Over"
        try {
            Thread.sleep(2000); // Pause so player sees it
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean isHighScore(String score, String currentHighScore) {
        if (currentHighScore == null){
            return true;
        }
        float currentScore = Float.parseFloat(score);
        float lastScore = Float.parseFloat(currentHighScore);

        return currentScore > lastScore;
    }

    @Override
    public String getGameName() {
        return "Kai's Sprites";
    }

    @Override
    public void play() {
        panel = new GamePanel();
        gameWindow = new GameWindow(panel);
        panel.requestFocus();
        startGameLoop();

        run();
    }

    @Override
    public String getScore() {
        return panel.getFinalScore();
    }
}
