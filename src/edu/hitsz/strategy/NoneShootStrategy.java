package edu.hitsz.strategy;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;

import java.util.LinkedList;
import java.util.List;

public class NoneShootStrategy implements ShootStrategy {
    public List<BaseBullet> doShoot(int locationX, int locationY, int speedX, int speedY, int direction, int shootNum, int power) {
        return new LinkedList<>();
    }
}
