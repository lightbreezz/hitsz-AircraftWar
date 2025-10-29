package edu.hitsz.Game;

import edu.hitsz.DAO.RecordDao;
import edu.hitsz.Swing.RankList;
import edu.hitsz.aircraft.*;
import edu.hitsz.application.*;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.factory.enemy_factory.*;
import edu.hitsz.factory.prop_factory.*;
import edu.hitsz.prop.*;
import edu.hitsz.prop.Observer;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;

/**
 * 游戏主面板，游戏启动
 *
 * @author hitsz
 */
public abstract class Game extends JPanel {

    private int backGroundTop = 0;

    /**
     * Scheduled 线程池，用于任务调度
     */
    private final ScheduledExecutorService executorService;

    /**
     * 时间间隔(ms)，控制刷新频率
     */
    private int timeInterval = 40;

    private final HeroAircraft heroAircraft;
    protected final List<AbstractAircraft> enemyAircrafts;
    private final List<BaseBullet> heroBullets;
    private final List<BaseBullet> enemyBullets;
    private final List<BaseProp> props;

    // 工厂
    protected EnemyFactory mobEnemyFactory;
    protected EnemyFactory eliteEnemyFactory;
    protected EnemyFactory elitePlusEnemyFactory;
    protected BossEnemyFactory bossEnemyFactory;
    private PropFactory bombFactory;
    private PropFactory hpFactory;
    private PropFactory fireFactory;
    private PropFactory firePlusFactory;

    /**
     * 当前得分
     */
    protected static int score = 0;
    /**
     * 当前时刻
     */
    protected int time = 0;


    // 等级以及数据库
    // 子类可以使用
    protected int difficultyLevel = 1;
    protected RecordDao recordDao;
    /**
     * 屏幕中出现的敌机最大数量
     */
    protected int enemyMaxNumber = 5;
    /**
     * 周期（ms)
     * 指示子弹的发射、敌机的产生频率
     */
    protected int cycleDuration = 600;
    protected int cycleTime = 0;
    // 初始HP
    protected int initHP = 2000;
    /**
     * 精英敌机、道具出现概率
     */
    // 每隔一定周期随机产生一架普通敌机或精英敌机；
    protected double eliteEnemyProbability = 0.2;
    protected double elitePlusEnemyProbability = 0.1;
    // 精英敌机坠毁后随机产生某种向下飞行的道具（或不产生）
    protected double firePropProbability = 0.2;
    protected double bombPropProbability = 0.2;
    protected double hpPropProbability = 0.2;
    protected double firePlusPropProbability = 0.2;
    // boss机出现的分数阈值
    // -1 表述不出现boss
    protected int bossAppearScore = 700;

    // 敌机属性
    protected int mobHp = 30;
    protected int mobSpeedY = 10;
    protected int mobSpeedX = 0;
    protected int mobPower = 10;

    protected int eliteHp = 50;
    protected int eliteSpeedY = 5;
    protected int eliteSpeedX = 0;
    protected int elitePower = 20;

    protected int elitePlusHp = 80;
    protected int elitePlusSpeedY = 10;
    protected int elitePlusSpeedX = 5;
    protected int elitePlusPower = 30;

    protected int bossHp = 300;
    protected int bossShootNum = 10;
    protected int bossPower = 40;

    protected int timethorld = 2000; // 提升一次难度时间阈值
    // 辅助控制变量
    // 这里原本想设置单例模式，但是前后两个boss机不一样，而且后面可以随着分数变化boss属性，因此使用工厂模式
    protected   boolean hasBoss = false;
    // 为了让boss多次出现，直接设置一个boss出现次数，与分数有关系
    protected int bossAppearcnt = 0;
    protected MusicThread bgmMusicThread = null;
    protected MusicThread bossMusicThread = null;
    /**
     * 游戏结束标志
     */
    private boolean gameOverFlag = false;

    // 暂停
    private volatile boolean paused = false;
    private HeroController heroController;
    private static int scoreThrold = 200 ;

