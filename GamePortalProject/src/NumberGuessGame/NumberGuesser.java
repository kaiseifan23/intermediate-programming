package NumberGuessGame;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class NumberGuesser {
    Scanner scanner = new Scanner(System.in);
    ArrayList <Integer> pastGuesses = new ArrayList<>();
    int attempts = 0;
    //first user inputs
    public NumberGuesser() {
        Random random = new Random();
        System.out.println("What is the lower bound for the range you want?");
        int lowerBound = getUserInt();
        System.out.println("What is the upper bound for the range you want?");
        int upperBound = getUserInt();

        //error catching if the bounds aren't valid
        while (upperBound <= lowerBound) {
            System.out.println("The upper bound must be greater than the lower bound. Please try again.");
            System.out.println("Enter the upper bound of the range:");
            upperBound = getUserInt();
        }
        //random number between the bounds
        int target = random.nextInt(upperBound - lowerBound + 1) + lowerBound;
        int guess = target - 1; //so they are not equal to start
        //continues to run
        while (guess != target) {
            System.out.print("Enter your guess: ");
            guess = getUserInt();
            if (pastGuesses.contains(guess)) {
                System.out.println("You already guessed that number!");
            } else {
                pastGuesses.add(guess);
            }
            attempts++;
            if (guess < target) {
                System.out.println("Too low! Try again.");
            } else if (guess > target) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("Correct! You guessed the number in " + attempts + " attempts.");
            }

        }
    }       //recursive loop for getting user input
            public int getUserInt() {
                if (scanner.hasNextInt()) {
                    return scanner.nextInt();
                } else {
                    System.out.println("Please enter an actual valid number.");
                    scanner.next();
                    return getUserInt();
                }
            }
    public int getAttempts() {
        return attempts;
    }

        }



