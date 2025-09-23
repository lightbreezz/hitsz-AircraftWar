package edu.hitsz.factory.prop_factory;

import edu.hitsz.prop.BaseProp;

public abstract class PropFactory {
    public abstract BaseProp createProp(int locationX, int locationY, int speedX, int speedY);
}
