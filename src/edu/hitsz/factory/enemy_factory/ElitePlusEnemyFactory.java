package edu.hitsz.factory.enemy_factory;

import edu.hitsz.aircraft.EliteEnemy;
import edu.hitsz.aircraft.ElitePlusEnemy;
import edu.hitsz.aircraft.Enemy;

public class ElitePlusEnemyFactory implements EnemyFactory {
    @Override
    public Enemy createEnemy(int locationX, int locationY, int speedX, int speedY, int hp){
        return new ElitePlusEnemy(locationX, locationY, speedX, speedY, hp);
    }
}
