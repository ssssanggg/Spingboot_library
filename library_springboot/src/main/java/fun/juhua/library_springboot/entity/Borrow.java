package fun.juhua.library_springboot.entity;

//导入了MyBatis-Plus中的 IdType 和 TableId 注解，用于指定主键策略。
//导入 DateUtils 工具类（用于日期转换）。
//导入了 Date 类，用于表示借阅和归还时间。
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import fun.juhua.library_springboot.utils.DateUtils;

import java.util.Date;


public class Borrow {//借阅记录
    //读者id
    private String readerID;
    //书籍id
    private String bookID;
    //借出时间
    @TableId(type = IdType.INPUT)//手动输入主键
    private String borrowID;

    private Date borrowTime;
    //归还时间
    private Date returnTime;

    //构造方法，用于创建一个包含所有信息的 Borrow 对象。传入的参数包括 readerID、bookID、borrowTime 和 returnTime
    public Borrow(String readerID, String bookID,String borrowID, Date borrowTime, Date returnTime) {
        this.readerID = readerID;
        this.bookID = bookID;
        this.borrowID = borrowID;
        this.borrowTime = borrowTime;
        this.returnTime = returnTime;
    }

    //构造方法，其中 borrowTime 以字符串形式传入。使用 DateUtils 工具类将 borrowTime 字符串转换为 Date 类型
    public Borrow(String readerID, String bookID,String borrowID, String borrowTime, Date returnTime) {
        this.readerID = readerID;
        this.bookID = bookID;
        this.borrowID=borrowID;
        this.borrowTime = new DateUtils().toDate(borrowTime);
        this.returnTime = returnTime;
    }

    //构造方法，处理只有借出时间的情况（returnTime 为 null）
    public Borrow(String readerID, String bookID, String borrowID,String borrowTime) {
        this.readerID = readerID;
        this.bookID = bookID;
        this.borrowID=borrowID;
        this.borrowTime = new DateUtils().toDate(borrowTime);
        this.returnTime = null;
    }

    public Borrow(String readerID, String bookID, String borrowID,Date borrowTime) {
        this.readerID = readerID;
        this.bookID = bookID;
        this.borrowID=borrowID;
        this.borrowTime = borrowTime;
        this.returnTime = null;
    }

    //无参构造方法
    public Borrow() {
    }

    //toString 方法，用于打印对象的信息
    @Override
    public String toString() {
        return "borrow{" +
                "readerID='" + readerID + '\'' +
                ", bookID='" + bookID + '\'' +
                ", borrowID='"+borrowID+'\''+
                ", borrowTime=" + borrowTime +
                ", returnTime=" + returnTime +
                '}';
    }

    //getter 和 setter 方法
    public String getReaderID() {
        return readerID;
    }

    public void setReaderID(String readerID) {
        this.readerID = readerID;
    }

    public String getBookID() {
        return bookID;
    }

    public void setBookID(String bookID) {
        this.bookID = bookID;
    }

    public String getBorrowID() {
        return borrowID;
    }

    public void setBorrowID(String borrowID) {
        this.borrowID = borrowID;
    }

    public Date getBorrowTime() {
        return borrowTime;
    }

    public void setBorrowTime(Date borrowTime) {
        this.borrowTime = borrowTime;
    }

    public Date getReturnTime() {
        return returnTime;
    }

    public void setReturnTime(Date returnTime) {
        this.returnTime = returnTime;
    }
}
