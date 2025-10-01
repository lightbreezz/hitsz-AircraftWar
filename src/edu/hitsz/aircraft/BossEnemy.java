package edu.hitsz.aircraft;

import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;

import java.util.LinkedList;
import java.util.List;

/**
 * Boss敌机
 * 可射击
 *
 * @author cqh
 */
public class BossEnemy extends Enemy{
    /**攻击方式 */

    /**
     * 子弹一次发射数量
     */
    private int shootNum = 20;
    /**
     * 子弹伤害
     */
    private int power = 10;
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

    public  BossEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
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
    private int cnt = 0;
    @Override
    public List<BaseBullet> shoot() {
        List<BaseBullet> res = new LinkedList<>();
        int x = this.getLocationX();
        int y = this.getLocationY() + direction*2;
        int r = 120;
        int v = 5;
        BaseBullet bullet;
        if (cnt % 5 != 0){
            cnt++;
            return res;
        }
        for(int i=0; i<shootNum; i++){
            // 子弹发射位置相对飞机位置向前偏移
            // 多个子弹环形分散
            double angle = 2 * Math.PI * i/shootNum;
            // 得强转成int
            int bulletX = x + (int)(r*Math.cos(angle));
            int bulletY = y + (int)(r*Math.sin(angle));
            int speedX = (int)(v*Math.cos(angle));
            int speedY = (int)(v*Math.sin(angle));
            bullet = new EnemyBullet(bulletX , bulletY, speedX, speedY, power);
            res.add(bullet);
        }
        cnt++;
        return res;

    }
}
