import java.util.Scanner;

public class TicTacToe {
    private static final int SIZE = 3;
    private static char[][] board = new char[SIZE][SIZE];
    private static char currentplayer = 'X';
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("**** Welcome to Tic Tac Toe ****");
        System.out.println("Instructions for the game:");
        System.out.println("Players take turns entering row and column numbers (0, 1, or 2).");
        System.out.println("Example: Entering '1 2' means Row 1, Column 2.\n");

        boolean playagain;
        do {
            initializeboard();
            playgame();
            playagain = asktoplayagain();
        } while (playagain);

        System.out.println("Thanks for playing Tic Tac Toe! Goodbye!");
    }

    private static void initializeboard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = ' ';
            }
        }
        currentplayer = 'X';
    }

    private static void playgame() {
        boolean gamefinished = false;

        while (!gamefinished) {
            printboard();
            playersmove();

            if (checkwinner(currentplayer)) {
                printboard();
                System.out.println("Congrats Player " + currentplayer + " wins!");
                gamefinished = true;
            } else if (isboardfull()) {
                printboard();
                System.out.println("It's a draw!");
                gamefinished = true;
            } else {
                currentplayer = (currentplayer == 'X') ? 'O' : 'X';
            }
        }
    }

    private static void printboard() {
        System.out.println("\nCurrent Board:");
        for (int i = 0; i < SIZE; i++) {
            System.out.print(" ");
            for (int j = 0; j < SIZE; j++) {
                System.out.print(board[i][j]);
                if (j < SIZE - 1) System.out.print(" | ");
            }
            System.out.println();
            if (i < SIZE - 1) System.out.println("---+---+---");
        }
        System.out.println();
    }

    private static void playersmove() {
        int row, col;

        while (true) {
            System.out.print("Player " + currentplayer + ", enter your move (row and column): ");
            if (!sc.hasNextInt()) {
                sc.next();
                System.out.println("Invalid input. Please enter numbers only (0, 1, or 2).");
                continue;
            }

            row = sc.nextInt();
            if (!sc.hasNextInt()) {
                sc.next();
                System.out.println("Invalid input. Please enter two numbers separated by space.");
                continue;
            }
            col = sc.nextInt();

            if (isvalidmove(row, col)) {
                board[row][col] = currentplayer;
                break;
            } else {
                System.out.println("Invalid move. Try again!");
            }
        }
    }

    private static boolean isvalidmove(int row, int col) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) return false;
        return board[row][col] == ' ';
    }

    private static boolean checkwinner(char player) {
        for (int i = 0; i < SIZE; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player))
                return true;
        }
        if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
            (board[0][2] == player && board[1][1] == player && board[2][0] == player))
            return true;

        return false;
    }

    private static boolean isboardfull() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == ' ') return false;
            }
        }
        return true;
    }

    private static boolean asktoplayagain() {
        System.out.print("Do you want to play again? (y/n): ");
        String response = sc.next().toLowerCase();
        return response.startsWith("y");
    }
}