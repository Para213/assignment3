package org.example.patterns.decorator;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public abstract class BookDecorator implements BookDisplay {
    protected BookDisplay wrappedBook;

    @Override
    public String getDisplayDetails() {
        return wrappedBook.getDisplayDetails();
    }
}