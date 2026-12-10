package com.wiseassblog.sudoku.persistence;

import com.wiseassblog.sudoku.problemdomain.IStorage;
import com.wiseassblog.sudoku.problemdomain.SudokuGame;
import java.io.*;

//yalnızca veri saklama görevini üstleniyor .
// hata oluştuğunda kullanıcıya nasıl bir uyarı gösterileceğine ilerde uygulamanın kontrol katmanı karar verecek
// bu seperation of concerns (sorumlulukların ayrılmasına) prensibine bir örenk
public class LocalStorageImpl implements IStorage {
    //System.getProperty("user.home") javanın çalıştığı bilgisayardaki kullanıcın ana klasörünün yolunu döndürür
    private static final File GAME_DATA = new File(System.getProperty("user.home"), "gamedata.dat");

    @Override
    public void updateGameData(SudokuGame game) throws IOException {

        //try with resources : bir hata çıkarsa da çıkmazsa da dosyaları kapatıyor (otomatik kapama)
        try(
                // FileOutputStream dosyaya bayt yazabilir ancak bizim elimizde sudoku nesnesi var
                FileOutputStream fileOutputStream = new FileOutputStream(GAME_DATA);
                //elimizdeki nesneyi serialize ederek bayt biçminde FileOutputStream nesnesine aktarabilir
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);

                ){
            objectOutputStream.writeObject(game);
        }

    }

    //override edilen method üstteki metodun izin verdiğinden daha geniş veya farklı bir checked exception fırlatamaz
    @Override
    public SudokuGame getGameData() throws IOException{
        try (
                FileInputStream fileInputStream = new FileInputStream(GAME_DATA);

                ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream)
                ) {
            // casting yapıyoruz çünkü readObject object döndürür.
            return (SudokuGame) objectInputStream.readObject();

        } catch (ClassNotFoundException e) {
            throw new IOException("Game data could not be loaded.", e);
        }
    }
}
