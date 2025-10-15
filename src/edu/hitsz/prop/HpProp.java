package edu.hitsz.prop;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.application.MusicPlayer;

public class HpProp extends BaseProp{
    private int hpIncrease = 30;
    public HpProp(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    public void effect(AbstractAircraft aircraft, boolean turnOn) {
        if(turnOn)
            MusicPlayer.getInstance().playMusicOnce("src/videos/get_supply.wav");
        aircraft.increaseHp(hpIncrease);
        return ;
    }
}
