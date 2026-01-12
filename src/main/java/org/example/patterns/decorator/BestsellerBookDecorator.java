package org.example.patterns.decorator;

public class BestsellerBookDecorator extends BookDecorator {
    public BestsellerBookDecorator(BookDisplay wrappedBook) {
        super(wrappedBook);
    }

    @Override
    public String getDisplayDetails() {
        return super.getDisplayDetails() + " (Note: This is a Bestseller!)";
    }
}