package bai07;

public class Book {
    private String ISBN;
    private String title;
    private String authorName;

    public Book() {
    }

    public Book(String ISBN, String title, String authorName) {
        this.ISBN = ISBN;
        this.title = title;
        this.authorName = authorName;
    }

    public String getISBN() {
        return ISBN;
    }

    public Book setISBN(String ISBN) {
        this.ISBN = ISBN;
        return this;
    }

    public String getTitle() {
        return title;
    }

    public Book setTitle(String title) {
        this.title = title;
        return this;
    }

    public String getAuthorName() {
        return authorName;
    }

    public Book setAuthorName(String authorName) {
        this.authorName = authorName;
        return this;
    }

    @Override
    public String toString() {
        return "Book{" +
                "ISBN='" + ISBN + '\'' +
                ", title='" + title + '\'' +
                ", authorName='" + authorName + '\'' +
                '}';
    }

    public static void main(String[] args) {
        Book book = new Book();
        //1 method return về đúng kiểu của Class đó
        //để thay vì gọi từng cái 1 là:
        //book.setISBN("1234"), book.setTitle("Title"), book.setAuthorName("Mai")
        //thì gọi luôn 1 thể như dưới
        book
                .setISBN("1234")
                .setTitle("Title")
                .setAuthorName("Mai");
    }
}
