package edu.hitsz.factory.enemy_factory;

import edu.hitsz.aircraft.AbstractEnemy;

public interface EnemyFactory {
    public abstract AbstractEnemy createEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int propNum, int shootNum, int power);
}