    public Game() {
        bgmMusicThread = MusicPlayer.getInstance().playMusic("src/videos/bgm.wav", true);
        // 初始化英雄机参数（仅一次）
        HeroAircraft.initInstance(
                Main.WINDOW_WIDTH / 2,
                Main.WINDOW_HEIGHT - ImageManager.HERO_IMAGE.getHeight(),
                0, 0, initHP);

        // 获取单例实例
        heroAircraft = HeroAircraft.getHeroInstance();

        enemyAircrafts = new LinkedList<>();
        heroBullets = new LinkedList<>();
        enemyBullets = new LinkedList<>();
        props = new LinkedList<>();

        // 创建工厂
        mobEnemyFactory = new MobEnemyFactory();
        eliteEnemyFactory = new EliteEnemyFactory();
        elitePlusEnemyFactory = new ElitePlusEnemyFactory();
        bossEnemyFactory = new BossEnemyFactory();

        bombFactory = new BombFactory();
        hpFactory = new HpFactory();
        fireFactory = new FireFactory();
        firePlusFactory = new FirePlusFactory();

        /**
         * Scheduled 线程池，用于定时任务调度
         * 关于alibaba code guide：可命名的 ThreadFactory 一般需要第三方包
         * apache 第三方库： org.apache.commons.lang3.concurrent.BasicThreadFactory
         */
        this.executorService = new ScheduledThreadPoolExecutor(1,
                new BasicThreadFactory.Builder().namingPattern("game-action-%d").daemon(true).build());

        //启动监听
        heroController = new HeroController(this, heroAircraft);

    }

    public synchronized void togglePause() {
        paused = !paused;
        if (heroController != null) {
            heroController.setPaused(paused);
        }
        System.out.println(paused ? "Paused" : "Resumed");
    }

    public boolean isPaused() {
        return paused;
    }

    /**
     * 游戏启动入口，执行游戏逻辑
     */
    public void action() {

        // 定时任务：绘制、对象产生、碰撞判定、击毁及结束判定
        Runnable task = () -> {
            if (paused) {
                return;
            }

            time += timeInterval;


            // 周期性执行（控制频率）
            if (timeCountAndNewCycleJudge()) {
                System.out.println(time);
                // 新敌机产生
                generateNewEnemyAction();
                // 飞机射出子弹
                shootAction();
            }
            // 判断是否产生boss
            generateBossAction();

            // 子弹移动
            bulletsMoveAction();

            // 飞机移动
            aircraftsMoveAction();

            // 道具移动
            propsMoveAction();

            // 撞击检测
            crashCheckAction();

            // 后处理
            postProcessAction();

            //每个时刻重绘界面
            repaint();

            // 增加难度
            if(time % timethorld == 0 && time / timethorld != 0){
                increaseDifficulty();
            }

            // 处理游戏结束
            if (heroAircraft.getHp() <= 0) {
                handleGameOver();
            }

        };

        /**
         * 以固定延迟时间进行执行
         * 本次任务执行完成后，需要延迟设定的延迟时间，才会执行新的任务
         */
        executorService.scheduleWithFixedDelay(task, timeInterval, timeInterval, TimeUnit.MILLISECONDS);

    }

    //***********************
    //      Action 各部分
    //***********************

    private boolean timeCountAndNewCycleJudge() {
        cycleTime += timeInterval;
        if (cycleTime >= cycleDuration) {
            // 跨越到新的周期
            cycleTime %= cycleDuration;
            return true;
        } else {
            return false;
        }
    }

    private void shootAction() {
        // 敌机射击
        // 类似cpp中auto
        // 引用抽象类指针
        for(AbstractAircraft  enemyAircraft :  enemyAircrafts){
            enemyBullets.addAll(enemyAircraft.shoot());
        }

        // 英雄射击
        heroBullets.addAll(heroAircraft.shoot());
    }

    private void bulletsMoveAction() {
        for (BaseBullet bullet : heroBullets) {
            bullet.forward();
        }
        for (BaseBullet bullet : enemyBullets) {
            bullet.forward();
        }
    }

    private void aircraftsMoveAction() {
        for (AbstractAircraft enemyAircraft : enemyAircrafts) {
            enemyAircraft.forward();
        }
    }

