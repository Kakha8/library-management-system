package kakha.kudava.m9web.model;

import java.util.HashSet;
import java.util.Set;

public class Library {

    private Set<Section> sections;
    public Library() {
        sections = new HashSet<Section>();
    }
    public void addSection(Section section) {
        sections.add(section);
    }
    public Set<Section> getSections() {
        return sections;
    }

}
