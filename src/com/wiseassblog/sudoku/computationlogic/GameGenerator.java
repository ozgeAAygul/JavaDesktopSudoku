package com.wiseassblog.sudoku.computationlogic;

import com.wiseassblog.sudoku.problemdomain.SudokuGame;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class GameGenerator {

    private static List<Integer> getShuffledNumbers(){
        List<Integer> numbers = new ArrayList<>();

        for (int i = 1; i <= SudokuGame.GRID_BOUNDARY; i++) {
            numbers.add(i);
        }

        Collections.shuffle(numbers); //listenin elemanlarını rastgele karıştırıyor.

        return numbers;
    }

    //dolu bir tahta oluşturduk
    private static boolean fillGrid(int[][] grid) {

        int[] emptyCell = SudokuUtilities.findEmptyCell(grid);

        if (emptyCell == null) {
            return true;
        }

        int row = emptyCell[0];
        int col = emptyCell[1];

        for (int number : getShuffledNumbers()) {

            grid[row][col] = number;

            if (!GameLogic.sudokuIsInvalid(grid)){
                if (fillGrid(grid)){
                    return true;
                }
            }

            grid[row][col] = 0;
        }

        return false;
    }

    private static int[][] getSolvedGame() {

        int[][] grid = new int[SudokuGame.GRID_BOUNDARY][SudokuGame.GRID_BOUNDARY];

        if (!fillGrid((grid))) {
            throw new IllegalArgumentException("Sudoku could not be generated.");
        }

        return grid;
    }

    //çözülmüş dolu tahtadan 40 hücre silicez
    private static int[][] unsolveGame(int[][] solvedGame) {

        int[][] grid = SudokuUtilities.copyToNewArray(solvedGame);

        Random random = new Random();

        int removedCells = 0;

        while (removedCells < 40) {
            int row = random.nextInt(SudokuGame.GRID_BOUNDARY);
            int col = random.nextInt(SudokuGame.GRID_BOUNDARY);

            if (grid[row][col] != 0) {
                grid[row][col] = 0;
                removedCells++;
            }
        }

        return grid;
    }

    //oyun oluşturcaz
    public static int[][] getNewGameGrid() {

        int[][] solvedGame = getSolvedGame();

        int[][] grid = unsolveGame(solvedGame);

        return grid;
    }

    /*
    bu kod da üsttekiyle aynı işi yapar ama üsttekini okumak daha kolay
    public static int[][] getNewGameGrid() {
        return unsolveGame(getSolvedGame());
    }
    */

    //yardımcı metodlara dışardan erişmemeize gerek yok ondan onlar private bu olay encapsulation prensibiyle ilişkili
    // dışardan sudokunun nasıl üretildiğinin bilinmesine gerek yok yeni bir sudoku istemeleri yeterli

}
