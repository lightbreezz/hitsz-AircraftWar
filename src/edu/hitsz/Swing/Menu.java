// src/edu/hitsz/Swing/Menu.java
package edu.hitsz.Swing;

import edu.hitsz.Game.EasyGame;
import edu.hitsz.Game.Game;
import edu.hitsz.Game.HardGame;
import edu.hitsz.Game.MediumGame;
import edu.hitsz.application.HeroController;
import edu.hitsz.application.MusicPlayer;
import edu.hitsz.application.Main;

import javax.swing.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Menu {
    private JButton easyButton;
    private JButton mediumButton;
    private JButton hardButton;
    private JPanel mainPanel;
    private JPanel easyPanel;
    private JPanel mediumPanel;
    private JPanel hardPanel;
    private JPanel musicPanel;
    private JComboBox<String> musicComboBox;
    private JLabel musicLabel;
    private JPanel ModePanel;
    private JLabel ctlLabel;
    private JComboBox<String> ctlComboBox;

    public Menu() {
        easyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Game game = new EasyGame();
                Main.mainPanel.add(game);
                Main.cardLayout.last(Main.mainPanel);
                game.action();
            }
        });

        mediumButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Game game = new MediumGame();
                Main.mainPanel.add(game);
                Main.cardLayout.last(Main.mainPanel);
                game.action();
            }
        });

        hardButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Game game = new HardGame();
                Main.mainPanel.add(game);
                Main.cardLayout.last(Main.mainPanel);
                game.action();
            }
        });

        musicComboBox.addItem("开");
        musicComboBox.addItem("关");
        musicComboBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                String item = e.getItem().toString();
                switch (item) {
                    case "开":
                        MusicPlayer.getInstance().setPlayerOption(true);
                        break;
                    case "关":
                        MusicPlayer.getInstance().setPlayerOption(false);
                        break;
                }
            }
        });

        // 控制方式选择：鼠标 / 键盘
        ctlComboBox.addItem("鼠标");
        ctlComboBox.addItem("键盘");
        ctlComboBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                String item = e.getItem().toString();
                switch (item) {
                    case "鼠标":
                        HeroController.setDefaultControlMode(HeroController.ControlMode.MOUSE);
                        break;
                    case "键盘":
                        HeroController.setDefaultControlMode(HeroController.ControlMode.KEYBOARD);
                        break;
                }
            }
        });

    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Menu");
        frame.setContentPane(new Menu().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
