package edu.hitsz.aircraft;

import edu.hitsz.Game.Game;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.strategy.NoneShootStrategy;
import edu.hitsz.strategy.RingShootStrategy;

import java.util.List;

/**
 * Boss敌机
 * 可射击
 *
 * @author cqh
 */
public class BossAbstractEnemy extends AbstractEnemy {

    public BossAbstractEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int propNum, int shootNum, int power) {
        super(locationX, locationY, speedX, speedY, hp, propNum, shootNum, power);
        setShootStrategy(new RingShootStrategy());
    }

}
