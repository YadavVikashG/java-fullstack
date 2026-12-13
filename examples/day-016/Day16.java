public class Day16 {
    public static void main(String[] args) { // Starts the program.
        BookRepository repository = new InMemoryBookRepository(); // Creates one repository implementation.
        Library library = new Library(repository); // Injects the abstraction into the library.

        library.addBook(new Book("9780547928227", "The Hobbit")); // Adds a book through the library.
        library.addBook(new Book("9780132350884", "Clean Code")); // Adds another book.

        System.out.println("Found: " + library.findBook("9780547928227")); // Uses the repository through the library.
        System.out.println("Missing: " + library.findBook("missing")); // Reports a missing ISBN.

        library.removeBook("9780132350884"); // Removes a book through the library.
        System.out.println("After removal: " + library.findBook("9780132350884")); // Shows the removed book.

        String[] first = {"listen", "silent"}; // Creates an anagram pair.
        String[] second = {"hello", "world"}; // Creates a non-anagram pair.
        System.out.println("listen/silent: " + areAnagrams(first[0], first[1])); // Checks the pair.
        System.out.println("hello/world: " + areAnagrams(second[0], second[1])); // Checks the pair.
    } // Ends the main method.

    interface BookRepository { // Defines the repository contract.
        void save(Book book); // Adds or replaces a book.
        Book findByIsbn(String isbn); // Finds a book by ISBN.
        boolean removeByIsbn(String isbn); // Removes a book and reports whether it existed.
        default boolean contains(String isbn) { // Provides a default contract helper.
            return findByIsbn(isbn) != null; // Uses the required find operation.
        } // Ends contains.
    } // Ends BookRepository.

    static final class InMemoryBookRepository implements BookRepository { // Implements the repository in memory.
        private final Book[] books = new Book[10]; // Stores a fixed-size array of books.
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
            if (count == books.length) { // Checks whether the fixed array is full.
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

        @Override
        public boolean removeByIsbn(String isbn) { // Removes a book by ISBN.
            for (int index = 0; index < count; index++) { // Searches stored books.
                if (books[index].getIsbn().equals(isbn)) { // Compares ISBN values.
                    for (int shiftIndex = index; shiftIndex < count - 1; shiftIndex++) { // Shifts later books left.
                        books[shiftIndex] = books[shiftIndex + 1]; // Moves the next book into the current position.
                    }
                    count--; // Reduces the logical size.
                    books[count] = null; // Clears the old final position.
                    return true; // Reports successful removal.
                }
            }
            return false; // Reports that no book matched.
        } // Ends removeByIsbn.
    } // Ends InMemoryBookRepository.

    static final class Library { // Uses only the repository abstraction.
        private final BookRepository repository; // Stores the injected contract.

        Library(BookRepository repository) { // Constructs a library with a repository.
            if (repository == null) { // Checks for missing input.
                throw new IllegalArgumentException("Repository must not be null."); // Rejects missing input.
            }
            this.repository = repository; // Assigns the repository dependency.
        } // Ends the constructor.

        void addBook(Book book) { // Adds a book through the repository.
            repository.save(book); // Calls the interface operation.
        } // Ends addBook.

        Book findBook(String isbn) { // Finds a book through the repository.
            return repository.findByIsbn(isbn); // Calls the interface operation.
        } // Ends findBook.

        boolean removeBook(String isbn) { // Removes a book through the repository.
            return repository.removeByIsbn(isbn); // Calls the interface operation.
        } // Ends removeBook.
    } // Ends Library.

    static final class Book { // Defines a simple repository value.
        private final String isbn; // Stores the immutable ISBN.
        private final String title; // Stores the immutable title.

        Book(String isbn, String title) { // Constructs a valid book.
            if (isbn == null || isbn.isBlank()) { // Checks the required ISBN.
                throw new IllegalArgumentException("ISBN must not be blank."); // Rejects a blank ISBN.
            }
            if (title == null || title.isBlank()) { // Checks the required title.
                throw new IllegalArgumentException("Title must not be blank."); // Rejects a blank title.
            }
            this.isbn = isbn; // Assigns the ISBN.
            this.title = title; // Assigns the title.
        } // Ends the constructor.

        String getIsbn() { // Returns the ISBN.
            return isbn; // Returns the immutable ISBN.
        } // Ends getIsbn.

        @Override
        public String toString() { // Builds a readable description.
            return title + " (" + isbn + ")"; // Returns title and ISBN.
        } // Ends toString.
    } // Ends Book.

    static boolean areAnagrams(String first, String second) { // Checks whether two strings are anagrams.
        if (first == null || second == null) { // Checks for missing input.
            throw new IllegalArgumentException("Strings must not be null."); // Rejects missing input.
        }
        if (first.length() != second.length()) { // Checks the required equal length.
            return false; // Different lengths cannot be anagrams.
        }

        int[] frequencies = new int[26]; // Stores letter counts for lowercase English letters.
        for (int index = 0; index < first.length(); index++) { // Visits both strings at each index.
            char firstCharacter = Character.toLowerCase(first.charAt(index)); // Normalizes the first character.
            char secondCharacter = Character.toLowerCase(second.charAt(index)); // Normalizes the second character.
            if (firstCharacter < 'a' || firstCharacter > 'z'
                    || secondCharacter < 'a' || secondCharacter > 'z') { // Checks supported characters.
                throw new IllegalArgumentException("Only English letters are supported."); // Rejects unsupported input.
            }
            frequencies[firstCharacter - 'a']++; // Adds one to the first string's frequency.
            frequencies[secondCharacter - 'a']--; // Subtracts one for the second string.
        }

        for (int frequency : frequencies) { // Visits every character frequency.
            if (frequency != 0) { // Checks whether counts differ.
                return false; // A nonzero frequency proves the strings are not anagrams.
            }
        }
        return true; // Every character frequency balanced to zero.
    } // Ends areAnagrams.
} // Ends the Day16 class.
