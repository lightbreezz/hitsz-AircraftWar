package edu.hitsz.factory.enemy_factory;

import edu.hitsz.aircraft.Enemy;
import edu.hitsz.aircraft.MobEnemy;

public class MobEnemyFactory implements EnemyFactory {
    @Override
    public Enemy createEnemy(int locationX, int locationY, int speedX, int speedY, int hp){
        return new MobEnemy(locationX, locationY, speedX, speedY, hp);
    }
}
