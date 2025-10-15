package edu.hitsz.prop;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.application.MusicPlayer;
import edu.hitsz.strategy.RingShootStrategy;
import edu.hitsz.strategy.ScatterShootStrategy;
import edu.hitsz.strategy.StraightShootStrategy;

public class FireProp extends BaseProp{
    public FireProp(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    public void effect(AbstractAircraft aircraft, boolean turnOn) {
        if(turnOn)
            MusicPlayer.getInstance().playMusicOnce("src/videos/get_supply.wav");
        // 开启一个线程
        Runnable r = ()->{
            aircraft.setShootStrategy(new ScatterShootStrategy());
            try {
                Thread.sleep(3000); // 休眠3秒
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            aircraft.setShootStrategy(new StraightShootStrategy()); // 3秒后恢复原来的射击方式
        };
        new Thread(r).start();
        return ;
    }
}
