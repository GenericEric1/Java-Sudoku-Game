import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SudokuGenerator {

    public SudokuBoard generateSolvedBoard() {
        final SudokuBoard board = new SudokuBoard();
        final SudokuSolver solver = new SudokuSolver();
        solver.solveRandom(board);
        return board;
    }

    public SudokuBoard generatePuzzle(final int clues) {
        SudokuBoard solvedBoard = generateSolvedBoard();
        SudokuBoard puzzleBoard = new SudokuBoard(solvedBoard.getBoardCopy());

        SudokuSolver solver = new SudokuSolver();

        List<int[]> positions = new ArrayList<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                positions.add(new int[]{i,j});
            }
        }

        Collections.shuffle(positions);

        int removeCells = 81 - clues;

        for (int[] pos: positions) {
            if (removeCells <= 0) break;

            int row = pos[0];
            int col = pos[1];

            int backup = puzzleBoard.getValue(row, col);
            puzzleBoard.setValue(row, col, 0);

            if (!solver.hasUniqueSolution(puzzleBoard)) {
                puzzleBoard.setValue(row, col, backup);
            } else {
                removeCells--;
            }
        }
        return puzzleBoard;
    }

    public SudokuBoard generateEasy() {
        return generatePuzzle(40);
    }

    public SudokuBoard generateMedium() {
        return generatePuzzle(30);
    }

    public SudokuBoard generateHard() {
        return generatePuzzle(25);
    }
}
