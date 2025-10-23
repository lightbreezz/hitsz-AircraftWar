// java
package edu.hitsz.Game;

import edu.hitsz.DAO.RecordDaoImpl;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;

import javax.imageio.ImageIO;
import java.io.FileInputStream;
import java.io.IOException;

public class EasyGame extends Game {
    public EasyGame(){
        difficultyLevel = 1;
        // 调整难度参数（简单）
        this.enemyMaxNumber = 4;
        this.cycleDuration = 1000; // 生成/射击周期放慢
        this.eliteEnemyProbability = 0.08;
        this.elitePlusEnemyProbability = 0.03;
        this.timethorld = 10000; // 提高难度时间间隔延长

//        this.initHP = 2000;

        this.mobHp = 25;
        this.mobSpeedY = 8;

        this.eliteHp = 30;
        this.eliteSpeedY = 6;

        this.elitePlusHp = 60;
        this.elitePlusSpeedY = 8;

        this.bossAppearScore = -1; // 简单模式不出现Boss
        // 初始化额外资源
        try {
            recordDao = new RecordDaoImpl(difficultyLevel);
            ImageManager.BACKGROUND_IMAGE = ImageIO.read(new FileInputStream("src/images/bg.jpg"));
        } catch (IOException e){
            throw new RuntimeException("Failed to initialize resources for EasyGame", e);
        }
    }

    @Override
    public void increaseDifficulty() {
        System.out.print("提高难度！");

        // 增加屏幕敌机上限
        if(enemyMaxNumber < 10) {
            enemyMaxNumber += 1;
            System.out.print(String.format("屏幕中出现的敌机最大数量：%d，", enemyMaxNumber));
        } else {
            System.out.print("屏幕中出现的敌机最大数量已达上限，");
        }
        // 缩短生成/射击周期（但设置下限）
        if (cycleDuration >= 500) {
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
        if (mobHp <= 60) {
            mobHp += 1;
            eliteHp += 1;
            elitePlusHp += 1;
            System.out.print("普通敌机血量：" + mobHp + "，精英敌机血量：" + eliteHp + "，超级精英敌机血量：" + elitePlusHp + "。");
        } else {
            System.out.print("敌机血量已达上限。");
        }

        System.out.println();
    }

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

    public void generateBossAction() {
        // easy 模式禁用 Boss（空实现）
    }
}
