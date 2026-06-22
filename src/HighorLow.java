import java.util.Scanner;
import java.util.Random;

public class HighorLow {
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    Random generator = new Random();

    int secret = generator.nextInt(10) + 1;

    int guess = 0;
    String trash = "";
    boolean done = false;

    do {
      System.out.print("Guess a number between 1 and 10: ");
      if (in.hasNextInt()) {
        guess = in.nextInt();
        in.nextLine();
        if (guess >= 1 && guess <= 10) {
          done = true;
        } else {
          System.out.println("\nYour guess must be between 1 and 10!");
        }
      } else {
        trash = in.nextLine();
        System.out.println("\nYou entered: " + trash);
        System.out.println("Please enter a valid whole number!");
      }
    } while (!done);

    System.out.println("The number was: " + secret);

    if (guess == secret) {
      System.out.println("On the money!");
    } else if (guess > secret) {
      System.out.println("Too high!");
    } else {
      System.out.println("Too low!");
    }
  }
}