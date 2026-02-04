package fun.juhua.library_springboot.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import fun.juhua.library_springboot.dto.BookRankDTO;
import fun.juhua.library_springboot.entity.Book;
import fun.juhua.library_springboot.entity.Borrow;
import fun.juhua.library_springboot.mapper.BookMapper;
import fun.juhua.library_springboot.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;


@Service
public class BookServiceImpl implements BookService {

    @Resource
    BookMapper bookMapper;


    @Override
    public List<Book> getBookList(String bookName, String bookID) {
        List<Book> bookList = null;
        QueryWrapper<Book> wrapper = new QueryWrapper<>();
        if ((bookName == null || bookName == "") && (bookID == null || bookID == "")) {
            bookList = bookMapper.selectList(null);
        } else if ((bookID == null || bookID == "")) {
            bookList = bookMapper.selectList(wrapper.like("bookName", bookName));
        } else {
            bookList = bookMapper.selectList(wrapper.eq("bookID", bookID));
        }
        return bookList;
    }

    @Override
    public Book findById(String bookID) {
        return bookMapper.selectById(bookID);
    }

    @Override
    public int updateBook(Book book) {
        if ((book.getBookSum()+book.getBookLend())<=0) {
            return 0;
        }
        return bookMapper.updateById(book);
    }

    @Override
    public int deleteBook(String bookID) {
        return bookMapper.deleteById(bookID);
    }

    @Override
    public int addBook(Book book) {

        return bookMapper.insert(book);
    }

    @Override
    public int returnBook(String bookID) {
        Book book = findById(bookID);
        book.setBookLend(book.getBookLend()+1);
        return bookMapper.updateById(book);
    }

    @Override
    public int check(String bookID) {
        Book book = findById(bookID);
        if (book == null || (book.getBookSum()+book.getBookLend())<=0||!"正常".equals(book.getBookState())) {
            return 0;
        }
        else {
            book.setBookLend(book.getBookLend()-1);
            return bookMapper.updateById(book);
        }

    }

    @Override
    public List<BookRankDTO> getBorrowRank() {
        return bookMapper.getBookBorrowRank();
    }
}
