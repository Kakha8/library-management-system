package kakha.kudava.m9web.service;

import kakha.kudava.m9web.model.*;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class LibraryService {
    private final Library library = new Library();
    private final BookRepository bookRepository;


    public LibraryService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
        // Seed sample data
        Section section1 = new Section(1);
        Section section2 = new Section(2);
        Shelf shelf1 = new Shelf(1);
        Shelf shelf2 = new Shelf(2);

        Book b1 = new Book("978-0451524935", "George Orwell", "1984", 1949, true, shelf1);
        Book b2 = new Book("978-0141439600", "Jane Austen", "Pride and Prejudice", 1813, true, shelf1);

        Book b3 = new Book("978-04524935", "gela", "1984", 1949, true, shelf2);
        Book b4 = new Book("978-01439600", "gela", "Pride and Prejudice", 1813, true, shelf2);

        bookRepository.insertBook(b1);
        bookRepository.insertBook(b2);
        bookRepository.insertBook(b3);
        bookRepository.insertBook(b4);


        b1.assignShelf(shelf1);
        b2.assignShelf(shelf1);
        b3.assignShelf(shelf2);
        b4.assignShelf(shelf2);


        section1.insertShelf(shelf1);
        section1.insertShelf(shelf1);

        section2.insertShelf(shelf2);

        library.addSection(section1);
        library.addSection(section2);
    }

    public Library getLibrary() {
        return library;
    }

    public Book getBookByIsbn(String isbn) {
        for (Section section : library.getSections()) {
            for (Shelf shelf : section.getShelves()) {
                for (Book book : shelf.getShelfBooks()) {
                    if (book.getIsbn().equals(isbn)) {
                        return book;
                    }
                }
            }
        }
        return null;
    }

    public Set<Shelf> getAllShelves() {
        Set<Shelf> shelves = new HashSet<Shelf>();

        for (Section section : library.getSections()) {
            shelves.addAll(section.getShelves());
        }

        return shelves;
    }

    public Section getSectionById(int id) {
        for (Section section : library.getSections()) {
            if (section.getSectionId() == id) {
                return section;
            }
        }
        return null;
    }

    public Set<Shelf> getShelfById(int sectionId) {
        for (Section s : library.getSections()) {
            if (s.getSectionId() == sectionId) {
                return s.getShelves();
            }
        }
        return Set.of();
    }

    public Set<Section> getAllSections() {
        return library.getSections();
    }

    public boolean removeBookByIsbn(String isbn) {
        Book book = bookRepository.getBook(isbn);
        if (book == null) return false;

        Shelf shelf = book.getShelf();
        if (shelf != null) {
            shelf.removeBook(book);   // remove from shelf list
        }

        bookRepository.removeByIsbn(isbn); // remove from repo map
        return true;
    }

}
