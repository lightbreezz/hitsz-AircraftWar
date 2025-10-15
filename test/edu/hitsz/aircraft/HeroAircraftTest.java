package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HeroAircraftTest {

    @BeforeEach
    @DisplayName("test initInstance")
    void setUp() {
        HeroAircraft.initInstance(100, 200, 0, 10, 300);
        HeroAircraft hero = HeroAircraft.getHeroInstance();
        assertNotNull(hero);
        assertEquals(100, hero.getLocationX());
        assertEquals(200, hero.getLocationY());
        assertEquals(10, hero.getSpeedY());
        assertEquals(300, hero.getHp());
    }

    @Test
    @DisplayName("test singleteon")
    void testSingleton() {
        HeroAircraft hero1 = HeroAircraft.getHeroInstance();
        HeroAircraft hero2 = HeroAircraft.getHeroInstance();
        assertSame(hero1, hero2);
    }


    @Test
    @DisplayName("test shoot method")
    void testShoot() {
        HeroAircraft hero = HeroAircraft.getHeroInstance();
        List<BaseBullet> bullets = hero.shoot();
        assertNotNull(bullets);
        assertFalse(bullets.isEmpty());
    }

    @Test
    @DisplayName("test increase hp")
    void testIncreaseHP() {
        HeroAircraft hero = HeroAircraft.getHeroInstance();
        int oldHp = hero.getHp();
        hero.increaseHp(50);
        assertTrue(hero.getHp() >= oldHp);
        // 测试加血不会超过maxHp
        hero.increaseHp(10000);
        assertEquals(hero.maxHp, hero.getHp());
    }
}