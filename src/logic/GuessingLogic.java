package logic;

import difficulty.DifficultyLevel;

import java.util.Random;

public class GuessingLogic {
    private final static Random RANDOM = new Random();

    public int chooseRandomNumber1To100() {
        return RANDOM.nextInt(100) + 1;
    }

    public int getChancesBasedOnDifficultyChoice(int difficultyChoice) {
        switch (difficultyChoice) {
            case 1:
                return DifficultyLevel.EASY.getChances();
            case 2:
                return DifficultyLevel.MEDIUM.getChances();
            case 3:
                return DifficultyLevel.HARD.getChances();
        }
        System.err.println("\nNot a valid value. Closing program...");
        System.exit(1);
        return -1;
    }

    public boolean isDifficultyChoiceValid(int difficultyChoice) {
        return difficultyChoice > 0 && difficultyChoice < 4;
    }

    public boolean isGuessTheRandomNumber(int guess, int numberUserHasToGuess) {
        if (guess == numberUserHasToGuess) {
            return true;
        }
        if (guess < numberUserHasToGuess) {
            System.out.println("\nIncorrect! The number is greater than " + guess + ".");
            return false;
        }

        System.out.println("\nIncorrect! The number is less than " + guess + ".");
        return false;
    }
}
