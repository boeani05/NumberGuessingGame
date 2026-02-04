import difficulty.DifficultyLevel;
import logic.GuessingLogic;
import stopwatch.Timer;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class GuessingApp {
    public static void main(String[] args) {
        GuessingLogic gameLogic = new GuessingLogic();
        Scanner scanner = new Scanner(System.in);
        Timer stopwatch = new Timer();
        boolean doesUserWantToKeepPlaying = true;

        try {
            System.out.println("\n=== Welcome to the Number Guessing Game! ===");
            Thread.sleep(1000);

            while (doesUserWantToKeepPlaying) {
                System.out.println("\n- I'm thinking of a number between 1 and 100 -");
                int numberUserHasToGuess = gameLogic.chooseRandomNumber1To100();
                Thread.sleep(1500);

                System.out.printf("""
                                Please select the difficulty level:
                                
                                1. %s (%d chances)
                                2. %s (%d chances)
                                3. %s (%d chances)
                                """,
                        DifficultyLevel.EASY, DifficultyLevel.EASY.getChances(),
                        DifficultyLevel.MEDIUM, DifficultyLevel.MEDIUM.getChances(),
                        DifficultyLevel.HARD, DifficultyLevel.HARD.getChances());

                int difficultyChoice = checkIfIntInputChoiceIsValid(scanner);

                while (!gameLogic.isDifficultyChoiceValid(difficultyChoice)) {
                    System.err.println("\nPlease enter a difficulty choice between 1 - 3!");
                    difficultyChoice = checkIfIntInputChoiceIsValid(scanner);
                }

                int chances = gameLogic.getChancesBasedOnDifficultyChoice(difficultyChoice);

                System.out.println("\n=== ALRIGHT! Let's start the game! ===");

                Thread.sleep(1000);

                stopwatch.start();
                for (int chance = 1; chance <= chances; chance++) {

                    System.out.printf("%nEnter your %d. guess: %n", chance);

                    int guess = checkIfIntInputChoiceIsValid(scanner);


                    while (!isGuessValid(guess)) {
                        System.err.println("\nThe number is between 1 and 100!");
                        guess = checkIfIntInputChoiceIsValid(scanner);
                    }

                    Thread.sleep(500);
                    boolean didUserGuessNumber = gameLogic.isGuessTheRandomNumber(guess, numberUserHasToGuess);

                    if (didUserGuessNumber) {
                        stopwatch.stop();
                        System.out.printf("%nCongratulations! You guessed the correct number in %d attempts.%nTime needed: %ds%n", chance, stopwatch.timeNeededToGuessNumber());
                        break;
                    }

                    if (chance == chances) {
                        System.out.printf("%nOh no. You couldn't guess the number in %d tries. The number was %d%n", chances, numberUserHasToGuess);
                    }
                }

                Thread.sleep(500);

                System.out.println("\n=== Do you want to play again? (y/n) ===");

                if (!scanner.nextLine().trim().toLowerCase(Locale.ROOT).equals("y")) {
                    doesUserWantToKeepPlaying = false;
                }
            }
        } catch (InterruptedException e) {
            System.err.println("\nProgram was interrupted unexpectedly!");
        }
    }

    private static int checkIfIntInputChoiceIsValid(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.err.println("\nThis is not a valid choice. Try again!");
            } finally {
                scanner.nextLine();
            }
        }
    }

    private static boolean isGuessValid(int guess) {
        return guess > 0 && guess < 101;
    }
}
