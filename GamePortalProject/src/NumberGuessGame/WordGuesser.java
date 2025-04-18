package NumberGuessGame;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


public class WordGuesser extends JFrame {
    //creating an arraylist so I can add all of the words from a .txt file
    ArrayList<String> wordsArray = new ArrayList<>();
    ArrayList<String> pastGuesses = new ArrayList<>();
    //getting the file
    File wordsFile = new File("src/NumberGuessGame/valid-wordle-words.txt");
    Random random = new Random();
    int range;
    int attempts = 6;
    Scanner sc = new Scanner(System.in);
    //creating an instance of the other class
    HangmanPanel hangmanPanel;

    public WordGuesser() {
        //sets up the JFrame for later
        hangmanPanel = new HangmanPanel();
        setLayout(new BorderLayout());
        add(hangmanPanel, BorderLayout.CENTER);  // Add the HangmanPanel to the JFrame
        setSize(500, 500);  // Set the size of the frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

    }

    public void playGame() throws FileNotFoundException, InterruptedException {
        //passing in the file
        Scanner scanner = new Scanner(wordsFile);
        while (scanner.hasNextLine()) {
            wordsArray.add(scanner.nextLine());
        }
        //adding every word to the arraylist
        range = wordsArray.size();
        //number of words
        int index = random.nextInt(range);
        //creating a random index to obtain a random word
        String word = wordsArray.get(index);
        //creating a sequence of _ to represent the start of hangman that can be changed
        StringBuilder currentState = new StringBuilder("_".repeat(word.length()));
        System.out.println("Welcome to hangman, your word has " + word.length() + " characters!");
        Thread.sleep(1000);
        System.out.println("Please enter your first letter to guess:");


        //running the game loop
        while (attempts > 0 && currentState.toString().contains("_")) {

            String guess = getUserLetter();
            if (pastGuesses.contains(guess)) {
                System.out.println("You already guessed that letter!");
            } else {
                pastGuesses.add(guess);
            }

            if (word.contains(guess)) {
                System.out.println("That is correct!");
                for (int i = 0; i < word.length(); i++) {
                    //if the guess is equal to a letter in the word, then make it equal to the _
                    if (word.charAt(i) == guess.charAt(0)) {
                        currentState.setCharAt(i, guess.charAt(0));
                    }
                }
                System.out.println("The current status of your word is: " + currentState);
                if (currentState.toString().contains("_")) {
                    System.out.println("Please enter another guess:");
                }
            } else {
                attempts--;
                System.out.println("Sorry, that letter is not in the word. You have " + attempts + " attempts left.");
                //invokes the hangmanPanel to add an element to the hangman character.
                hangmanPanel.setAttempts(attempts);
                System.out.println("The current status of your word is: " + currentState);
                //pauses in between to give the user time to read the messages
                Thread.sleep(2000);
                if (attempts == 0) {
                    System.out.println("YOU LOST!");
                    System.out.println("The word was " + word + "!");
                    Thread.sleep(1000);
                    System.out.println("Maybe you can come back next time and try again!");
                    Thread.sleep(1000);
                    return;
                }
                System.out.println("Try entering another guess:");


            }


        }
        if (!currentState.toString().contains("_")) {
            //gives the user the choice to play again
            System.out.println("You have guessed the word!. The word was " + word + ". Enter p to play again or e to exit.");
            String choice = getUserLetter();
            if (choice.equals("p")) {
                playGame();
            } else if (choice.equals("e")) {
                System.out.println("Thank you for playing!");
                return;

            }
        }
    }

    //similar to the getUseInt method but for a String---recursive
    public String getUserLetter() {
        String input = sc.nextLine();
        if (input.length() == 1) {
            return input.toLowerCase();
        } else {
            System.out.println("Please enter a valid letter.");
            sc.next();
            return getUserLetter();
        }
    }
}