package SuperStore;

import javax.swing.JOptionPane;

public class Question {
    private int choice;
    Question(String Prompt, Frame frame, String option1, String option2) {
        String[] options = new String[] {option1, option2};
        choice = JOptionPane.showOptionDialog(frame, Prompt,
        null, JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE,
         null, options, options[0]);
    }
    public int getChoice() {
        return choice;
    }
}
