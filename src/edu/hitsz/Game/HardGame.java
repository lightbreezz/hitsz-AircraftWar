package edu.hitsz.Game;

import edu.hitsz.DAO.RecordDaoImpl;
import edu.hitsz.application.ImageManager;

import javax.imageio.ImageIO;
import java.io.FileInputStream;
import java.io.IOException;

public class HardGame extends Game {
    public HardGame(){
        difficultyLevel = 3;
        try {
            recordDao = new RecordDaoImpl(difficultyLevel);
            ImageManager.BACKGROUND_IMAGE = ImageIO.read(new FileInputStream("src/images/bg3.jpg"));
        } catch (IOException e){
            throw new RuntimeException("Failed to initialize record DAO", e);
        }
    }
}
