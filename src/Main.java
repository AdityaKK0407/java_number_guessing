import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Let's play \"Guess the right number!\"");
        boolean guessed = false;
        Scanner sc = new Scanner(System.in);
        Game game = new Game(sc);
        while (!guessed) {
            game.takeUserInput();
            guessed = game.isCorrectNumber();
            System.out.println(
                "You have attempted " + game.getNo_of_guesses() + " guessed"
            );
        }
        System.out.println(
            "You guessed the right number in " +
                game.getNo_of_guesses() +
                " guesses!"
        );
        sc.close();
    }
}
