package fun.juhua.library_springboot.controller;
//导入相关的类与接口，包括实体类 Book、Borrow、Reader，服务接口 BookService、BorrowService、ReaderService，以及Spring Framework中的 Controller、Model、RequestMapping、ResponseBody
import fun.juhua.library_springboot.entity.Book;
import fun.juhua.library_springboot.entity.Borrow;
import fun.juhua.library_springboot.entity.Reader;
import fun.juhua.library_springboot.mapper.BookMapper;
import fun.juhua.library_springboot.service.BookService;
import fun.juhua.library_springboot.service.BorrowService;
import fun.juhua.library_springboot.service.ReaderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
//导入其他依赖类，如 Resource（用于依赖注入）、HttpSession（用于管理会话）、Date（用于处理日期）、List（用于处理列表）
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.List;
//使用 @Controller 注解将 BorrowController 类标记为一个Spring MVC控制器，用于处理HTTP请求
@Controller
public class BorrowController {
    //使用 @Resource 注解将 BorrowService、BookService、ReaderService 接口的实现类注入到 BorrowController 中，以便在类的方法中使用这些服务
    @Resource
    BorrowService borrowServiceImpl;
    @Resource
    BookService bookService;
    @Resource
    ReaderService readerServiceImpl;


    //将方法 toBorrowList 映射到路径 /admin/toBorrowList，用于展示借阅列表页面。方法参数包括 bookID、readerID、isNull（用于过滤条件）和 Model（用于向视图传递数据）
    //调用 BorrowService 的 getBorrowList 方法获取符合条件的借阅列表，并将其添加到 Model 中，然后返回 admin/borrowList 视图名称
    @RequestMapping("/admin/toBorrowList")
    public String toBorrowList(String bookID, String readerID, String borrowID,String isNull, Model model) {
        List<Borrow> borrowList = borrowServiceImpl.getBorrowList(bookID, readerID,borrowID, isNull);
        model.addAttribute("borrowList", borrowList);
        return "admin/borrowList";
    }
    //将方法 toReaderBorrow 映射到路径 /reader/toReaderBorrow，用于展示当前读者的借阅列表。方法参数包括 HttpSession（用于获取当前登录用户）、isNull 和 Model
    //从HttpSession 中获取当前登录的 Reader 对象，调用 BorrowService 获取该读者的借阅列表，并将其添加到 Model 中，然后返回 reader/borrowList 视图名称
    @RequestMapping("/reader/toReaderBorrow")
    public String toReaderBorrow(HttpSession httpSession, String isNull, Model model) {
        Reader reader = (Reader) httpSession.getAttribute("user");
        List<Borrow> borrowList = borrowServiceImpl.getBorrowList(null, reader.getId(),null,isNull);
        model.addAttribute("borrowList", borrowList);
        model.addAttribute("user", reader);
        return "reader/borrowList";
    }

    //将方法 toReturnBook 映射到路径 /admin/toReturnBook，并通过 @ResponseBody 注解直接返回 JSON 字符串。用于处理还书操作。方法参数包括 readerID、bookID 和 borrowTime
    //将 borrowTime 字符串格式化为标准时间格式，创建一个新的 Borrow 对象，并调用 BookService 的 returnBook 方法尝试归还图书。如果操作成功，则更新借阅记录并返回成功的状态和消息，反之则返回失败消息
    @RequestMapping("/admin/toReturnBook")
    @ResponseBody
    public String toReturnBook(String readerID, String bookID,String borrowID,String borrowTime) {
        borrowTime = borrowTime.toString().replace("T", " ").replace(".000+08:00", "");
        Borrow borrow = new Borrow(readerID, bookID,borrowID, borrowTime, new Date());
        Date borrowDate = borrow.getBorrowTime();
        long days = (System.currentTimeMillis() - borrowDate.getTime()) / (1000 * 60 * 60 * 24);
        int state = bookService.returnBook(bookID);
        String msg = "归还失败，请重试！";
        if (state == 1) {
            state = borrowServiceImpl.updateBorrow(borrow);
            msg = (days > 7) ? "归还成功！逾期罚款！" : "归还成功！";
        }
        return "{\"state\":" + state + ",\"msg\":\"" + msg + "\"}";
    }
    //将方法 toAddBorrow 映射到路径 /admin/toAddBorrow，用于展示添加借阅记录的页面。方法参数为 Model
    //调用 ReaderService 和 BookService 获取所有读者和书籍的列表，将其添加到 Model 中，然后返回 admin/addBorrow 视图名称
    @RequestMapping("/admin/toAddBorrow")
    public String toAddBorrow(Model model) {
        List<Reader> readerList = readerServiceImpl.getReaderList(null, null);
        List<Book> bookList = bookService.getBookList(null, null);
        model.addAttribute("readerList", readerList);
        model.addAttribute("bookList", bookList);
        return "admin/addBorrow";
    }


    //将方法 addBorrow 映射到路径 /admin/AddBorrow，并通过 @ResponseBody 注解直接返回 JSON 字符串。用于处理添加借阅记录的操作。方法参数包括 readerID、bookID 和 borrowTime
    @RequestMapping("/admin/AddBorrow")
    @ResponseBody
    public String addBorrow(String readerID, String bookID, String borrowID,String borrowTime) {
        int state = 0;
        String msg = "馆内暂时无货,请等待。";
        //判断借出数是否小于书本总数
        if (bookService.check(bookID) == 1) {
            state = borrowServiceImpl.check(readerID);
            Reader reader = readerServiceImpl.findReader(readerID);
            if (reader != null) {
                if (state == 1) {
                    if ("0".equals(reader.getBstate())) {
                        state = borrowServiceImpl.addBorrow(readerID, bookID,borrowID,borrowTime);
                        msg = "借阅成功！";
                    }
                    else{
                        state=0;
                        msg = "已毕业！";
                    }
                } else {
                    msg = "达到最大借书数量！请尽快归还！";
                }
            } else {
                state = 0;
                msg = "查无此用户！";
            }
        }
        //System.out.println("ReaderController -> registerReader(49): " + msg);
        return "{\"state\":" + state + ",\"msg\":\"" + msg + "\"}";
    }
    @RequestMapping("/admin/DeleteBorrow")
    public String deleteBorrow(String borrowID) {
        //Borrow borrow = new Borrow(readerID, bookID, borrowTime, new Date());
        int raw = borrowServiceImpl.deleteBorrow(borrowID);
        //System.out.println("BookController -> deleteBook(49): " + raw);
        return "redirect:/admin/";
    }
    @RequestMapping("/admin/UpdateBorrow")
    @ResponseBody
    public String updateBorrow(String readerID, String bookID, String borrowID,Date borrowTime) {
        Borrow borrow = new Borrow(readerID, bookID, borrowID,borrowTime);
        int state = borrowServiceImpl.updateBorrow(borrow);
        String msg = "更新失败，请重试";
        if (state == 1) {
            msg = "更新成功!";
        }
        return "{\"state\":" + state + ",\"msg\":\"" + msg + "\"}";
    }



}
