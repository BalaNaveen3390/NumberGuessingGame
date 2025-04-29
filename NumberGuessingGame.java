import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();
    private static int bestScore = Integer.MAX_VALUE;

    public static void main(String[] args) {
        System.out.println("Welcome to the Number Guessing Game!");
        
        while (true) {
            playGame();
            System.out.print("\nWould you like to play again? (yes/no): ");
            String playAgain = scanner.next().trim().toLowerCase();
            if (!playAgain.equals("yes")) {
                break;
            }
        }
        
        System.out.println("Thanks for playing! Your best score was: " + 
            (bestScore == Integer.MAX_VALUE ? "No completed games" : bestScore + " attempts"));
        scanner.close();
    }

    private static void playGame() {
        // Select difficulty
        int maxAttempts = selectDifficulty();
        int range = getRangeForDifficulty(maxAttempts);
        int randomNumber = random.nextInt(range) + 1;
        int attempts = 0;
        boolean guessedCorrectly = false;
        int score = 1000; // Initial score

        System.out.println("\nI've selected a number between 1 and " + range + ".");
        System.out.println("You have " + maxAttempts + " attempts to guess it!");

        while (attempts < maxAttempts && !guessedCorrectly) {
            int guess = getValidGuess(range);
            attempts++;
            score -= 50; // Decrease score per attempt

            if (guess < randomNumber) {
                System.out.println("Too low! Try again.");
            } else if (guess > randomNumber) {
                System.out.println("Too high! Try again.");
            } else {
                guessedCorrectly = true;
                score += (maxAttempts - attempts) * 100; // Bonus for remaining attempts
                System.out.println("\nCongratulations! You guessed the number in " + attempts + " attempts!");
                System.out.println("Your score: " + score);
                
                // Update best score
                if (attempts < bestScore) {
                    bestScore = attempts;
                    System.out.println("New best score!");
                }
            }

            // Provide hint after half attempts
            if (!guessedCorrectly && attempts == maxAttempts/2) {
                provideHint(randomNumber, range);
            }
        }

        if (!guessedCorrectly) {
            System.out.println("\nGame Over! The number was: " + randomNumber);
            System.out.println("Your score: 0");
        }
    }

    private static int selectDifficulty() {
        System.out.println("\nSelect difficulty:");
        System.out.println("1. Easy (10 attempts)");
        System.out.println("2. Medium (7 attempts)");
        System.out.println("3. Hard (5 attempts)");
        
        while (true) {
            System.out.print("Enter choice (1-3): ");
            try {
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1: return 10;
                    case 2: return 7;
                    case 3: return 5;
                    default:
                        System.out.println("Please enter 1, 2, or 3.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
            }
        }
    }

    private static int getRangeForDifficulty(int maxAttempts) {
        switch (maxAttempts) {
            case 10: return 100;  // Easy: 1-100
            case 7: return 150;   // Medium: 1-150
            case 5: return 200;   // Hard: 1-200
            default: return 100;
        }
    }

    private static int getValidGuess(int range) {
        while (true) {
            System.out.print("Enter your guess (1-" + range + "): ");
            try {
                int guess = scanner.nextInt();
                if (guess >= 1 && guess <= range) {
                    return guess;
                }
                System.out.println("Please enter a number between 1 and " + range + ".");
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
            }
        }
    }

    private static void provideHint(int number, int range) {
        System.out.println("\nHint: The number is " + 
            (number % 2 == 0 ? "even" : "odd") + " and is " +
            (number <= range/2 ? "in the lower half" : "in the upper half") + 
            " of the range.");
    }
}