    private void propsMoveAction(){
        for (BaseProp prop : props){
            prop.forward();
        }
    }

//    private void generateNewEnemyAction() {
//        if (enemyAircrafts.size() < enemyMaxNumber) {
//            double rand = Math.random();
//            if (rand > eliteEnemyProbability + elitePlusEnemyProbability) {
//                enemyAircrafts.add(mobEnemyFactory.createEnemy(
//                        (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.MOB_ENEMY_IMAGE.getWidth())),
//                        (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
//                        mobSpeedX,
//                        mobSpeedY,
//                        mobHp,
//                        0,
//                        0,
//                        0
//                ));
//            } else if (rand > elitePlusEnemyProbability) {
//                enemyAircrafts.add(eliteEnemyFactory.createEnemy(
//                        (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.ELITE_ENEMY_IMAGE.getWidth())),
//                        (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
//                        eliteSpeedX,
//                        eliteSpeedY,
//                        eliteHp,
//                        1,
//                        1,
//                        elitePower
//                ));
//            } else {
//                enemyAircrafts.add(elitePlusEnemyFactory.createEnemy(
//                        (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.ELITE_PLUS_ENEMY_IMAGE.getWidth())),
//                        (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
//                        elitePlusSpeedX,
//                        elitePlusSpeedY,
//                        elitePlusHp,
//                        1,
//                        3,
//                        elitePlusPower
//                ));
//            }
//        }
//    }
//
//    private void generateBossAction() {
//        // 若不希望出现 boss，可将 bossAppearScore 设为 -1
//        if (bossAppearScore <= 0) {
//            return;
//        }
//        if (score >= bossAppearScore && score >= bossAppearcnt * bossAppearScore && !hasBoss) {
//            bossAppearcnt += 1;
//            hasBoss = true;
//            bossMusicThread = MusicPlayer.getInstance().playMusicOnce("src/videos/bgm_boss.wav");
//            enemyAircrafts.add(bossEnemyFactory.createEnemy(
//                    (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.BOSS_ENEMY_IAMGE.getWidth())),
//                    (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
//                    10,
//                    0,
//                    bossHp,
//                    3,
//                    bossShootNum,
//                    bossPower
//            ));
//        }
//    }
    public abstract void  generateNewEnemyAction();
    public abstract void  generateBossAction();
    private void addProp(AbstractAircraft enemyAircraft) {
        double rand = Math.random();
        if (rand < bombPropProbability) {
            props.add(bombFactory.createProp(
                    enemyAircraft.getLocationX(),
                    enemyAircraft.getLocationY(),
                    0,
                    6
            ));
        } else if (rand < bombPropProbability + hpPropProbability) {
            props.add(hpFactory.createProp(
                    enemyAircraft.getLocationX(),
                    enemyAircraft.getLocationY(),
                    0,
                    6
            ));
        } else if (rand < bombPropProbability + hpPropProbability + firePropProbability) {
            props.add(fireFactory.createProp(
                    enemyAircraft.getLocationX(),
                    enemyAircraft.getLocationY(),
                    0,
                    6
            ));
        } else if (rand < bombPropProbability + hpPropProbability + firePropProbability + firePlusPropProbability) {
            props.add(firePlusFactory.createProp(
                    enemyAircraft.getLocationX(),
                    enemyAircraft.getLocationY(),
                    0,
                    6
            ));
        }
    }

    private  void  validProp() {
        // 道具生效
        for (BaseProp prop : props){
            if (prop.notValid()){
                continue;
            }
            if (heroAircraft.notValid()){
                break;
            }
            if(prop.crash(heroAircraft) || heroAircraft.crash(prop)){
                if(prop instanceof BombProp){
                    for(AbstractAircraft enemyAircraft : enemyAircrafts){
                        if(enemyAircraft instanceof BossAbstractEnemy){
                            continue;
                        }else{
                            // 强转
                            ((BombProp) prop).addObserver((Observer)enemyAircraft);
                        }
                    }
                    for(BaseBullet bullet : enemyBullets){
                        ((BombProp) prop).addObserver((Observer)bullet);
                    }
                }
                prop.effect(heroAircraft);
                prop.vanish();
            }
        }
    }


    /**
     * 碰撞检测：
     * 1. 敌机攻击英雄
     * 2. 英雄攻击/撞击敌机
     * 3. 英雄获得补给
     */
    private void crashCheckAction() {
        // 敌机子弹攻击英雄
        for (BaseBullet bullet : enemyBullets){
            if (bullet.notValid()){
                continue;
            }
            if (heroAircraft.notValid()){
                break;
            }
            if (heroAircraft.crash(bullet)){
                // 撞击到敌机子弹
                // 损失一定生命值
                heroAircraft.decreaseHp(bullet.getPower());
                bullet.vanish();
            }
        }

        // 英雄子弹攻击敌机
        for (BaseBullet bullet : heroBullets) {
            if (bullet.notValid()) {
                continue;
            }
            for (AbstractAircraft enemyAircraft : enemyAircrafts) {
                if (enemyAircraft.notValid()) {
                    // 已被其他子弹击毁的敌机，不再检测
                    // 避免多个子弹重复击毁同一敌机的判定
                    continue;
                }
                if (enemyAircraft.crash(bullet)) {
                    // 敌机撞击到英雄机子弹
                    // 敌机损失一定生命值
                    MusicPlayer.getInstance().playMusicOnce("src/videos/bullet_hit.wav");
                    enemyAircraft.decreaseHp(bullet.getPower());
                    bullet.vanish();
                    if (enemyAircraft.notValid()) {
                        //获得分数，产生道具补给
                        if (enemyAircraft instanceof EliteAbstractEnemy) {
                            addScore(30);
                            addProp(enemyAircraft);
                        } else if (enemyAircraft instanceof ElitePlusAbstractEnemy) {
                            addScore(50);
                            addProp(enemyAircraft);
                        } else if (enemyAircraft instanceof BossAbstractEnemy) {
                            MusicPlayer.getInstance().stopMusic(bossMusicThread);
                            bossMusicThread = null;
                            addScore(100);
                            addProp(enemyAircraft);
                            addProp(enemyAircraft);
                            addProp(enemyAircraft);
                            hasBoss = false;
                        } else if (enemyAircraft instanceof MobAbstractEnemy) {
                            addScore(10);
                        }
                    }
                }
                // 英雄机 与 敌机 相撞，均损毁
                if (enemyAircraft.crash(heroAircraft) || heroAircraft.crash(enemyAircraft)) {
                    enemyAircraft.vanish();
                    heroAircraft.decreaseHp(Integer.MAX_VALUE);
                }
            }
        }

        validProp();
    }

