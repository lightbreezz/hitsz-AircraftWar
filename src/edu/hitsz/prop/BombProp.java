package edu.hitsz.prop;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.application.MusicPlayer;
import edu.hitsz.prop.Observer;
import java.util.ArrayList;
import java.util.List;

public class BombProp extends BaseProp {
    //观察者列表
    private List<Observer> observerList = new ArrayList<>();

    public BombProp(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }
    //添加观察者
    public void addObserver(Observer observer){
        observerList.add(observer);
    }

    //通知所有观察者
    public void notifyAllObj(){
        for(Observer observer : observerList){
            observer.update();
        }
    }

    //效果
    @Override
    public void effect(AbstractAircraft aircraft){
        MusicPlayer.getInstance().playMusicOnce("src/videos/bomb_explosion.wav");
        System.out.println("BombSupply active!");
        notifyAllObj();
        vanish();
    }
}