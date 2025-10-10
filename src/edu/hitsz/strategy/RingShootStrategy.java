package edu.hitsz.strategy;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

public class RingShootStrategy implements ShootStrategy {
    public List<BaseBullet> doShoot(int locationX, int locationY, int speedX, int speedY, int direction, int shootNum, int power) {
        List<BaseBullet> res = new LinkedList<>();
        int x = locationX;
        int y = locationY + direction*2;
        int r = direction > 0 ? 120 : 20;
        int v = 5;
        BaseBullet bullet;
        for(int i=0; i<shootNum; i++){
            // 子弹发射位置相对飞机位置向前偏移
            // 多个子弹环形分散
            double angle = 2 * Math.PI * i/shootNum;
            // 得强转成int
            int bulletX = x + (int)(r*Math.cos(angle));
            int bulletY = y + (int)(r*Math.sin(angle));
            int bulletSpeedX = (int)(v*Math.cos(angle));
            int bulletSpeedY = (int)(v*Math.sin(angle));
            if (direction > 0)
                bullet = new EnemyBullet(bulletX , bulletY, bulletSpeedX, bulletSpeedY, power);
            else
                bullet = new HeroBullet(bulletX, bulletY, bulletSpeedX, bulletSpeedY, power);
            res.add(bullet);
        }
        return res;

    }
}
