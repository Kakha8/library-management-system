package kakha.kudava.m9web.model;

import java.util.HashSet;
import java.util.Set;


public class Section {

    private int sectionId;
    private Shelf shelf;
    Set<Shelf> shelfs = new HashSet<>();
    public Section(int sectionId) {
        this.sectionId = sectionId;
        shelfs = new HashSet<>();
    }

    public int getSectionId() {
        return sectionId;
    }
    public void setSectionId(int sectionId) {
        this.sectionId = sectionId;
    }
    public Set<Shelf> insertShelf(Shelf shelf) {
        shelfs.add(shelf);
        return shelfs;
    }
    public Set<Shelf> getShelves() {
        return shelfs;
    }

}
