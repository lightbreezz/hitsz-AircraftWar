package edu.hitsz.strategy;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

public class ScatterShootStrategy implements ShootStrategy {
    public List<BaseBullet> doShoot(int locationX, int locationY, int speedX, int speedY, int direction, int shootNum, int power) {
        List<BaseBullet> res = new LinkedList<>();
        int bulletX = locationX;
        int bulletY = locationY + direction*2;
        int bulletSpeedX = 0;
        int bulletSpeedY = speedY + direction*5;
        BaseBullet bullet;
        for(int i=0; i<shootNum; i++){
            // 子弹发射位置相对飞机位置向前偏移
            // 多个子弹横向分散
            if (direction > 0)
                bullet = new EnemyBullet(bulletX + (i*2 - shootNum + 1)*10, bulletY, bulletSpeedX, bulletSpeedY, power);
            else
                bullet = new HeroBullet(bulletX + (i*2 - shootNum + 1)*10, bulletY, bulletSpeedX, bulletSpeedY, power);
            res.add(bullet);
        }
        return res;

    }
}
