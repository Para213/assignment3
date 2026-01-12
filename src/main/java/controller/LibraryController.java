package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.model.Book;
import org.example.patterns.facade.LibraryFacade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/library")
@RequiredArgsConstructor
public class LibraryController {

    private final LibraryFacade libraryFacade;

    // Use Facade to add book
    @PostMapping("/add")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book savedBook = libraryFacade.addBook(
                book.getTitle(),
                book.getAuthor(),
                book.getCategory(),
                book.getPrice()
        );
        return ResponseEntity.ok(savedBook);
    }

    // Use Facade + Decorator to get display string
    @GetMapping("/display/{id}")
    public ResponseEntity<String> getBookDisplay(
            @PathVariable Long id,
            @RequestParam(defaultValue = "false") boolean featured,
            @RequestParam(defaultValue = "false") boolean bestseller) {

        String display = libraryFacade.getBookDisplay(id, featured, bestseller);
        return ResponseEntity.ok(display);
    }

    // Use Facade to find by category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Book>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(libraryFacade.findByCategory(category));
    }
}