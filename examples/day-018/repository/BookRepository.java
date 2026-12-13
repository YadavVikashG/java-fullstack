package day018.repository; // Places the repository contract in the repository package.

import day018.domain.Book; // Imports the domain object used by the contract.

public interface BookRepository { // Defines the repository's public contract.
    void save(Book book); // Adds or replaces a book.
    Book findByIsbn(String isbn); // Finds a book by ISBN.
} // Ends BookRepository.
