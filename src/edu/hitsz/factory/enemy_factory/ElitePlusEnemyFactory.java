package edu.hitsz.factory.enemy_factory;

import edu.hitsz.aircraft.EliteAbstractEnemy;
import edu.hitsz.aircraft.ElitePlusAbstractEnemy;
import edu.hitsz.aircraft.AbstractEnemy;

public class ElitePlusEnemyFactory implements EnemyFactory {
    @Override
    public AbstractEnemy createEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int propNum, int shootNum, int power) {
        return new ElitePlusAbstractEnemy(locationX, locationY, speedX, speedY, hp, propNum, shootNum, power);
    }
}
