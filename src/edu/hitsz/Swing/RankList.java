package edu.hitsz.Swing;

import edu.hitsz.DAO.Record;
import edu.hitsz.DAO.RecordDao;
import edu.hitsz.DAO.RecordDaoImpl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class RankList {
    private JPanel mainPanel;
    private JPanel topPanel;
    private JPanel bottomPanel;
    private JTable rankTable;
    private JLabel levelLabel;
    private JLabel rankLabel;
    private JButton deleteButton;
    private JScrollPane rankScrollPanel;
    private List<Record> records;

    String[] columnNames = {"名次", "玩家名", "得分", "记录时间"};
    String[][] data = new String[10][4]; // 最多显示10条记录
    private RecordDao recordDao;
    DefaultTableModel tableModel;  // 导入表格

    public RankList(int level) {
        System.out.println("当前难度："+level);
        switch (level) {
            case 1:
                levelLabel.setText("难度：EASY");
                break;
            case 2:
                levelLabel.setText("难度：MEDIUM");
                break;
            case 3:
                levelLabel.setText("难度：HARD");
                break;
        }

        try {
            recordDao = new RecordDaoImpl(level);
            records = recordDao.getAll();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        getRank();
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = rankTable.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(deleteButton, "请选择要删除的行！");
                    return;
                }
                // 跳出选择框
                int result = JOptionPane.showConfirmDialog(deleteButton,
                        "是否确定删除选中的玩家？");
                if (result == JOptionPane.YES_OPTION) {
                    try {
                        // 传入的是玩家名，为唯一标识符
                        recordDao.delete(records.get(row));
                        tableModel.removeRow(row);
                        updateTable();
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            }
        });
    }
    // 初始化表格
    private void getRank() {
        data = new String[10][4]; // 重置
        int size = records.size();
        // 只取10个排名
        for (int i = 0; i < 10 && i < size; i++) {
            data[i][0] = String.valueOf(i + 1);
            data[i][1] = records.get(i).getName();
            data[i][2] = String.valueOf(records.get(i).getScore());
            data[i][3] = records.get(i).getTime();
        }
        if(size == 0){
            data[0][0]="无";
            data[0][1]="无";
            data[0][2]="无";
            data[0][3]="无";
        }
    }



    // 更新，每局游戏结束后调用
    private void updateTable() throws IOException, ClassNotFoundException {
        // 打印记录
        recordDao.printAll();
        // 从数据库得到所有的记录
        records = recordDao.getAll();
        // 初始化表格
        getRank();
        showRank();
    }
    // 获取输入
    public void getInput (int score) {
        String name = null;
        name = JOptionPane.showInputDialog("游戏结束，你的分数为"+score+",\n"+"请输入名字记录得分：");
        if (name == null) {
            JOptionPane.showMessageDialog(null, "你点击了取消");
            return;
        }
        if (name.length() == 0) {
            JOptionPane.showMessageDialog(null, "名字不能为空，已自动设置为Username");
            name = "Username";
        } else if (name.length() > 10) {
            JOptionPane.showMessageDialog(null, "名字过长，已自动截断为前10位");
            name = name.substring(0, 10);
        }
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        Record record = new Record(name, score, sdf.format(date));

        try {
            recordDao.add(record);
            updateTable();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public void showRank() {
        // 初始化表格
        getRank();
        tableModel = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // 所有单元格不可编辑
            }
        };
        rankTable.setModel(tableModel);
        rankScrollPanel.setViewportView(rankTable);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("RankList");
        frame.setContentPane(new RankList(1).mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

}
