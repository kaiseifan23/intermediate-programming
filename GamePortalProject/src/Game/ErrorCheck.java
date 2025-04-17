package Game;

import java.util.Scanner;

public class ErrorCheck {
    static Scanner sc = new Scanner(System.in);
    public static int getInt(Scanner sc) {
        if (sc.hasNextInt()) {
            return sc.nextInt();
        } else {
            System.out.println("Please enter an actual valid number.");
            sc.next();
            return getInt(sc);
        }
    }
}
