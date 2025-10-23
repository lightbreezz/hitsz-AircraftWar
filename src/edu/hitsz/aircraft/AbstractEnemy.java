package edu.hitsz.aircraft;

import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.prop.BaseProp;

import java.util.List;

public abstract class AbstractEnemy extends AbstractAircraft {
    protected int direction = 1; // 1表示向下，-1表示向上
    protected int propNum = 0;
    protected int shootNum = 0;
    protected int power = 0;

    public AbstractEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int  propNum, int shootNum, int power) {
        super(locationX, locationY, speedX, speedY, hp);
        direction = 1;
        this.propNum = propNum;
        this.shootNum = shootNum;
        this.power = power;
    }

    public void forward(){
        super.forward();
        // 判定 y 轴向下飞行出界
        if (locationY >= Main.WINDOW_HEIGHT || locationY <= 0 ) {
            vanish();
        }
    }

    public List<BaseBullet> shoot() {
        int x = getLocationX();
        int y = getLocationY();
        int speedX = getSpeedX();
        int speedY = getSpeedY();
        return shootStrategy.doShoot(x, y, speedX, speedY, direction, shootNum, power);
    }

    @Override
    public void increaseHp(int hpIncrease) {
        return;
    }
}
