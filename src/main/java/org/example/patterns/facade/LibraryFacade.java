package org.example.patterns.facade;

import lombok.RequiredArgsConstructor;
import org.example.model.Book;
import org.example.patterns.decorator.*;
import org.example.service.BookService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class LibraryFacade {

    private final BookService bookService;

    // Simplified interface to add a book
    public Book addBook(String title, String author, String category, Double price) {
        Book book = new Book(null, title, author, category, price);
        return bookService.addBook(book);
    }

    // Simplified interface to get a "decorated" string representation
    public String getBookDisplay(Long id, boolean isFeatured, boolean isBestseller) {
        Book book = bookService.findById(id);

        // 1. Create basic display
        BookDisplay display = new SimpleBookDisplay(book);

        // 2. Apply decorators dynamically based on flags
        if (isFeatured) {
            display = new FeaturedBookDecorator(display);
        }
        if (isBestseller) {
            display = new BestsellerBookDecorator(display);
        }

        return display.getDisplayDetails();
    }

    public List<Book> findByCategory(String category) {
        return bookService.findByCategory(category);
    }
}