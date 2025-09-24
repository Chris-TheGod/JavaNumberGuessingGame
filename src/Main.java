import java.util.Random;
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {

    Random rand = new Random();
    Scanner scanner = new Scanner(System.in);

    System.out.println("Enter the maximum number of guessing: ");
    int guessNumber = scanner.nextInt();

    int randomNumber = rand.nextInt(guessNumber) + 1;
    int guessTracker = 0;

    while (true) {
      System.out.println("Enter your guess(1 - " + guessNumber + "): ");

      int playerGuess = scanner.nextInt();
      guessTracker++;

      if (playerGuess == randomNumber) {
        System.out.println("Congratulations! You win!" + " number of guesses: " + guessTracker);
        break;
      } else if (playerGuess < randomNumber) {
        System.out.println("Nope, correct number is greater than " + playerGuess + " ;)" + " number of guesses: " + guessTracker);
      } else {
        System.out.println("Nope, correct number is lower than " + playerGuess + " ;)" + " number of guesses: " + guessTracker);
      }
    }

    scanner.close();
  }
}
