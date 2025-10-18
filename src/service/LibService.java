package service;
import exceptions.BookAlreadyExistException;
import exceptions.NoBookFoundException;
import java.util.HashMap;
import java.util.Map;
import model.Book;

public class LibService {

    private Map<String , Book> booksFolder = new HashMap<>();

    public void addBook(Book book) throws BookAlreadyExistException{

        if(booksFolder.containsKey(book.getIsbn())){
            throw new BookAlreadyExistException(book.getTitle() + " is already present");
        }
            booksFolder.put(book.getIsbn(), book);
    }

    public void removeBook(Book book) throws NoBookFoundException{
       
        if(booksFolder.containsKey(book.getIsbn())){
            booksFolder.remove(book.getIsbn());
        }else{
            throw new NoBookFoundException("No book Found with name:"+ book.getTitle());
        }
    }

    public Book searchBook(String keyword){
        return booksFolder.values().stream().filter(b -> b.getTitle().toLowerCase().contains(keyword.toLowerCase()) || b.getAuthor().toLowerCase().contains(keyword.toLowerCase()))
        .findFirst()
        .orElse(null);
    }

    public void borrowBook(String isbn){

        if(booksFolder.containsKey(isbn)){
            booksFolder.get(isbn).setAvailable(false);
        }
        System.out.println("The Book is borreowed :"+  booksFolder.get(isbn).getTitle());
    }

    public void returnBook(String isbn){

        if(booksFolder.containsKey(isbn)){
            booksFolder.get(isbn).setAvailable(true);
        }
        System.out.println("The Book is return :"+  booksFolder.get(isbn).getTitle());

    }

}
