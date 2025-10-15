package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.HeroBullet;
import edu.hitsz.strategy.RingShootStrategy;
import edu.hitsz.strategy.ScatterShootStrategy;
import edu.hitsz.strategy.ShootStrategy;
import edu.hitsz.strategy.StraightShootStrategy;

import java.util.LinkedList;
import java.util.List;

/**
 * 英雄飞机，游戏玩家操控
 * @author hitsz
 */
public class HeroAircraft extends AbstractAircraft {
    private volatile static HeroAircraft heroInstance;
    // 用于存储初始化参数
    private static int initLocationX = 150;
    private static int initLocationY = 500;
    private static int initSpeedX = 0;
    private static int initSpeedY = 0;
    private static int initHp = 500;

    /**攻击方式 */

    /**
     * 子弹一次发射数量
     */
    private int shootNum = 1;

    /**
     * 子弹伤害
     */
    private int power = 30;

    /**
     * 子弹射击方向 (向上发射：1，向下发射：-1)
     */
    private int direction = -1;

    private int maxShootNum = 1;

//    必须在 getHeroInstance() 之前调用，否则使用默认值
    public static void initInstance(int locationX, int locationY, int speedX, int speedY, int hp) {
        initLocationX = locationX;
        initLocationY = locationY;
        initSpeedX = speedX;
        initSpeedY = speedY;
        initHp = hp;
    }
    /**
     * @param locationX 英雄机位置x坐标
     * @param locationY 英雄机位置y坐标
     * @param speedX 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param speedY 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param hp    初始生命值
     */
    private HeroAircraft(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        setShootStrategy(new StraightShootStrategy());
    }

    public static HeroAircraft getHeroInstance() {
        if(heroInstance == null){
            synchronized (HeroAircraft.class){
                if(heroInstance == null){
                    heroInstance = new HeroAircraft(initLocationX, initLocationY, initSpeedX, initSpeedY, initHp);
                }
            }
        }
        return heroInstance;
    }

    @Override
    public void forward() {
        // 英雄机由鼠标控制，不通过forward函数移动
    }

    @Override
    /**
     * 通过射击产生子弹
     * @return 射击出的子弹List
     */
    public List<BaseBullet> shoot() {
        int x = getLocationX();
        int y = getLocationY();
        int speedX = getSpeedX();
        int speedY = getSpeedY();
        if (shootStrategy instanceof StraightShootStrategy){
            return shootStrategy.doShoot(x, y, speedX, speedY, direction, shootNum, power);
        } else if (shootStrategy instanceof ScatterShootStrategy){
            int scatterShootNum = 3;
            return shootStrategy.doShoot(x, y, speedX, speedY, direction, scatterShootNum, power);
        } else {
            int ringShootNum = 12;
            return shootStrategy.doShoot(x, y, speedX, speedY, direction, ringShootNum, power);
        }
    }

    /**
     * 只有英雄机可以加血
     */
    @Override
    public void increaseHp(int increasehp){
        hp += increasehp;
        if(hp > maxHp){
            hp = maxHp;
        }
    }
    /**
     * 增加弹药，不超过6枚
     */
    public void increaseShootNum(int increasenum){
        shootNum += increasenum;
        if(shootNum > maxShootNum){
            shootNum = maxShootNum;
        }
    }

}
