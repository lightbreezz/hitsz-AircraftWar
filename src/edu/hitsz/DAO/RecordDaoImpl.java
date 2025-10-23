package edu.hitsz.DAO;

import java.io.*;
import java.util.*;

public class RecordDaoImpl implements RecordDao {
    private File file;
    private int level;
    private String path = "src/edu/hitsz/DAO/Record_easy.dat";
    // 构造函数
    public RecordDaoImpl(int level) throws IOException {
        switch (level) {
            case 1: this.path = "src/edu/hitsz/DAO/Record_easy.dat"; break;
            case 2: this.path = "src/edu/hitsz/DAO/Record_medium.dat"; break;
            case 3: this.path = "src/edu/hitsz/DAO/Record_hard.dat"; break;
        }
        this.level = level;
        this.file = new File(path);
        if (!file.exists())
            file.createNewFile(); // 最后统一保存
    }

    public List<Record> getAll() throws IOException, ClassNotFoundException  {
        List<Record> records = new ArrayList<>();
        if(file.exists() && file.length() != 0){    // 没有找到判断空的方法，使用长度判断
            //从文件中读取数据
            FileInputStream fileInputStream = new FileInputStream(file);
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            while(fileInputStream.available() > 0){
                records = (List<Record>) objectInputStream.readObject();
            }
            fileInputStream.close();
            objectInputStream.close();
            return records;
        }else{
            return new ArrayList<>();
        }
    }

    public void save(List<Record> records) throws IOException{
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
        objectOutputStream.writeObject(records);
        objectOutputStream.close();
    }

    public void add(Record record) throws IOException{
        List<Record> records;
        try {
            records = getAll();
            // 处理来自getAll的异常
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        records.add(record);
        if(records.size() > 1){
            // lamda表达式
            // 按照降序排列
            Collections.sort(records, (o1, o2) -> o2.getScore()-o1.getScore());
        }
        //将数据写入文件
        save(records);
    }

    public void delete(Record record) throws IOException {
        List<Record> records;
        try {
            records = getAll();
            // 处理来自getAll的异常
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        // 只删除与传入 record 在 name, score, time 三项都相等的第一个记录
        for (Iterator<Record> it = records.iterator(); it.hasNext(); ) {
            Record r = it.next();
            if (Objects.equals(r.getName(), record.getName())
                    && r.getScore() == record.getScore()
                    && Objects.equals(r.getTime(), record.getTime())) {
                it.remove();
                break;
            }
        }
        if(records.size() > 1){
            // lamda表达式
            // 按照降序排列
            Collections.sort(records, (o1, o2) -> o2.getScore()-o1.getScore());
        }
        //将数据写入文件
        save(records);
    }

    @Override
    public void printAll() throws IOException {
        if(file.exists()){
            List<Record> records;
            try {
                records = getAll();
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
            FileWriter fileWriter ;
            fileWriter = new FileWriter("src/edu/hitsz/DAO/Rank.txt");
            int i = 1;
            System.out.println("******************************\n");
            System.out.println("         得分排行榜            \n");
            System.out.println("******************************\n");
            for(Record record : records){
                System.out.println("第"+i+"名: "+record.getName() + "," + record.getScore() + "," + record.getTime());
                fileWriter.write("第"+i+"名: "+record.getName() + "," + record.getScore() + "," + record.getTime()+"\n");
                i++;
            }
            fileWriter.close();
        }
    }

    public void setPath(String path){
        this.path = path;
    }
    public String getPath(){
        return path;
    }
}
