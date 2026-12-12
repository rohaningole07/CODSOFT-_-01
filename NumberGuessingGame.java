import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int roundsWon = 0;
        String playAgain = "yes";

        System.out.println("================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("================================");

        while (playAgain.equalsIgnoreCase("yes")) {

            int number = random.nextInt(100) + 1;
            int attempts = 7;
            boolean guessed = false;

            System.out.println("\nGuess a number between 1 and 100.");
            System.out.println("You have 7 attempts.");

            while (attempts > 0) {

                System.out.print("\nEnter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Please enter a number between 1 and 100.");
                    continue;
                }

                attempts--;

                if (guess == number) {

                    System.out.println("\nCongratulations! Correct Guess!");
                    guessed = true;
                    roundsWon++;

                    int score = attempts * 10 + 10;
                    totalScore += score;

                    System.out.println("You earned " + score + " points!");
                    break;

                } else if (guess > number) {

                    System.out.println("Too High! Try a smaller number.");

                } else {

                    System.out.println("Too Low! Try a larger number.");

                }

                System.out.println("Attempts remaining: " + attempts);
            }

            if (!guessed) {
                System.out.println("\nSorry! You lost this round.");
                System.out.println("The correct number was: " + number);
            }

            System.out.println("\n========== SCOREBOARD ==========");
            System.out.println("Rounds Won: " + roundsWon);
            System.out.println("Total Score: " + totalScore);
            System.out.println("================================");

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.next();

        }

        System.out.println("\n========== GAME OVER ==========");
        System.out.println("Total Rounds Won: " + roundsWon);
        System.out.println("Final Score: " + totalScore);
        System.out.println("Thanks for playing!");
        System.out.println("================================");

        sc.close();
    }
}