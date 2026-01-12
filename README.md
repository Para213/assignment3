# Structural Design Patterns - Library Management System

This project demonstrates the **Facade** and **Decorator** patterns in a Spring Boot application using an H2 database.

## Patterns Implemented

1.  **Facade Pattern (`LibraryFacade`)**:
    *   Provides a simplified interface for the Controller.
    *   Hides the complexity of fetching a book entity and wrapping it in multiple decorators.
    *   Manages interaction with `BookService`.

2.  **Decorator Pattern (`BookDisplay` hierarchy)**:
    *   Dynamically adds responsibilities to the Book object for presentation purposes.
    *   `SimpleBookDisplay`: Basic "Title by Author".
    *   `FeaturedBookDecorator`: Prefixes "*** FEATURED ***".
    *   `BestsellerBookDecorator`: Suffixes "(Note: This is a Bestseller!)".

## How to Run & Test

1.  Start the application (`StructuralPatternsApplication`).
2.  The H2 Database will be available at `jdbc:h2:mem:librarydb`.

### 1. Add a Book
**POST** `http://localhost:8080/api/library/add`
```json
{
  "title": "The Great Gatsby",
  "author": "F. Scott Fitzgerald",
  "category": "Classic",
  "price": 10.99
}
