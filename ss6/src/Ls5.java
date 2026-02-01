class Book {
    String bookId;
    String bookName;
    String bookAuthor;

    public Book(String bookId, String bookName, String bookAuthor) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
    }
    public void displayInformation() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Book Author: " + bookAuthor);
    }
}
public class Ls5 {
    public static void main(String[] args) {
        Book book1 = new Book("1", "John Doe", "John Doe");
        Book book2 = new Book("2", "John Doe", "John Doe");
        book1.displayInformation();
        book2.displayInformation();
    }
}
