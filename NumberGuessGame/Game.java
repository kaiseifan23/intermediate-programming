import java.io.FileNotFoundException;

public class Game {
    public static void main(String[] args) throws FileNotFoundException, InterruptedException {
        //calling the NumberGuesser and then WordGuesser games
        int highscore = Integer.MAX_VALUE;
        for (int i = 0; i < 3; i++) {
            NumberGuesser n = new NumberGuesser();
            if (n.attempts < highscore){
                highscore = n.attempts;
                System.out.println("High score is currently: " + highscore);
            }
            if (i == 2){
                System.out.println("Your final high score was " + highscore + "!");
            }
        }
        System.out.println("Now I'm going to load your hangman game:");
        Thread.sleep(2000);
        //creating an object so that user can choose to play again if they want
        WordGuesser guesser = new WordGuesser();
        guesser.playGame();

    }
}
