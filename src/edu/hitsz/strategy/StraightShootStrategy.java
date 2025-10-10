package edu.hitsz.strategy;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

public class StraightShootStrategy implements ShootStrategy {
    public List<BaseBullet> doShoot(int locationX, int locationY, int speedX, int speedY, int direction, int shootNum, int power) {
        assert shootNum == 1;// 直射只有一个子弹
        List<BaseBullet> res = new LinkedList<>();
        int bulletX = locationX;
        int bulletY = locationY + direction*2;
        int bulletSpeedX = 0;
        int bulletSpeedY = speedY + direction*5;
        BaseBullet bullet;
        if (direction > 0)
            bullet = new EnemyBullet(bulletX, bulletY, bulletSpeedX, bulletSpeedY, power);
        else
            bullet = new HeroBullet(bulletX, bulletY, bulletSpeedX, bulletSpeedY, power);
        res.add(bullet);
        return res;

    }

}
