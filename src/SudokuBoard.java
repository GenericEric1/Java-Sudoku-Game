

public class SudokuBoard {
    private final int[][] myBoard;
    private int mySolutionCount;
    private final boolean[][] myFixed = new boolean[9][9];

    public SudokuBoard() {
        myBoard = new int[9][9];
        initializeBoard();
    }

    public SudokuBoard(final int[][] theBoard) {
        myBoard = new int[9][9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                myBoard[i][j] = theBoard[i][j];
            }
        }
    }


    private void initializeBoard() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                myBoard[i][j] = 0;
            }
        }
    }



    public int getValue(final int row, final int col) {
        return myBoard[row][col];
    }

    public int[][] getBoardCopy () {
        int [][] copy = new int[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                copy[i][j] = myBoard[i][j];
            }
        }
        return copy;
    }

    public boolean setValue(int row, int col, int value) {

        if (myFixed[row][col]) {
            return false;
        }
        myBoard[row][col] = value;
        return true;
    }

    public boolean isValidMove(int row, int col, int val) {
        for (int i = 0; i < 9; i++) {
            if (getValue(row, i) == val ) {
                if (i == col) {
                    continue;
                } else {
                    return false;
                }
            }
        }

        for (int i = 0; i < 9; i++) {
            if (getValue(i, col) == val ) {
                if (i == row) {
                    continue;
                } else {
                    return false;
                }
            }
        }

        int rowStart = (row / 3) * 3;
        int colStart = (col / 3) * 3;

        for (int r = rowStart; r <= rowStart + 2; r++) {
            for (int c = colStart; c <= colStart + 2; c++) {
                if (getValue(r,c) == val) {
                    if (r == row && c == col) {
                        continue;
                    } else {
                        return false;
                    }
                }
            }
        }

        return true;

    }

    public boolean isBoardFull(){
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (myBoard[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isFixed(int row, int col) {
        return myFixed[row][col];
    }

    public boolean isSolved() {

        if (!isBoardFull()) return false;

        for (int i = 0; i < 9; i++) {
            if (!isRowValid(i)) {
                return false;
            }
        }

        for (int j = 0; j < 9; j++) {
            if (!isColValid(j)) {
                return false;
            }
        }

        for (int rowStart = 0; rowStart < 9; rowStart += 3) {
            for (int colStart = 0; colStart < 9; colStart += 3) {
                if (!isBoxValid(rowStart, colStart)) {
                    return false;
                }
            }
        }


        return true;
    }

    public void initializeFixedCells() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                myFixed[i][j] = myBoard[i][j] != 0;
            }
        }
    }

    private boolean isRowValid(int row) {
        boolean[] seen = new boolean[10];
        for (int col = 0; col < 9; col++) {
            final int value = myBoard[row][col];

            if (value < 1 || value > 9) return false;


            if (seen[value]) {
                return false;
            } else {
                seen[value] = true;
            }

        }
        return true;
    }

    private boolean isColValid(int col) {

        boolean[] seen = new boolean[10];
        for (int row = 0; row < 9; row++) {
            final int value = myBoard[row][col];

            if (value < 1 || value > 9) return false;


            if (seen[value]) {
                return false;
            } else {
                seen[value] = true;
            }

        }
        return true;
    }

    private boolean isBoxValid(int rowStart, int colStart) {
        boolean[] seen = new boolean[10];

        for (int r = rowStart; r < rowStart + 3; r++) {
            for (int c = colStart; c < colStart + 3; c++) {
                int value = myBoard[r][c];

                if (value < 1 || value > 9) return false;


                if (seen[value]) {
                    return false;
                }

                seen[value] = true;
            }
        }

        return true;
    }









}
