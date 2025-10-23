// java
package edu.hitsz.Game;

import edu.hitsz.DAO.RecordDaoImpl;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;
import edu.hitsz.application.MusicPlayer;

import javax.imageio.ImageIO;
import java.io.FileInputStream;
import java.io.IOException;

public class MediumGame extends Game {
    public MediumGame(){
        difficultyLevel = 2;
        // 中等难度参数
        this.enemyMaxNumber = 5;
        this.cycleDuration = 700;
        this.eliteEnemyProbability = 0.15;
        this.elitePlusEnemyProbability = 0.06;
        this.timethorld = 9000;

        this.mobHp = 30;
        this.mobSpeedY = 10;

        this.eliteHp = 50;
        this.eliteSpeedY = 8;

        this.elitePlusHp = 70;
        this.elitePlusSpeedY = 10;

        this.bossAppearScore = 800;
        this.bossHp = 300;

//        this.initHP = 1500;

        try {
            recordDao = new RecordDaoImpl(difficultyLevel);
            ImageManager.BACKGROUND_IMAGE = ImageIO.read(new FileInputStream("src/images/bg3.jpg"));
        } catch (IOException e){
            throw new RuntimeException("Failed to initialize resources for MediumGame", e);
        }
    }

    @Override
    public void increaseDifficulty() {
        System.out.print("提高难度！");

        // 增加屏幕敌机上限
        if(enemyMaxNumber < 13) {
            enemyMaxNumber += 1;
            System.out.print(String.format("屏幕中出现的敌机最大数量：%d，", enemyMaxNumber));
        } else {
            System.out.print("屏幕中出现的敌机最大数量已达上限，");
        }
        // 缩短生成/射击周期（但设置下限）
        if (cycleDuration >= 400) {
            cycleDuration -= 5;
            System.out.print(String.format("敌机射击周期及敌机产生周期：%.2f，", (double)cycleDuration));
        } else {
            System.out.print("敌机射击周期及敌机产生周期已达下限，");
        }

        // 提高精英机出现概率，上限控制
        if (eliteEnemyProbability <= 0.4) {
            eliteEnemyProbability = Math.min(0.4, eliteEnemyProbability + 0.01);
            System.out.print(String.format("精英机概率：%.2f，", eliteEnemyProbability));
        } else {
            System.out.print("精英机概率已达上限，");
        }
        if (elitePlusEnemyProbability <= 0.4) {
            elitePlusEnemyProbability = Math.min(0.4, elitePlusEnemyProbability + 0.01);
            System.out.print(String.format("超级精英机概率：%.2f，", elitePlusEnemyProbability));
        } else {
            System.out.print("超级精英机概率已达上限，");
        }

        // 提升敌机血量（对全部类型略微上调）
        if (mobHp <= 80) {
            mobHp += 1;
            eliteHp += 1;
            elitePlusHp += 1;
            System.out.print("普通敌机血量：" + mobHp + "，精英敌机血量：" + eliteHp + "，超级精英敌机血量：" + elitePlusHp + "。");
        } else {
            System.out.print("敌机血量已达上限。");
        }

        System.out.println();
    }

    @Override
    public void generateNewEnemyAction() {
        if (enemyAircrafts.size() < enemyMaxNumber) {
            double rand = Math.random();
            if (rand > eliteEnemyProbability + elitePlusEnemyProbability) {
                enemyAircrafts.add(mobEnemyFactory.createEnemy(
                        (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.MOB_ENEMY_IMAGE.getWidth())),
                        (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
                        mobSpeedX,
                        mobSpeedY,
                        mobHp,
                        0,
                        0,
                        0
                ));
            } else if (rand > elitePlusEnemyProbability) {
                enemyAircrafts.add(eliteEnemyFactory.createEnemy(
                        (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.ELITE_ENEMY_IMAGE.getWidth())),
                        (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
                        eliteSpeedX,
                        eliteSpeedY,
                        eliteHp,
                        1,
                        1,
                        elitePower
                ));
            } else {
                enemyAircrafts.add(elitePlusEnemyFactory.createEnemy(
                        (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.ELITE_PLUS_ENEMY_IMAGE.getWidth())),
                        (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
                        elitePlusSpeedX,
                        elitePlusSpeedY,
                        elitePlusHp,
                        1,
                        3,
                        elitePlusPower
                ));
            }
        }
    }

    @Override
    public void generateBossAction() {
        if (score >= bossAppearScore && score >= bossAppearcnt * bossAppearScore && !hasBoss) {
            bossAppearcnt += 1;
            hasBoss = true;
//            bossAppearScore += 200;
            bossHp += 50;
            System.out.println("Boss出现！当前血量：" + bossHp + "增加倍数" + (double)bossHp/500);
            bossMusicThread = MusicPlayer.getInstance().playMusic("src/videos/bgm_boss.wav", true);
            enemyAircrafts.add(bossEnemyFactory.createEnemy(
                    (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.BOSS_ENEMY_IAMGE.getWidth())),
                    (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
                    10,
                    0,
                    bossHp,
                    3,
                    bossShootNum,
                    bossPower
            ));
        }
    }
}