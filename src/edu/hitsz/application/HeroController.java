// java
package edu.hitsz.application;

import edu.hitsz.Game.Game;
import edu.hitsz.aircraft.HeroAircraft;

import javax.swing.*;
import java.awt.event.*;

/**
 * 英雄机控制类：内含控制模式，可在运行时切换（鼠标 / 键盘）
 */
public class HeroController {
    public enum ControlMode { MOUSE, KEYBOARD }

    // Menu 静态上下文设置
    public static volatile ControlMode defaultControlMode = ControlMode.MOUSE;
    public static void setDefaultControlMode(ControlMode mode) {
        if (mode != null)
            defaultControlMode = mode;
    }
    public static ControlMode getDefaultControlMode() {
        return defaultControlMode;
    }

    private final Game game;
    private final HeroAircraft heroAircraft;

    private MouseAdapter mouseAdapter;
    private KeyAdapter keyAdapter;
    private Timer moveTimer;
    private HierarchyListener hierarchyListener;

    // 键盘移动状态
    private volatile boolean movingLeft = false;
    private volatile boolean movingRight = false;
    private volatile boolean movingUp = false;
    private volatile boolean movingDown = false;

    private volatile boolean paused = false;

    private volatile ControlMode controlMode = ControlMode.MOUSE;

    public HeroController(Game game, HeroAircraft heroAircraft) {
        this.game = game;
        this.heroAircraft = heroAircraft;
        initListeners();
        // 使用静态默认模式（可以由 Menu 在启动前修改）
        applyMode(defaultControlMode);
    }

    private void initListeners() {
        mouseAdapter = new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (paused) return;
                int x = e.getX();
                int y = e.getY();
                if (x < 0 || x > Main.WINDOW_WIDTH || y < 0 || y > Main.WINDOW_HEIGHT) {
                    return;
                }
                heroAircraft.setLocation(x, y);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                // 点击时确保获得焦点
                game.requestFocusInWindow();
            }
        };

        keyAdapter = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_SPACE:
                        game.togglePause();
                        break;
                    case KeyEvent.VK_LEFT: case KeyEvent.VK_A: movingLeft = true; break;
                    case KeyEvent.VK_RIGHT: case KeyEvent.VK_D: movingRight = true; break;
                    case KeyEvent.VK_UP: case KeyEvent.VK_W: movingUp = true; break;
                    case KeyEvent.VK_DOWN: case KeyEvent.VK_S: movingDown = true; break;
                    default: break;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT: case KeyEvent.VK_A: movingLeft = false; break;
                    case KeyEvent.VK_RIGHT: case KeyEvent.VK_D: movingRight = false; break;
                    case KeyEvent.VK_UP: case KeyEvent.VK_W: movingUp = false; break;
                    case KeyEvent.VK_DOWN: case KeyEvent.VK_S: movingDown = false; break;
                    default: break;
                }
            }
        };

        hierarchyListener = new HierarchyListener() {
            @Override
            public void hierarchyChanged(HierarchyEvent e) {
                if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0 && game.isShowing()) {
                    game.requestFocusInWindow();
                }
            }
        };

        // 定时器用于平滑键盘移动（可调整 speedPxPerSec）
        int delayMs = 16;
        final double speedPxPerSec = 300.0;
        moveTimer = new Timer(delayMs, ev -> {
            double dt = delayMs / 1000.0;
            double dx = 0, dy = 0;
            if (movingLeft)  dx -= speedPxPerSec * dt;
            if (movingRight) dx += speedPxPerSec * dt;
            if (movingUp)    dy -= speedPxPerSec * dt;
            if (movingDown)  dy += speedPxPerSec * dt;

            if (dx == 0 && dy == 0) return;

            int x = (int) Math.round(heroAircraft.getLocationX() + dx);
            int y = (int) Math.round(heroAircraft.getLocationY() + dy);

            x = Math.max(0, Math.min(Main.WINDOW_WIDTH, x));
            y = Math.max(0, Math.min(Main.WINDOW_HEIGHT, y));

            heroAircraft.setLocation(x, y);
        });
        moveTimer.setRepeats(true);
    }


    private void applyMode(ControlMode mode) {
        // 先清理当前模式的注册
        cleanupCurrentMode();
        // 切换到新模式并注册对应监听
        if (mode == ControlMode.MOUSE) {
            game.addMouseListener(mouseAdapter);
            game.addMouseMotionListener(mouseAdapter);
            // 鼠标模式下无需键盘焦点或定时器
            game.addKeyListener(keyAdapter);
            game.setFocusable(true);
            SwingUtilities.invokeLater(() -> game.requestFocusInWindow());
            game.addHierarchyListener(hierarchyListener);
        } else {
            // 注册键盘监听并确保能获取焦点
            game.addKeyListener(keyAdapter);
            game.setFocusable(true);
            SwingUtilities.invokeLater(() -> game.requestFocusInWindow());
            game.addHierarchyListener(hierarchyListener);
            moveTimer.start();
        }
        controlMode = mode;
    }

    private void cleanupCurrentMode() {
        // 移除鼠标监听
        try {
            game.removeMouseListener(mouseAdapter);
            game.removeMouseMotionListener(mouseAdapter);
        } catch (Exception ignored) {}

        // 移除键盘监听、停止定时器、移除层级监听
        try {
            game.removeKeyListener(keyAdapter);
        } catch (Exception ignored) {}
        if (moveTimer.isRunning()) moveTimer.stop();
        try {
            game.removeHierarchyListener(hierarchyListener);
        } catch (Exception ignored) {}

        // 重置键盘状态
        movingLeft = movingRight = movingUp = movingDown = false;
    }

    public synchronized void setPaused(boolean p) {
        if (paused == p) return;
        paused = p;
        if (p) {
            // 停止键盘平滑移动并清除方向状态
            try {
                if (moveTimer != null && moveTimer.isRunning()) moveTimer.stop();
            } catch (Exception ignored) {}
            movingLeft = movingRight = movingUp = movingDown = false;
        } else {
            // 恢复时，若当前为键盘模式则启动定时器
            if (controlMode == ControlMode.KEYBOARD) {
                try {
                    if (moveTimer != null && !moveTimer.isRunning()) moveTimer.start();
                } catch (Exception ignored) {}
            }
        }
    }
}
