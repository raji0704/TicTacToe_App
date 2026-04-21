package org.example;

public class TicTactoe_uc1 package org.example;

public class TikTacToa_uc1 {
    // 3x3 board to store 'X', 'O', or '-'
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        initializationBoard();
        printBoard();
    }

    // Fills the board with '-' to indicate empty spots
    static void initializationBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
    }

    // Displays the current state of the board
    static void printBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println(); // Move to the next line after each row
        }
    }
} {
}
