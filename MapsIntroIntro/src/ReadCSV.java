import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ReadCSV {
    ArrayList<SurveyResponse> responses = new ArrayList<SurveyResponse>();

    public ArrayList<SurveyResponse> readCSVGetResponses(String filename) {
        // read csv
        // for each line, create a new SurveyResponse object
        // add to array list and also add to hashmap
        Scanner scanner;
        try {
            scanner = new Scanner(new File(filename));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] values = line.split(",");
                SurveyResponse SurveyResponse = new SurveyResponse();
                if (values[0].equals("Timestamp")) {
                    continue; // first line
                }
                SurveyResponse.time = values[0]; // 1st column
                SurveyResponse.email = values[1]; // 2nd column
                SurveyResponse.Section = values[2]; // 3rd column
                SurveyResponse.Difficulty_SHELL = Integer.parseInt(values[3]);
                SurveyResponse.Fun_SHELL = Integer.parseInt(values[4]);
                SurveyResponse.Difficulty_BANDIT = Integer.parseInt(values[5]);
                SurveyResponse.Fun_BANDIT = Integer.parseInt(values[6]);
                SurveyResponse.Difficulty_MOVIE = Integer.parseInt(values[7]);
                SurveyResponse.Fun_MOVIE = Integer.parseInt(values[8]);
                SurveyResponse.Difficulty_NUMBER = Integer.parseInt(values[9]);
                SurveyResponse.Fun_NUMBER = Integer.parseInt(values[10]);
                SurveyResponse.Difficulty_BuzzFeed = Integer.parseInt(values[11]);
                SurveyResponse.Fun_BuzzFeed = Integer.parseInt(values[12]);
                responses.add(SurveyResponse);
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return responses;
    }
}
