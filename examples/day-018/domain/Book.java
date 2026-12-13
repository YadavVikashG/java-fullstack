package day018.domain; // Places the domain object in the domain package.

public final class Book { // Defines a domain object with focused state.
    private final String isbn; // Stores the immutable ISBN.
    private final String title; // Stores the immutable title.

    public Book(String isbn, String title) { // Constructs a valid book.
        if (isbn == null || isbn.isBlank()) { // Checks the required ISBN.
            throw new IllegalArgumentException("ISBN must not be blank."); // Rejects a blank ISBN.
        }
        if (title == null || title.isBlank()) { // Checks the required title.
            throw new IllegalArgumentException("Title must not be blank."); // Rejects a blank title.
        }
        this.isbn = isbn; // Assigns the ISBN.
        this.title = title; // Assigns the title.
    } // Ends the constructor.

    public String getIsbn() { // Returns the immutable ISBN.
        return isbn; // Returns the ISBN.
    } // Ends getIsbn.

    @Override
    public String toString() { // Builds a readable domain description.
        return title + " (" + isbn + ")"; // Returns title and ISBN.
    } // Ends toString.
} // Ends Book.
