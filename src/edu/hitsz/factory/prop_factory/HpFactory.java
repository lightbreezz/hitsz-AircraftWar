package edu.hitsz.factory.prop_factory;

import edu.hitsz.prop.BaseProp;
import edu.hitsz.prop.BombProp;
import edu.hitsz.prop.HpProp;

public class HpFactory extends PropFactory{
    @Override
    public BaseProp createProp(int locationX, int locationY, int speedX, int speedY){
        return new HpProp(locationX, locationY, speedX, speedY);
    }
}

