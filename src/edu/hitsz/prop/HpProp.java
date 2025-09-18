package edu.hitsz.prop;

public class HpProp extends BaseProp{
    private int hpIncrease = 30;
    public HpProp(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    public int getActive() {
//        System.out.println("HpSupply active!");
        return hpIncrease;
    }
}
