package org.example.patterns.decorator;

public class FeaturedBookDecorator extends BookDecorator {
    public FeaturedBookDecorator(BookDisplay wrappedBook) {
        super(wrappedBook);
    }

    @Override
    public String getDisplayDetails() {
        return "*** FEATURED *** " + super.getDisplayDetails();
    }
}