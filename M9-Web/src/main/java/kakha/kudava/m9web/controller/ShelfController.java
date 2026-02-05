package kakha.kudava.m9web.controller;

import kakha.kudava.m9web.model.Section;
import kakha.kudava.m9web.model.Shelf;
import kakha.kudava.m9web.service.LibraryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/shelf")
public class ShelfController {
    private final LibraryService libraryService;

    public ShelfController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    public Set<Shelf> getShelves() {
        return libraryService.getAllShelves();
    }

    @GetMapping("/{shelfId}")
    public Set<Shelf> getSectionById(@PathVariable int shelfId) {
        return libraryService.getShelfById(shelfId);
    }
}
