import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int secretNumber = (int) (Math.random() * 10) + 1; // random 1–10
        int tries = 0;
        boolean win = false;

        System.out.println("Welcome to Guess Game!");
        System.out.println("Guess a number between 1 and 10");

        while (win == false) {
            System.out.print("Enter your guess: ");
            int guess = scan.nextInt();
            tries++;

            if (guess == secretNumber) {
                win = true;
            } else if (guess > secretNumber) {
                System.out.println("Too high!");
            } else {
                System.out.println("Too low!");
            }
        }

        System.out.println("You win! The number was " + secretNumber);
        System.out.println("It took you " + tries + " tries.");
    }
}