    /**
     * 后处理：
     * 1. 删除无效的子弹
     * 2. 删除无效的敌机
     * <p>
     * 无效的原因可能是撞击或者飞出边界
     */
    private void postProcessAction() {
        enemyBullets.removeIf(AbstractFlyingObject::notValid);
        heroBullets.removeIf(AbstractFlyingObject::notValid);
        enemyAircrafts.removeIf(AbstractFlyingObject::notValid);
        props.removeIf(AbstractFlyingObject::notValid);
    }

    public abstract void increaseDifficulty();

    private void handleGameOver() {
        // 停止调度器并标记游戏结束
        executorService.shutdown();
        gameOverFlag = true;

        // 音乐处理
        if (bgmMusicThread != null) {
            MusicPlayer.getInstance().stopMusic(bgmMusicThread);
        }
        if (bossMusicThread != null) {
            MusicPlayer.getInstance().stopMusic(bossMusicThread);
        }
        MusicPlayer.getInstance().playMusicOnce("src/videos/game_over.wav");

        System.out.println("Game Over!");

        // 在 EDT 中切换到排行榜并处理得分输入
        SwingUtilities.invokeLater(() -> {
            RankList rankList = new RankList(difficultyLevel);
            String cardName = "rank";
            Main.mainPanel.add(rankList.getMainPanel(), cardName);
            Main.cardLayout.show(Main.mainPanel, cardName);
            Main.mainPanel.revalidate();
            Main.mainPanel.repaint();

            rankList.showRank();
            rankList.getInput(this.score);
            rankList.showRank();
        });
    }


    // 辅助函数
    public static void addScore(int num){
        score += num;
        if(score > scoreThrold){
            scoreThrold += 200;
            try {
                ScoreAnnouncer.announceScore(score);
            } catch (Exception ignored) {}
        }
    }

    //***********************
    //      Paint 各部分
    //***********************

    /**
     * 重写paint方法
     * 通过重复调用paint方法，实现游戏动画
     *
     * @param  g
     */
    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // 绘制背景,图片滚动
        g.drawImage(ImageManager.BACKGROUND_IMAGE, 0, this.backGroundTop - Main.WINDOW_HEIGHT, null);
        g.drawImage(ImageManager.BACKGROUND_IMAGE, 0, this.backGroundTop, null);
        this.backGroundTop += 1;
        if (this.backGroundTop == Main.WINDOW_HEIGHT) {
            this.backGroundTop = 0;
        }

        // 先绘制子弹，后绘制飞机
        // 这样子弹显示在飞机的下层
        paintImageWithPositionRevised(g, enemyBullets);
        paintImageWithPositionRevised(g, heroBullets);

        paintImageWithPositionRevised(g, props);

        paintImageWithPositionRevised(g, enemyAircrafts);

        g.drawImage(ImageManager.HERO_IMAGE, heroAircraft.getLocationX() - ImageManager.HERO_IMAGE.getWidth() / 2,
                heroAircraft.getLocationY() - ImageManager.HERO_IMAGE.getHeight() / 2, null);

        //绘制得分和生命值
        paintScoreAndLife(g);

    }

    private void paintImageWithPositionRevised(Graphics g, List<? extends AbstractFlyingObject> objects) {
        if (objects.size() == 0) {
            return;
        }

        for (AbstractFlyingObject object : objects) {
            BufferedImage image = object.getImage();
            assert image != null : objects.getClass().getName() + " has no image! ";
            g.drawImage(image, object.getLocationX() - image.getWidth() / 2,
                    object.getLocationY() - image.getHeight() / 2, null);
        }
    }

    private void paintScoreAndLife(Graphics g) {
        int x = 10;
        int y = 25;
        g.setColor(new Color(16711680));
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        g.drawString("SCORE:" + this.score, x, y);
        y = y + 20;
        g.drawString("LIFE:" + this.heroAircraft.getHp(), x, y);
    }


}
