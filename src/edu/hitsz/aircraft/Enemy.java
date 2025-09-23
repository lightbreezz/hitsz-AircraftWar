package edu.hitsz.aircraft;

import edu.hitsz.application.Main;

public abstract class Enemy extends AbstractAircraft {
    public Enemy(int locationX, int locationY, int speedX, int speedY, int hp){
        super(locationX, locationY, speedX, speedY, hp);
    }
}
