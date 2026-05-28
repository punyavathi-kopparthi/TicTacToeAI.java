import java.util.Scanner;

public class TicTacToeAI {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            printBoard();

            playerMove();

            if (checkWin('X')) {
                printBoard();
                System.out.println("You win!");
                break;
            }

            if (isBoardFull()) {
                printBoard();
                System.out.println("Draw!");
                break;
            }

            aiMove();

            if (checkWin('O')) {
                printBoard();
                System.out.println("AI wins!");
                break;
            }
        }
    }

    static void printBoard() {

        System.out.println("-------");

        for (char[] row : board) {
            System.out.println("|" + row[0] + "|" + row[1] + "|" + row[2] + "|");
            System.out.println("-------");
        }
    }

    static void playerMove() {

        int row, col;

        while (true) {

            System.out.print("Enter row (0-2): ");
            row = sc.nextInt();

            System.out.print("Enter col (0-2): ");
            col = sc.nextInt();

            if (board[row][col] == ' ') {
                board[row][col] = 'X';
                break;
            }

            else {
                System.out.println("Position occupied!");
            }
        }
    }

    static void aiMove() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j] == ' ') {
                    board[i][j] = 'O';
                    return;
                }
            }
        }
    }

    static boolean checkWin(char symbol) {

        for (int i = 0; i < 3; i++) {

            if (board[i][0] == symbol &&
                board[i][1] == symbol &&
                board[i][2] == symbol)
                return true;

            if (board[0][i] == symbol &&
                board[1][i] == symbol &&
                board[2][i] == symbol)
                return true;
        }

        if (board[0][0] == symbol &&
            board[1][1] == symbol &&
            board[2][2] == symbol)
            return true;

        if (board[0][2] == symbol &&
            board[1][1] == symbol &&
            board[2][0] == symbol)
            return true;

        return false;
    }

    static boolean isBoardFull() {

        for (char[] row : board) {
            for (char cell : row) {

                if (cell == ' ')
                    return false;
            }
        }

        return true;
    }
}