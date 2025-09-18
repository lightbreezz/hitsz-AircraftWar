package edu.hitsz.prop;

public class BombProp extends BaseProp{
    public BombProp (int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    public int getActive() {
        System.out.println("BombSupply active!");
        return 0;
    }
}
