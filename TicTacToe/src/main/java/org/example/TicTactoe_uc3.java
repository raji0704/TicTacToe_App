package org.example;

public class TicTactoe_uc3import java.util.Scanner;

public class TicTacToeUC3 {

    static Scanner scanner = new Scanner(System.in);

    // Method to get user input
    public static int getUserInput() {
        System.out.print("Enter a slot number (1-9): ");

        int slot = scanner.nextInt(); // Read integer input

        return slot; // Return the entered value
    }

    public static void main(String[] args) {
        int userSlot = getUserInput();
        System.out.println("You selected slot: " + userSlot);
    }
} {
}
