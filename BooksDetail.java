public class BooksDetail {
    

    private String bookId;
    private String bookName;
    private String authorName;
    private String publisherName;

// Constructor
    public BooksDetail(String bookId, String bookName, String authorName, String publisherName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.publisherName = publisherName;
    }

// Getters
    public String getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getPublisherName() {
        return publisherName;
    }


    @Override
    public String toString() {
        return "ID: " + bookId +
            " | Name: " + bookName +
            " | Author: " + authorName +
            " | Publisher: " + publisherName;
    }
}

