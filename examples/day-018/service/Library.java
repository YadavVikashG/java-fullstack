package day018.service; // Places the coordinating service in the service package.

import day018.domain.Book; // Imports the domain object used by the service.
import day018.repository.BookRepository; // Imports the repository abstraction.

public final class Library { // Coordinates domain objects and repository operations.
    private final BookRepository repository; // Stores the injected repository contract.

    public Library(BookRepository repository) { // Constructs a library with a repository.
        if (repository == null) { // Checks for missing input.
            throw new IllegalArgumentException("Repository must not be null."); // Rejects missing input.
        }
        this.repository = repository; // Assigns the repository dependency.
    } // Ends the constructor.

    public void addBook(Book book) { // Adds a book through the repository.
        repository.save(book); // Calls the repository contract.
    } // Ends addBook.

    public Book findBook(String isbn) { // Finds a book through the repository.
        return repository.findByIsbn(isbn); // Calls the repository contract.
    } // Ends findBook.
} // Ends Library.
