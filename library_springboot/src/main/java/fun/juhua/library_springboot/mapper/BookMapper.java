package fun.juhua.library_springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import fun.juhua.library_springboot.dto.BookRankDTO;
import fun.juhua.library_springboot.entity.Book;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookMapper extends BaseMapper<Book> {
    @Select("SELECT LEFT\n" +
            "\t( bk.bookID, 9 ) AS book_prefix,\n" +
            "\tbk.bookName,\n" +
            "\tbk.bookAuthor,\n" +
            "\tbk.bookPublisher,\n" +
            "\tCOUNT( bo.bookID ) AS borrowCount \n" +
            "FROM\n" +
            "\tbook bk\n" +
            "\tLEFT JOIN borrow bo ON  bo.bookID = bk.bookID\n" +
            "GROUP BY\n" +
            "\tbook_prefix,\n" +
            "\tbk.bookName,\n" +
            "\tbk.bookAuthor,\n" +
            "\tbk.bookPublisher \n" +
            "ORDER BY\n" +
            "\tborrowCount DESC")
    List<BookRankDTO> getBookBorrowRank();
}
