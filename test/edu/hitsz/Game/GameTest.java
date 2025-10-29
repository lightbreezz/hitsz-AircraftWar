// java
package edu.hitsz.Game;

import edu.hitsz.aircraft.HeroAircraft;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 1. testAddScore - 测试 Game.addScore()
 * 2. testHeroInit - 测试 HeroAircraft 在 Game 构造后被正确初始化
 * 3. testActionDoesNotThrow - 调用 action() 不应立即抛出异常
 */
public class GameTest {

    static class TestGame extends Game {
        public TestGame() {
            super();
        }

        @Override
        public void generateNewEnemyAction() {
        }

        @Override
        public void generateBossAction() {
        }

        @Override
        public void increaseDifficulty() {
        }
    }

    @BeforeEach
    void resetScore() {
        // 重置静态分数，保证每个测试独立
        Game.score = 0;
    }

    @Test
    void testAddScore() {
        Game.addScore(50);
        assertEquals(50, Game.score, "Game.addScore 应增加静态分数");
    }

    @Test
    void testHeroInit() {
        TestGame g = new TestGame();
        HeroAircraft hero = HeroAircraft.getHeroInstance();
        assertNotNull(hero, "英雄机实例不应为 null");
        assertEquals(g.initHP, hero.getHp(), "英雄机 HP 应与 Game.initHP 一致");
    }

    @Test
    void testActionDoesNotThrow() {
        TestGame g = new TestGame();
        assertDoesNotThrow(() -> g.action(), "调用 action() 不应立即抛出异常");
    }
}
