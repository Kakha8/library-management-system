package kakha.kudava.m9web.model;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class BookRepository {
    private Map<String, Book> books;
    public BookRepository() {
        books = new HashMap<>();
    }

    public void insertBook(Book book) {
        books.put(book.getIsbn(), book);
    }

    public Map<String, Book> getBooks() {
        return books;
    }

    public Book getBook(String isbn) {
        return books.get(isbn);
    }

    public Book removeByIsbn(String isbn) {
        return books.remove(isbn);
    }

}
