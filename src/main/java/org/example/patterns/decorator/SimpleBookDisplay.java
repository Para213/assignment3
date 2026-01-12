package org.example.patterns.decorator;

import lombok.AllArgsConstructor;
import org.example.model.Book;

@AllArgsConstructor
public class SimpleBookDisplay implements BookDisplay {
    private Book book;

    @Override
    public String getDisplayDetails() {
        return book.getTitle() + " by " + book.getAuthor();
    }
}