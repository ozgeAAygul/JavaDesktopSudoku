package com.wiseassblog.sudoku.problemdomain;

import java.io.IOException;

public interface IStorage {
    //Oyunun mevcut durumunu kaydet
    void updateGameData(SudokuGame game) throws IOException;
    //Daha önce kaydedilmiş oyunu geri yükle
    SudokuGame getGameData() throws IOException;
}
