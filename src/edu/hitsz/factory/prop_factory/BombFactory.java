package edu.hitsz.factory.prop_factory;

import edu.hitsz.prop.BaseProp;
import edu.hitsz.prop.BombProp;

public class BombFactory extends PropFactory{
    @Override
    public BaseProp createProp(int locationX, int locationY, int speedX, int speedY){
        return new BombProp(locationX, locationY, speedX, speedY);
    }
}
