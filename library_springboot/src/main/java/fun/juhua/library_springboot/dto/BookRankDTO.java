package fun.juhua.library_springboot.dto;

// BookRankDTO.java
public class BookRankDTO {
    private String bookPrefix;
    private String bookName;
    private String bookAuthor;
    private String bookPublisher;
    private Integer borrowCount;

    public String getBookPrefix() {
        return bookPrefix;
    }

    public void setBookPrefix(String bookPrefix) {
        this.bookPrefix = bookPrefix;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getBookAuthor() {
        return bookAuthor;
    }

    public void setBookAuthor(String bookAuthor) {
        this.bookAuthor = bookAuthor;
    }

    public String getBookPublisher() {
        return bookPublisher;
    }

    public void setBookPublisher(String bookPublisher) {
        this.bookPublisher = bookPublisher;
    }

    public Integer getBorrowCount() {
        return borrowCount;
    }

    public void setBorrowCount(Integer borrowCount) {
        this.borrowCount = borrowCount;
    }
}
