package com.logicalprogram;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // ✅ FIXED: Correct spelling of "Scissors"
        String[] choices = {"Rock", "Paper", "Scissors"};

        System.out.println("Welcome to Rock Paper Scissors game");
        System.out.print("Enter your choice: ");

        String userInput = scanner.nextLine().trim();
        // Normalize input
        String userChoice = capitalize(userInput.toLowerCase());

        // ✅ FIXED: Input validation matches correct spelling
        if (!userChoice.equals("Rock") && !userChoice.equals("Paper") && !userChoice.equals("Scissors")) {
            System.out.println("Invalid input! Please choose Rock, Paper, or Scissors.");
            scanner.close();  // Always close scanner if returning early
            return;
        }

        // Computer choice
        String computerChoice = choices[random.nextInt(3)];
        System.out.println("Computer chose: " + computerChoice);

        // ✅ FIXED: Proper if-else structure
        if (userChoice.equals(computerChoice)) {
            System.out.println("It's a tie!");
        } else if (
            (userChoice.equals("Rock") && computerChoice.equals("Scissors")) ||
            (userChoice.equals("Paper") && computerChoice.equals("Rock")) ||
            (userChoice.equals("Scissors") && computerChoice.equals("Paper"))
        ) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }

        scanner.close();
    }

 // Helper to capitalize first letter

    public static String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
