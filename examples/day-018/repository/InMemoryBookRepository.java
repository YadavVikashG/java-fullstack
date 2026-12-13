package day018.repository; // Places the in-memory implementation in the repository package.

import day018.domain.Book; // Imports the domain object stored by the repository.

public final class InMemoryBookRepository implements BookRepository { // Implements repository storage in memory.
    private final Book[] books = new Book[10]; // Stores a fixed-size collection.
    private int count = 0; // Tracks the number of stored books.

    @Override
    public void save(Book book) { // Adds or replaces a book.
        if (book == null) { // Checks for missing input.
            throw new IllegalArgumentException("Book must not be null."); // Rejects missing input.
        }
        for (int index = 0; index < count; index++) { // Searches existing books.
            if (books[index].getIsbn().equals(book.getIsbn())) { // Checks for the same ISBN.
                books[index] = book; // Replaces the existing book.
                return; // Stops after the replacement.
            }
        }
        if (count == books.length) { // Checks whether storage is full.
            throw new IllegalStateException("Repository is full."); // Rejects overflow.
        }
        books[count] = book; // Stores the new book.
        count++; // Advances the count.
    } // Ends save.

    @Override
    public Book findByIsbn(String isbn) { // Finds a book by ISBN.
        for (int index = 0; index < count; index++) { // Searches stored books.
            if (books[index].getIsbn().equals(isbn)) { // Compares ISBN values.
                return books[index]; // Returns the matching book.
            }
        }
        return null; // Reports that no book matched.
    } // Ends findByIsbn.
} // Ends InMemoryBookRepository.
