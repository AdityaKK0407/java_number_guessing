import java.util.Random;
import java.util.Scanner;

public class Game {

    private static int no_of_guesses = 0;
    int number;
    int guess;
    Scanner sc;

    Game(Scanner sc) {
        Random random = new Random();
        number = random.nextInt(100) + 1;
        this.sc = sc;
    }

    public void takeUserInput() {
        System.out.print("Enter your guess: ");
        guess = sc.nextInt();
        setNo_of_guesses();
    }

    public void closeScanner() {
        sc.close();
    }

    public boolean isCorrectNumber() {
        if (number == guess) {
            System.out.println("You guessed the right number!!");
            return true;
        } else {
            System.out.println("You did not guess the correct number :(");
            if (number > guess) {
                System.out.println("Think bigger");
            } else {
                System.out.println("Think smaller");
            }
            return false;
        }
    }

    public int getNo_of_guesses() {
        return no_of_guesses;
    }

    public void setNo_of_guesses() {
        no_of_guesses++;
    }
}
