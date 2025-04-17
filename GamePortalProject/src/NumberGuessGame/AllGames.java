package NumberGuessGame;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;
import Game.Game;
import Game.GameWriteable;

public class AllGames implements GameWriteable {
        //calling the NumberGuesser and then WordGuesser games
        static Scanner scanner = new Scanner(System.in);
        static Results r = new Results();
        static boolean truth = true;
        String final_score;

    @Override
    public String getGameName() {
        return "Kai's Number Guessing Game and Hangman Simulator";
    }

    @Override
    public void play() {
        while (truth) {
            System.out.println("What is your name?");
            String name = scanner.next();
            if (!r.results.containsKey(name)) {
                r.results.put(name, new HashMap<>());
            }
            NumberGuesser n = new NumberGuesser();
            if (r.results.get(name).containsKey(n.attempts)) {
                r.results.get(name).put(n.attempts, r.results.get(name).get(n.attempts) + 1);
            } else {
                r.results.get(name).put(n.attempts, 1);
            }
            System.out.println("Would you like to play again? Enter n for no, or any other key to continue.");
            System.out.println("Reminder: if you play again, you can switch the user if you would like!");
            final_score = String.valueOf(n.getAttempts());
            String response = scanner.next();
            if (response.equals("n")) {
                truth = false;
                r.getResults();

            }
        }

        try {
            System.out.println("Now I'm going to load your hangman game, for fun, not for a high score!");
            Thread.sleep(2000);
        } catch(InterruptedException e){
            System.out.println("Sleep Interrupted!");
        }
        //creating an object so that user can choose to play again if they want
        WordGuesser guesser = new WordGuesser();
        try {
            guesser.playGame();
        } catch (FileNotFoundException | InterruptedException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public String getScore() {
        return final_score;
    }

    @Override
    public boolean isHighScore(String score, String currentHighScore) {
        if (currentHighScore == null){
            return true;
        }
        float currentScore = Float.parseFloat(score);
        float lastScore = Float.parseFloat(currentHighScore);

        return currentScore < lastScore;
    }
}
