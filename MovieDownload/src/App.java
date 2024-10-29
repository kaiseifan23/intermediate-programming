import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

class App {
    public static void main(String[] args) throws Exception {
        // 1. Create a new MoviePosterWriter
        MoviePosterWriter mpw = new MoviePosterWriter();
        // 2. Create a new Movie, pass it in a string of a movie title
        //Movie avengers = new Movie("avengers");
        // 3. use the movie poster writer to set a movie and then write it
        //mpw.setMovieString(avengers.getMovieNameForURL());
        // mpw.write(avengers.getMovieFilename());
        Scanner scanner = new Scanner(System.in);
        // Choose your own movies below and put them into this array! make a loop to repeat steps 2 and 3.
        ArrayList<String> movies = new ArrayList<>();
        // YOUR CODE HERE: in a loop, do steps 2 and 3 for every movie
        while(true){
            String message = "Please name the movie you would like to see.";
            System.out.println(message);
            String movieForArrayList = scanner.nextLine();
            movies.add(movieForArrayList);

            Movie movie = new Movie(movieForArrayList);
            mpw.setMovieString(movie.getMovieNameForURL());
            mpw.write(movie.getMovieFilename());
            String year = mpw.getMovieYear();
            System.out.println("The year that the movie " + movieForArrayList + " was created is " + year + "!");
            System.out.println("The file that has the screenshot of your movie is " + movie.getMovieFilename());
            System.out.println("Would you like to see any other movies: Enter 'y' if yes or 'n' if no");
            String continueChoosing = scanner.nextLine();

            if (continueChoosing.equals("y")) {
                System.out.println("Great!");
            } else if (continueChoosing.equals("n")) {
                System.out.println("All of your movies are now available. Your selected movies were " + movies);
                Thread.sleep(1000);
                break;
            } else {
                System.out.println("Invalid input. Please enter 'y' for yes or 'n' for no. Now I have to terminate your code.");
                Thread.sleep(1000);
                break;
            }
        }
        // the code currently doesn't work if you have a space in the movie name. see below
        // you need to fix getMovieNameForURL() and getMovieFilename() in the Movie.java file.
        //Movie matrix = new Movie("The Matrix");
        //mpw.setMovieString(matrix.getMovieNameForURL());
        // mpw.write(matrix.getMovieFilename());
    }
}
