package labprogram;

class book {
    int bookId;
    String bookname;
    String author;
    double price;

    book() {
        bookId = 101;
        bookname = "unknown";
        author = "unknown";
        price = 0.0;

    }

    book(int bookId, String bookname, String author, double price) {
        this.bookId = bookId;
        this.bookname = bookname;
        this.author = author;
        this.price = price ;

    }

    book(int bookId, String bookname) {
        this.bookId = bookId;
        this.bookname = bookname;
        this.author = "not assigned";
        this.price = 0.0;


    }

    book(int bookId, String bookname, String author) {
        this.bookId = bookId;
        this.bookname = bookname;
        this.author = author;
        this.price = 0.0;
    }

    void display() {
        System.out.println("book id:" + bookId);
        System.out.println("book name:" + bookname);
        System.out.println("author :" + author);
        System.out.println("price:" + price);
        System.out.println("---------------------");
    }
}

public class bookdriver01 {
    public static void main(String[] args) {
        book b1 = new book();
        book b2 = new book(102, "java", "james", 650.50);
        book b3 = new book(103, "python programming");
        book b4 = new book(104, "effective java", "joshua");
        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }

}
