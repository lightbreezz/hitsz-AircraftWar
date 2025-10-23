package edu.hitsz.aircraft;

import edu.hitsz.Game.Game;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.strategy.NoneShootStrategy;
import edu.hitsz.strategy.RingShootStrategy;
import edu.hitsz.strategy.ScatterShootStrategy;

import java.util.List;
import edu.hitsz.prop.Observer;

/**
 * 超级精英敌机
 * 可射击
 *
 * @author cqh
 */
public class ElitePlusAbstractEnemy extends AbstractEnemy implements Observer {
    public ElitePlusAbstractEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int propNum, int shootNum, int power) {
        super(locationX, locationY, speedX, speedY, hp, propNum, shootNum, power);
        setShootStrategy(new ScatterShootStrategy());
    }

    public void update() {
        int decreasehp = 30;
        if (getHp() < decreasehp){
            vanish();
            Game.addScore(50);
        } else {
            decreaseHp(decreasehp);
        }
    }
}
