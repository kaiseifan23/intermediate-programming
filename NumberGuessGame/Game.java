import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class Game {
    public static void main(String[] args) throws IOException, InterruptedException {
        //calling the NumberGuesser and then WordGuesser games
        Scanner scanner = new Scanner(System.in);
        Results r = new Results();
        boolean truth = true;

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
            String response = scanner.next();
            if (response.equals("n")) {
                truth = false;
                r.getResults();

            }
        }


            /*System.out.println("Now I'm going to load your hangman game:");
            Thread.sleep(2000);
            //creating an object so that user can choose to play again if they want
            WordGuesser guesser = new WordGuesser();
            guesser.playGame();
*/
    }
}
