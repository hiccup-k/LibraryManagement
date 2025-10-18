import exceptions.BookAlreadyExistException;
import exceptions.NoBookFoundException;
import model.Book;
import service.LibService;

public class Main {
    public static void main(String[] args) {
        System.out.println("This is the Library Management System");

        try {
            LibService lb = new LibService();
            Book book1 = new Book("Harry Potter", "J.K. Rowling", "12345");
            Book book2 = new Book("The Hobbit", "J.R.R. Tolkien", "23456");
            Book book3 = new Book("1984", "George Orwell", "34567");
            Book book4 = new Book("Pride and Prejudice", "Jane Austen", "45678");

            lb.addBook(book1);
            lb.addBook(book2);
            lb.addBook(book3);
            lb.addBook(book4);

            lb.removeBook(book2);

            lb.addBook(book2);

            Book book = lb.searchBook("9");

            System.out.println(book.toString());

            lb.borrowBook("23456");
            lb.returnBook("23456");


        } catch (BookAlreadyExistException | NoBookFoundException e) {
             System.out.println("Error: " + e.getMessage());
        }
    }
}