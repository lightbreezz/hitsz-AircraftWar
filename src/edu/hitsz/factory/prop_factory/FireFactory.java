package edu.hitsz.factory.prop_factory;

import edu.hitsz.prop.BaseProp;
import edu.hitsz.prop.BombProp;
import edu.hitsz.prop.FireProp;

public class FireFactory extends PropFactory{
    @Override
    public BaseProp createProp(int locationX, int locationY, int speedX, int speedY){
        return new FireProp(locationX, locationY, speedX, speedY);
    }
}

