public class SudokuPrinter {

    static void print(final SudokuBoard theBoard) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                final int value = theBoard.getValue(i, j);
                System.out.print(value == 0 ? ". " : value + " ");
                if (j == 2 || j == 5) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i == 2 || i == 5) {
                System.out.println("-------------------");
            }

        }
    }
}
