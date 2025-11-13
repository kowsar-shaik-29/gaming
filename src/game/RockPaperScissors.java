package game;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    enum Move { ROCK, PAPER, SCISSORS }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int playerScore = 0, computerScore = 0;

        System.out.println("========================================");
        System.out.println("Welcome to Rock-Paper-Scissors Game!");
        System.out.println("========================================");
        System.out.println("Instructions:");
        System.out.println("Enter 1 for ROCK");
        System.out.println("Enter 2 for PAPER");
        System.out.println("Enter 3 for SCISSORS");
        System.out.println("Enter 0 to EXIT");
        System.out.println("========================================");

        while (true) {
            System.out.print("\nEnter your choice (1-3): ");
            int playerInput = sc.nextInt();

            if (playerInput == 0) {
                System.out.println("\nExiting game... Thanks for playing!");
                break;
            }

            if (playerInput < 1 || playerInput > 3) {
                System.out.println("Invalid input. Please enter 1, 2, or 3.");
                continue;
            }

            Move playerMove = getMove(playerInput);
            Move computerMove = getMove(random.nextInt(3) + 1);

            System.out.println("You chose: " + playerMove);
            System.out.println("Computer chose: " + computerMove);

            int result = getWinner(playerMove, computerMove);

            switch (result) {
                case 1 -> {
                    System.out.println("You WIN this round!");
                    playerScore++;
                }
                case -1 -> {
                    System.out.println("Computer WINS this round!");
                    computerScore++;
                }
                default -> System.out.println("It's a TIE!");
            }

            System.out.println("----------------------------------------");
            System.out.println("Current Score → You: " + playerScore + " | Computer: " + computerScore);
            System.out.println("----------------------------------------");
        }

        System.out.println("\n=========  FINAL RESULT =========");
        if (playerScore > computerScore)
            System.out.println("Congratulations! You WON the game!");
        else if (playerScore < computerScore)
            System.out.println("You LOST the game! Better luck next time!");
        else
            System.out.println("It's a DRAW!");
        System.out.println("========================================");

        sc.close();
    }

    private static Move getMove(int choice) {
        return switch (choice) {
            case 1 -> Move.ROCK;
            case 2 -> Move.PAPER;
            case 3 -> Move.SCISSORS;
            default -> null;
        };
    }

    private static int getWinner(Move player, Move computer) {
        if (player == computer) return 0;
        return switch (player) {
            case ROCK -> (computer == Move.SCISSORS) ? 1 : -1;
            case PAPER -> (computer == Move.ROCK) ? 1 : -1;
            case SCISSORS -> (computer == Move.PAPER) ? 1 : -1;
        };
    }
}
