package com.wiseassblog.sudoku.computationlogic;

public class SudokuSolver {


    // recursive backtracking algoritmasını çalıştırır.
    private static boolean solve(int[][] grid) {
        int[] emptyCell = SudokuUtilities.findEmptyCell(grid);

        if (emptyCell == null) {
            return !GameLogic.sudokuIsInvalid(grid);
        }

        int row = emptyCell[0];
        int col = emptyCell[1];

        for (int number = 1; number <= 9; number++) {
            grid[row][col] = number;

            if (!GameLogic.sudokuIsInvalid(grid)) {
                if(solve(grid)) {
                    return true;
                }
            }

            //burada sudokuyu dolduruyoruz ama amacımız doldurmak değil çözülebilir olup olmadığına bakmak
            grid[row][col] = 0;
        }

        return false;
    }

    public static boolean puzzleIsSolvable(int[][] puzzle) {
        // early return eğer invalidse copy ile uğraşman gerekmez
        if (GameLogic.sudokuIsInvalid(puzzle)){
            return false;
        }

        // bu sayede orijinal sudokuyu doldurmuyoruz sadece kopya üzerinden çöülebilir olup olmadığına bakıyoruz
        int[][] copy = SudokuUtilities.copyToNewArray(puzzle);
        return solve(copy);
    }
}
