import java.util.ArrayList;
import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        ReadCSV r = new ReadCSV();
        ArrayList<SurveyResponse> responses = r.readCSVGetResponses("src/IntermediateMidYearSurvey2425.csv");

        ArrayList<String> sections = new ArrayList<String>();
        ArrayList<Integer> sectionSizes = new ArrayList<Integer>();

        // We can count number of responses for each section, but we need 2 arraylists.
        for (SurveyResponse response : responses) {
            if (!sections.contains(response.Section)) {
                sections.add(response.Section);
                sectionSizes.add(1);
            }
        }
        // TODO: we have to do something with sectionSizes in order to update what is going on
        System.out.println("Number of sections: " + sections.size());
        for (int i = 0; i < sections.size(); i++) {
            // annoying to use two arraylists and 'i' to keep track of them.
            System.out.println(sections.get(i) + ": " + sectionSizes.get(i));
        }

        // We can do this same thing with a hashmap!
        HashMap<String, Integer> sectionSizesMap = new HashMap<String, Integer>();
        // TODO: change this to loop through all responses instead of just getting the
        // first one.
        SurveyResponse response = responses.get(0);
        if (sectionSizesMap.containsKey(response.Section)) {
            sectionSizesMap.put(response.Section, sectionSizesMap.get(response.Section) + 1);
            // increases it by one!
        } else {
            sectionSizesMap.put(response.Section, 1);
        }

        System.out.println("Number of sections: " + sections.size());
        for (String section : sectionSizesMap.keySet()) {
            System.out.println(section + ": " + sectionSizesMap.get(section));
        }

        // For your own practice:
        // Can you find the distribution of responses for how many people thought the
        // number guess game was fun?

        // Can you compare it to the distribution of how many people thought the
        // buzzfeedquiz was fun?

    }
}
