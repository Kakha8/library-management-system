package kakha.kudava.m9web.controller;

import kakha.kudava.m9web.service.LibraryService;
import kakha.kudava.m9web.model.Book;
import kakha.kudava.m9web.model.Library;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/library")
public class LibraryController {

    private final LibraryService service;

    public LibraryController(LibraryService service) {
        this.service = service;
    }

    @GetMapping
    public Library getLibrary() {
        return service.getLibrary();
    }


}