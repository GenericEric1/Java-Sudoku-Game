import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SudokuSolver {

    private int mySolutionCount;

    public boolean solve(final SudokuBoard theBoard) {
        int[] cell = findEmptyCell(theBoard);

        if (cell == null) {
            return true;
        }

        int row = cell[0];
        int col = cell[1];

        for (int i = 1; i <= 9; i++) {
            if (isPlacementValid(theBoard, row, col, i)) {
                theBoard.setValue(row, col, i);

                if (solve(theBoard)) {
                    return true;
                }

                theBoard.setValue(row, col, 0);
            }
        }
        return false;
    }

    public boolean solveRandom(final SudokuBoard theBoard) {
        int[] cell = findEmptyCell(theBoard);

        if (cell == null) {
            return true;
        }

        int row = cell[0];
        int col = cell[1];

        List<Integer> randomList = new ArrayList<>();
        for (int i = 1; i < 10; i++) {
            randomList.add(i);
        }
        Collections.shuffle(randomList);

        for (int i = 0; i < randomList.size(); i++) {
            if (isPlacementValid(theBoard, row, col, randomList.get(i))) {
                theBoard.setValue(row, col, randomList.get(i));

                if (solveRandom(theBoard)) {
                    return true;
                }

                theBoard.setValue(row, col, 0);
            }
        }
        return false;
    }

    public boolean hasUniqueSolution(final SudokuBoard theBoard) {
        mySolutionCount = 0;
        final SudokuBoard copy = new SudokuBoard(theBoard.getBoardCopy());
        solveAndCount(copy);
        return mySolutionCount == 1;
    }

    private void solveAndCount(final SudokuBoard theBoard) {

        if (mySolutionCount > 1) {
            return; // early stop
        }

        int[] cell = findEmptyCell(theBoard);

        if (cell == null) {
            mySolutionCount++;
            return;
        }

        int row = cell[0];
        int col = cell[1];

        for (int num = 1; num <= 9; num++) {

            if (isPlacementValid(theBoard, row, col, num)) {

                theBoard.setValue(row, col, num);

                solveAndCount(theBoard);

                theBoard.setValue(row, col, 0);
            }
        }
    }

    private boolean isPlacementValid(final SudokuBoard theBoard, int row, int col, int num) {
        for (int i = 0; i < 9; i++) {
            if (theBoard.getValue(row, i) == num) {
                return false;
            }
        }

        for (int i = 0; i < 9; i++) {
            if (theBoard.getValue(i, col) == num) {
                return false;
            }
        }

        int rowStart = row - (row % 3);
        int colStart = col - (col % 3);
        for (int i = rowStart; i < rowStart + 3; i++) {
            for (int j = colStart; j < colStart + 3; j++) {
                if (theBoard.getValue(i,j) == num) {
                    return false;
                }
            }
        }

        return true;
    }

    private int[] findEmptyCell(final SudokuBoard theBoard) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (theBoard.getValue(i, j) == 0) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }
}
