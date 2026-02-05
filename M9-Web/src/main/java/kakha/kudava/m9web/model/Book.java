package kakha.kudava.m9web.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Book {

    private String isbn;
    private String name;
    private String author;
    private int year;
    private boolean state;
    @JsonIgnore
    private Shelf shelf;
    public Book(String isbn, String name, String author, int year, boolean state, Shelf shelf) {
        this.isbn = isbn;
        this.name = name;
        this.author = author;
        this.year = year;
        this.state = state;
        if (shelf != null) assignShelf(shelf);
    }
    public void assignShelf(Shelf shelf) {
        this.shelf = shelf;
        shelf.insertBook(this);
    }


    public int getShelfId() {
        return shelf.getShelfId();
    }

    public String getIsbn() { return isbn; }

    public Shelf getShelf() {
        return shelf;
    }
    public void setSn(String isbn) { this.isbn = isbn; }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public boolean isState() {
        return state;
    }
    public void setState(boolean state) {
        this.state = state;
    }
}
