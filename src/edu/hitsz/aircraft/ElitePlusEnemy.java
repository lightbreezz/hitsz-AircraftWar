package edu.hitsz.aircraft;

import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.strategy.RingShootStrategy;
import edu.hitsz.strategy.ScatterShootStrategy;

import java.util.LinkedList;
import java.util.List;

/**
 * 超级精英敌机
 * 可射击
 *
 * @author cqh
 */
public class ElitePlusEnemy extends Enemy{
    /**攻击方式 */

    /**
     * 子弹一次发射数量
     */
    private int shootNum = 3;
    /**
     * 子弹伤害
     */
    private int power = 15;
    /**
     * 子弹射击方向 (向上发射：1，向下发射：-1)
     */
    private int direction = 1;

    /**
     * @param locationX 精英机位置x坐标
     * @param locationY 精英机位置y坐标
     * @param speedX 精英机射出的子弹的基准速度
     * @param speedY 精英机射出的子弹的基准速度（横向无速度）
     * @param hp    初始生命值
     */

    public  ElitePlusEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        setShootStrategy(new ScatterShootStrategy());
    }
    @Override
    public void forward() {
        super.forward();
        // 判定 y 轴向下飞行出界
        if (locationY >= Main.WINDOW_HEIGHT ) {
            vanish();
        }
        // 判断 左右是否出界
        // 横向超出边界后反向
        // 已经在 AbstractFlyingObject 实现

    }
    @Override
    public List<BaseBullet> shoot() {
        int x = getLocationX();
        int y = getLocationY();
        int speedX = getSpeedX();
        int speedY = getSpeedY();
        return shootStrategy.doShoot(x, y, speedX, speedY, direction, shootNum, power);
    }
}
