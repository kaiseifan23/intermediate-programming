
import java.util.Scanner;

public class JavaInterview {
    public static void main(String[] args){
        IceCream();
        new SayCommand();
        new MyFrame();
    }
    public static void IceCream() {
        String name;
        String flavor;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello user, what is your name?");
        name = scanner.nextLine();
        System.out.printf("Hello %s, welcome to my java program. What is your favorite ice cream flavor?", name);
        flavor = scanner.nextLine();
        switch(flavor){
            case "Vanilla":
                System.out.println("Vanilla is also my favorite, yayyyyy!");
                break;
            case "Strawberry":
                System.out.println("Strawberry is very sweet.");
                break;
            case "Chocolate":
                System.out.println("That is the worst flavor ever!");
                break;
            case "Mint Chocolate Chip":
                System.out.println("That is a very popular choice.");
                break;
            default:
                System.out.println("I've never tried that flavor, maybe you could introduce me to it.");
        }
    }


}



