package edu.hitsz.aircraft;

import edu.hitsz.Game.Game;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.strategy.NoneShootStrategy;
import edu.hitsz.strategy.RingShootStrategy;
import edu.hitsz.strategy.StraightShootStrategy;

import java.util.List;
import edu.hitsz.prop.Observer;

/**
 * 精英敌机
 * 可射击
 *
 * @author cqh
 */
public class EliteAbstractEnemy extends AbstractEnemy implements Observer {
    /**
     * @param locationX 精英机位置x坐标
     * @param locationY 精英机位置y坐标
     * @param speedX 精英机射出的子弹的基准速度
     * @param speedY 精英机射出的子弹的基准速度（横向无速度）
     * @param hp    初始生命值
     */

    public EliteAbstractEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int propNum, int shootNum, int power) {
        super(locationX, locationY, speedX, speedY, hp, propNum, shootNum, power);
        setShootStrategy(new StraightShootStrategy());
    }

    public void update() {
        this.vanish();
        Game.addScore(30);
    }
}
