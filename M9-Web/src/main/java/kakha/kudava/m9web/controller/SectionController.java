package kakha.kudava.m9web.controller;

import kakha.kudava.m9web.model.Section;
import kakha.kudava.m9web.model.Shelf;
import kakha.kudava.m9web.service.LibraryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/section")
public class SectionController {


    private final LibraryService libraryService;

    public SectionController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    public Set<Section> getSections() {
        return libraryService.getAllSections();
    }

    @GetMapping("/{sectionId}")
    public Section getSectionById(@PathVariable int sectionId) {
        return libraryService.getSectionById(sectionId);
    }

}
