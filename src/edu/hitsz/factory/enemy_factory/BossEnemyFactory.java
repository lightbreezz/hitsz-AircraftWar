package edu.hitsz.factory.enemy_factory;

import edu.hitsz.aircraft.BossAbstractEnemy;
import edu.hitsz.aircraft.AbstractEnemy;
import edu.hitsz.aircraft.EliteAbstractEnemy;

public class BossEnemyFactory implements EnemyFactory {
    @Override
    public AbstractEnemy createEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int propNum, int shootNum, int power) {
        return new BossAbstractEnemy(locationX, locationY, speedX, speedY, hp, propNum, shootNum, power);
    }
}
