package NumberGuessGame;

import java.util.HashMap;
import java.util.Map;

public class Results {
    HashMap<String, HashMap<Integer, Integer>> results = new HashMap<>();

    public void getResults() {
        for (Map.Entry<String, HashMap<Integer, Integer>> outerEntry : results.entrySet()) {
            String outerKey = outerEntry.getKey();
            HashMap<Integer, Integer> innerValues = outerEntry.getValue();
            System.out.println(outerKey + ":");
            for (Map.Entry<Integer, Integer> innerEntry : innerValues.entrySet()) {
                int innerKey = innerEntry.getKey();
                int innerValue = innerEntry.getValue();
                System.out.println("{" + innerKey + ", " + innerValue + "} - guessed the number " + innerKey + " with a frequency of " + innerValue);

            }
        }
    }
}


