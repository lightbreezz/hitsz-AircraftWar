package edu.hitsz.DAO;

import java.io.IOException;
import java.util.List;

public interface RecordDao {
    // 获取所有数据
    abstract public List<Record> getAll() throws IOException,  ClassNotFoundException  ;
    // 获取特定的数据
//    abstract public Record getByName(String name) throws IOException;
    // 保存新的数据，插入到正确的位置
    abstract public void add(Record record) throws IOException;
    // 写入文件
    abstract public void save(List<Record> records) throws IOException;
    // 删除新的数据
    abstract public void delete(String name) throws IOException;
//    abstract public void delete(Record record) throws IOException;
    // 打印所有数据
    abstract public void printAll() throws IOException;

    abstract public void setPath(String path);
    abstract public String getPath();
}
