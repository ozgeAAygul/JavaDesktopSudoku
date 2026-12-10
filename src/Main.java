import com.wiseassblog.sudoku.computationlogic.GameGenerator;
import com.wiseassblog.sudoku.constants.GameState;
import com.wiseassblog.sudoku.problemdomain.SudokuGame;
import com.wiseassblog.sudoku.problemdomain.IStorage;
import com.wiseassblog.sudoku.persistence.LocalStorageImpl;

import java.io.IOException;
import java.util.Arrays;

void main() throws IOException{
    int[][] grid = GameGenerator.getNewGameGrid();

    SudokuGame originalGame = new SudokuGame(GameState.NEW, grid);

    // referans tipini interface yapınca daha genel daha az bağımlı oluyor polymorphism örneği
    IStorage storage = new LocalStorageImpl();

    storage.updateGameData(originalGame);

    SudokuGame loadedGame = storage.getGameData();

    System.out.println(originalGame.getGameState() == loadedGame.getGameState());
    System.out.println(Arrays.deepEquals(originalGame.getCopyOfGameState(), loadedGame.getCopyOfGameState()));

}
