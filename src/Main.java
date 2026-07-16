import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random rnd = new Random();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            int randomNumber = rnd.nextInt(12) + 1;
            if (randomNumber == 2 || randomNumber == 3 || randomNumber == 12) {
                System.out.println("Craps! You rolled a " + randomNumber);
                break;
            } else if (randomNumber == 7 || randomNumber == 11) {
                System.out.println("You win! You rolled a " + randomNumber);
                break;
            } else {
                System.out.println("You rolled a " + randomNumber + " point");
                System.out.println("would you like to play again?");
                String input = scanner.nextLine().trim();
                if (input.equalsIgnoreCase("n")) {
                    System.out.println("thanks for playing");
                    break;
                }
            }
        }
        scanner.close();
    }
}
