package kakha.kudava.m9web.model;

import java.util.ArrayList;
import java.util.List;

public class Shelf {

    private int shelfId;
    private int spots;
    private List<Book> shelfBooks;
    public Shelf(int shelfId) {
        this.shelfId = shelfId;
        spots = 10;
        shelfBooks = new ArrayList<Book>();
    }

    public int getShelfId() {
        return shelfId;
    }
    public void insertBook(Book book) {
        if (shelfBooks.contains(book)) return;
        if (shelfBooks.size() < spots)
            shelfBooks.add(book);
        else
            System.out.println("Shelf is full!");
    }

    public List<Book> getShelfBooks() {
        return shelfBooks;
    }

/*    public Map<Integer, Book> getBook(Book book) {
        Map<Integer, Book> bookMap = new HashMap<Integer, Book>();
        Integer index = shelfBooks.indexOf(book.getName());
        bookMap.put(index, book);
        return bookMap;
    }*/

    public boolean removeBook(Book book) {
        return shelfBooks.remove(book);
    }
    public int getBookSpot(Book book) {
        return shelfBooks.indexOf(book);
    }




}
