package fun.juhua.library_springboot.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import fun.juhua.library_springboot.entity.Book;
import fun.juhua.library_springboot.entity.Borrow;
import fun.juhua.library_springboot.mapper.BorrowMapper;
import fun.juhua.library_springboot.service.BorrowService;
import org.springframework.stereotype.Service;
//QueryWrapper 用于构建数据库查询条件。
//Borrow 是一个实体类，代表借阅记录。
//BorrowMapper 是一个 Mapper 接口，用于与数据库交互。
//BorrowService 是一个服务接口，定义了一些业务逻辑方法
import javax.annotation.Resource;
import java.util.List;

//依赖注入
@Service
public class BorrowServiceImpl implements BorrowService {
    //使用 @Resource 注解将 BorrowMapper 注入到 BorrowServiceImpl 类中，使其可以直接与数据库交互
    @Resource
    BorrowMapper borrowMapper;

    //@Override 注解表示该方法是对 BorrowService 接口中方法的实现
    @Override
    public List<Borrow> getBorrowList(String bookID, String readerID, String borrowID,String isNull) {
        List<Borrow> borrowList = null;
        QueryWrapper<Borrow> wrapper = new QueryWrapper<>();
        //当bookID和readerID都为空，说明显示全部
        if ((bookID == null || bookID == "") && (readerID == null || readerID == "")&&(borrowID == null || borrowID == "")) {
            //如果isNull为T，查询未归还的书籍
            if ("T".equals(isNull)) {
                borrowList = borrowMapper.selectList(wrapper.isNull("returnTime"));
            } else {
                borrowList = borrowMapper.selectList(null);
            }
        } else if ((bookID == null || bookID == "")&&(borrowID == null || borrowID == "")) {
            //readerID不为空，查询某人所有借阅记录
            //如果isNull为T，查询此人未归还的书籍
            if ("T".equals(isNull)) {
                borrowList = borrowMapper.selectList(wrapper.eq("readerID", readerID).isNull("returnTime"));
            } else {
                borrowList = borrowMapper.selectList(wrapper.eq("readerID", readerID));
            }
        } else if((readerID == null || readerID == "")&&(borrowID == null || borrowID == "")){
            //bookID不为空，查询某人所有借阅记录
            //如果isNull为T，查询此人未归还的书籍
            if ("T".equals(isNull)) {
                borrowList = borrowMapper.selectList(wrapper.eq("bookID", bookID).isNull("returnTime"));
            } else {
                borrowList = borrowMapper.selectList(wrapper.eq("bookID", bookID));
            }
        }else if((bookID == null || bookID == "") && (readerID == null || readerID == "")){
            if ("T".equals(isNull)) {
                borrowList = borrowMapper.selectList(wrapper.eq("borrowID", borrowID).isNull("returnTime"));
            } else {
                borrowList = borrowMapper.selectList(wrapper.eq("borrowID", borrowID));
            }
        }
        return borrowList;
    }

    //public Borrow findById(String borrowID) {
        //return borrowMapper.selectById(borrowID);
    //}



    @Override
    public int updateBorrow(Borrow borrow) {
        QueryWrapper<Borrow> wrapper = new QueryWrapper();
        wrapper.eq("readerID", borrow.getReaderID())
                .eq("bookID", borrow.getBookID())
                .eq("borrowID",borrow.getBorrowID())
                .eq("borrowTime", borrow.getBorrowTime());
        return borrowMapper.update(borrow, wrapper);
    }
    @Override
    public int deleteBorrow(String borrowID) {
        return borrowMapper.deleteById(borrowID);
    }

    /**
     * 判断用户是否超过8本未还，未超过返回1
     *
     * @param readerID
     * @return
     */
    @Override
    public int check(String readerID) {
        QueryWrapper<Borrow> wrapper = new QueryWrapper();
        wrapper.eq("readerID", readerID).isNull("returnTime");
        Long raw = borrowMapper.selectCount(wrapper);
        if (raw < 5) {
            return 1;
        }
        return 0;
    }
    @Override
    public int addBorrow(String readerID, String bookID,String borrowID,String borrowTime) {
        Borrow borrow = new Borrow(readerID,bookID,borrowID,borrowTime);
        return borrowMapper.insert(borrow);
    }
}
