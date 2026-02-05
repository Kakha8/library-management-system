package kakha.kudava.m9web.controller;

import kakha.kudava.m9web.model.Book;
import kakha.kudava.m9web.model.BookRepository;
import kakha.kudava.m9web.service.LibraryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookController {

    BookRepository repository;
    LibraryService service;

    BookController(BookRepository repository, LibraryService service) {
        this.repository = repository;
        this.service = service;
    }

    @GetMapping
    public Map<String, Book> getBooks() {
        return repository.getBooks();
    }

    @GetMapping("/{isbn}")
    public ResponseEntity<Book> getBook(@PathVariable String isbn) {
        Book book = service.getBookByIsbn(isbn);

        if (book == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(book);
    }

    @DeleteMapping("/{isbn}")
    public ResponseEntity<Void> deleteBook(@PathVariable String isbn) {
        boolean removed = service.removeBookByIsbn(isbn);
        if (!removed) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build(); // 204
    }
}
