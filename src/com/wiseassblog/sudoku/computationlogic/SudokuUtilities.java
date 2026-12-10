package com.wiseassblog.sudoku.computationlogic;

//refactoring: kodun yapısını değiştirmeden yapısını iyileştirme
//Ortak yardımcı methodları burada tutmak don't repeat yourself prensibine uygun olur
public class SudokuUtilities {

    public static int[][] copyToNewArray(int[][] original) {
        int[][] copy = new int[original.length][];

        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i].clone(); // İç dizileri ayrı ayrı cloneluyoruz
        }

        return copy;
    }

    public static int[] findEmptyCell(int[][] grid) {
        for (int row = 0; row < grid.length; row++){
            for (int col = 0; col < grid[row].length; col++){
                if (grid[row][col] == 0) {
                    return new int[]{row, col};
                }
            }
        }

        return null;
    }
}
