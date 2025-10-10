package edu.hitsz.prop;

public class FirePlusProp extends BaseProp{
    public FirePlusProp(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    public int getActive() {
        System.out.println("FirePlusSupply active!");
        return 1;   //增加一个子弹
    }
}
