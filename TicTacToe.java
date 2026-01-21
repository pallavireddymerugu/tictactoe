import java.util.*;

public class TicTacToe {
    static char[][] a;
    static int n;
    static char currentPlayer = 'X';
    static String p1, p2;
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first player name:");
        p1 = sc.next();

        System.out.println("Enter second player name:");
        p2 = sc.next();

        System.out.println("Enter number of rows and columns:");
        n = sc.nextInt();
        sc.nextLine();
        a = new char[n][n];

        // Initialize board
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = ' ';
            }
        }

        print();

        while (true) {
            playerMove(sc);
            print();

            if (checkWinner()) {
                System.out.println(
                        (currentPlayer == 'X' ? p1 : p2) +
                        " (" + currentPlayer + ") wins!");
                break;
            }

            if (isBoardFull()) {
                System.out.println("Game Draw!");
                break;
            }

            switchPlayer();
        }

        sc.close();
    }
    static void print() {
        System.out.println("\nBoard:");
        printLine();
        for (int i = 0; i < n; i++) {
            System.out.print("|");
            for (int j = 0; j < n; j++) {
                System.out.print(" " + a[i][j] + " |");
            }
            System.out.println();
            printLine();
        }
    }
    static void printLine() {
        for (int i = 0; i < n; i++) {
            System.out.print("----");
        }
        System.out.println("-");
    }
    static void playerMove(Scanner sc) {
        int row, col;

        while (true) {
            System.out.println(
                    (currentPlayer == 'X' ? p1 : p2) +
                    " (" +currentPlayer + ") enter row and column (0 to " + (n - 1) + "):");
if (!sc.hasNextInt()) {
            System.out.println("Enter numbers only!");
            sc.nextLine();
            continue;
        }
            row = sc.nextInt();
            if (!sc.hasNextInt()) {
                        System.out.println("Please enter BOTH row and column!");
                        sc.nextLine(); // clear line
                        continue;
                    };
            col = sc.nextInt();

            if (row >= 0 && row < n && col >= 0 && col < n && a[row][col] == ' ') {
                a[row][col] = currentPlayer;
                break;
            } else {
                System.out.println("Invalid move, try again!");
            }
        }
    }
    static boolean checkWinner() {

        for (int i = 0; i < n; i++) {
            boolean win = true;
            for (int j = 0; j < n; j++) {
                if (a[i][j] != currentPlayer) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        for (int j = 0; j < n; j++) {
            boolean win = true;
            for (int i = 0; i < n; i++) {
                if (a[i][j] != currentPlayer) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        boolean win = true;
        for (int i = 0; i < n; i++) {
            if (a[i][i] != currentPlayer) {
                win = false;
                break;
            }
        }
        if (win) return true;

        win = true;
        for (int i = 0; i < n; i++) {
            if (a[i][n - 1 - i] != currentPlayer) {
                win = false;
                break;
            }
        }

        return win;
    }

    static void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    static boolean isBoardFull() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (a[i][j] == ' ') return false;
            }
        }
        return true;
    }
}