package edu.hitsz.strategy;

import edu.hitsz.bullet.BaseBullet;

import java.util.List;

public interface ShootStrategy {
    public abstract List<BaseBullet> doShoot(int locationX, int locationY, int speedX, int speedY, int direction, int shootNum, int power);
}
