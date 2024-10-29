import java.io.IOException;
    public class SayCommand {
        public SayCommand(){
            String textToSay = "I will now show you a photo of me and my favorite flavor";

            ProcessBuilder processBuilder = new ProcessBuilder("say", textToSay);

            try {
                Process process = processBuilder.start();
                process.waitFor(); // Wait for the process to finish
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        }
    }


