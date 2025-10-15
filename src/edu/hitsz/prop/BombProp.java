package edu.hitsz.prop;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.application.MusicPlayer;

public class BombProp extends BaseProp{
    public BombProp (int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    public void effect(AbstractAircraft aircraft, boolean turnOn) {
        if(turnOn)
            MusicPlayer.getInstance().playMusicOnce("src/videos/bomb_explosion.wav");
        System.out.println("BombSupply active!");
        return ;
    }
}
