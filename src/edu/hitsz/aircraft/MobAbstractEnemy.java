package edu.hitsz.aircraft;

import edu.hitsz.Game.Game;
import edu.hitsz.strategy.NoneShootStrategy;
import edu.hitsz.prop.Observer;
/**
 * 普通敌机
 * 不可射击
 *
 * @author hitsz
 */
public class MobAbstractEnemy extends AbstractEnemy implements Observer {
    public MobAbstractEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int propNum, int shootNum, int power) {
        super(locationX, locationY, speedX, speedY, hp, propNum, shootNum, power);
        setShootStrategy(new NoneShootStrategy());
    }

    public void update() {
        this.vanish();
        Game.addScore(10);
    }
}
