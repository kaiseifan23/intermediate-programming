import java.io.FileNotFoundException;

public class Game {
    public static void main(String[] args) throws FileNotFoundException, InterruptedException {
        //calling the NumberGuesser and then WordGuesser games
        new NumberGuesser();
        System.out.println("Now I'm going to load your hangman game:");
        Thread.sleep(2000);
        //creating an object so that user can choose to play again if they want
        WordGuesser guesser = new WordGuesser();
        guesser.playGame();

    }
}
