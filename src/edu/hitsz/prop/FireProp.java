package edu.hitsz.prop;

public class FireProp extends BaseProp{
    public FireProp(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    public int getActive() {
        System.out.println("FireSupply active!");
        return 1;   //增加一个子弹
    }
}
