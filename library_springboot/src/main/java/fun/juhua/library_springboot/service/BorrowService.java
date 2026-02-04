package fun.juhua.library_springboot.service;

//导入Borrow实体类，用来封装数据库中的数据
import fun.juhua.library_springboot.entity.Borrow;

import java.util.List;

public interface BorrowService {

    //getBorrowList:通过书本ID、读者ID及是否为null标志查询借阅列表。
    //updateBorrow: 更新指定借阅信息，返回影响行数。
    //check: 检查指定读者ID的相关状态或信息，返回检查结果。
    //addBorrow: 添加一条新的借阅记录，包括读者ID、书本ID和借阅时间，返回添加结果。
    List<Borrow> getBorrowList(String bookID, String readerID, String borrowID,String isNull);

    int updateBorrow(Borrow borrow);

    int check(String readerID);

    int addBorrow(String readerID, String bookID, String borrowID,String borrowTime);

    int deleteBorrow(String borrowID);

    //Borrow findById(String bookID);
}
