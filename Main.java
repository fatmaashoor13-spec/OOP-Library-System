
public class Main {

    public static void main(String[] args) {

        Book book = new Book("Java", "Ahmed", 300);
        book.displayInfo();

        book.markBorrowed();

        book.displayInfo();
    }
}
