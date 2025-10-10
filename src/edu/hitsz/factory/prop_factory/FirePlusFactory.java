package edu.hitsz.factory.prop_factory;

import edu.hitsz.prop.BaseProp;
import edu.hitsz.prop.FirePlusProp;
import edu.hitsz.prop.FireProp;

public class FirePlusFactory extends PropFactory {
    public BaseProp createProp(int locationX, int locationY, int speedX, int speedY){
        return new FirePlusProp(locationX, locationY, speedX, speedY);
    }
}
