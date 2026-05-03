import java.util.Scanner;

public class Main {
    public static void main(final String[] theArgs) {
        int[][] puzzle = {
                {5,3,0, 0,7,0, 0,0,0},
                {6,0,0, 1,9,5, 0,0,0},
                {0,9,8, 0,0,0, 0,6,0},

                {8,0,0, 0,6,0, 0,0,3},
                {4,0,0, 8,0,3, 0,0,1},
                {7,0,0, 0,2,0, 0,0,6},

                {0,6,0, 0,0,0, 2,8,0},
                {0,0,0, 4,1,9, 0,0,5},
                {0,0,0, 0,8,0, 0,7,9}
        };


        boolean gameOver = false;
        final Scanner sudokuScanner = new Scanner(System.in);
        SudokuBoard board = new SudokuBoard();
        final SudokuSolver solver = new SudokuSolver();
        final SudokuGenerator generator = new SudokuGenerator();

        board = generator.generatePuzzle(30);
        board.initializeFixedCells();

//        solver.solveRandom(board);
        SudokuPrinter.print(board);
//        if (solver.solve(board)) {
//            System.out.println("IT WORKS");
//
//            SudokuPrinter.print(board);
//        } else {
//            System.out.println("ERROR");
//        }
        while (!gameOver) {
            System.out.println("Enter a row: ");
            int row = sudokuScanner.nextInt();
            System.out.println("Enter a column: ");
            int col = sudokuScanner.nextInt();
            System.out.println("Enter a value: ");
            final int value = sudokuScanner.nextInt();
            if (value == -1) {
                gameOver = true;
                break;
            }

            if (!validateNum(row)) {
                System.out.println("Enter a row number between 1-9");
            } else if (!validateNum(col)) {
                System.out.println("Enter a col number between 1-9");
            } else if (!validateNum(value)) {
                System.out.println("Enter a value between 1-9");
            } else {
                row -= 1;
                col -= 1;
                if (board.isValidMove(row, col, value)) {
                    if (!board.setValue(row, col, value)) {
                        System.out.println("Cannot change a fixed cell");
                    } else {
                        SudokuPrinter.print(board);
                    }

                    board.isBoardFull();
                } else {
                    System.out.println("The number being added does not stick to the rules.");
                }

                if (board.isSolved()) {
                    System.out.println("You solved the puzle!");
                    gameOver = true;
                }
            }
        }

    }

    private static boolean validateNum(final int theNum) {
        return theNum >= 1 && theNum <= 9;
    }

}

