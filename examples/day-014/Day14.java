import java.time.LocalDate; // Imports an immutable date type.

public class Day14 {
    public static void main(String[] args) { // Starts the program.
        Book book = new Book("9780547928227", "The Hobbit"); // Creates a composed Book object.
        Member member = new Member("M-1042", "Alex"); // Creates a composed Member object.
        Library library = new Library(); // Creates the object that coordinates the others.

        library.addBook(book); // Adds the book to the library.
        library.addMember(member); // Adds the member to the library.

        Loan loan = library.checkout("M-1042", "9780547928227", LocalDate.of(2026, 12, 1), 14); // Requests a checkout.
        System.out.println("Checkout: " + loan); // Prints the created loan.
        System.out.println("Book available after checkout: " + book.isAvailable()); // Shows the composed book's state.

        library.returnBook("9780547928227"); // Requests a return.
        System.out.println("Book available after return: " + book.isAvailable()); // Shows the updated state.

        int[] values = {1, 1, 2, 2, 2, 3, 4, 4}; // Creates a sorted array with duplicates.
        int uniqueLength = removeDuplicates(values); // Removes duplicates in place.
        System.out.print("Unique values: "); // Prints a label.
        for (int index = 0; index < uniqueLength; index++) { // Visits only the logical unique portion.
            System.out.print(values[index]); // Prints the current unique value.
            if (index < uniqueLength - 1) { // Checks whether another unique value follows.
                System.out.print(", "); // Adds a separator.
            }
        }
        System.out.println(); // Moves to the next output line.
    } // Ends the main method.

    static int removeDuplicates(int[] values) { // Removes duplicates from a sorted array.
        if (values == null) { // Checks for missing input.
            throw new IllegalArgumentException("Values must not be null."); // Rejects missing input.
        }
        if (values.length == 0) { // Checks for an empty array.
            return 0; // An empty array has no logical values.
        }

        int uniqueLength = 1; // The first value always belongs in the unique portion.
        for (int index = 1; index < values.length; index++) { // Visits each value after the first.
            if (values[index] != values[uniqueLength - 1]) { // Checks whether the value differs from the last unique value.
                values[uniqueLength] = values[index]; // Copies the next unique value forward.
                uniqueLength++; // Extends the logical unique portion.
            }
        }
        return uniqueLength; // Returns the new logical array length.
    } // Ends removeDuplicates.

    static final class Book { // Defines a book managed by a Library.
        private final String isbn; // Stores the immutable ISBN.
        private final String title; // Stores the immutable title.
        private boolean available; // Stores the book's availability.

        Book(String isbn, String title) { // Constructs a valid book.
            if (isbn == null || isbn.isBlank()) { // Checks the required ISBN.
                throw new IllegalArgumentException("ISBN must not be blank."); // Rejects a blank ISBN.
            }
            if (title == null || title.isBlank()) { // Checks the required title.
                throw new IllegalArgumentException("Title must not be blank."); // Rejects a blank title.
            }
            this.isbn = isbn; // Assigns the ISBN.
            this.title = title; // Assigns the title.
            this.available = true; // Starts a new book as available.
        } // Ends the constructor.

        String getIsbn() { // Returns the ISBN.
            return isbn; // Returns the immutable ISBN.
        } // Ends getIsbn.

        boolean isAvailable() { // Returns the availability.
            return available; // Returns the current availability.
        } // Ends isAvailable.

        void markBorrowed() { // Changes availability for checkout.
            if (!available) { // Checks whether the book is already borrowed.
                throw new IllegalStateException("Book is already borrowed."); // Rejects an invalid checkout.
            }
            available = false; // Marks the book as borrowed.
        } // Ends markBorrowed.

        void markReturned() { // Changes availability for return.
            available = true; // Marks the book as available.
        } // Ends markReturned.

        @Override
        public String toString() { // Builds a readable book description.
            return title + " (" + isbn + ")"; // Returns title and ISBN.
        } // Ends toString.
    } // Ends Book.

    static final class Member { // Defines a member managed by a Library.
        private final String memberId; // Stores the immutable member ID.
        private final String name; // Stores the immutable name.

        Member(String memberId, String name) { // Constructs a valid member.
            if (memberId == null || memberId.isBlank()) { // Checks the required member ID.
                throw new IllegalArgumentException("Member ID must not be blank."); // Rejects a blank ID.
            }
            if (name == null || name.isBlank()) { // Checks the required name.
                throw new IllegalArgumentException("Name must not be blank."); // Rejects a blank name.
            }
            this.memberId = memberId; // Assigns the member ID.
            this.name = name; // Assigns the name.
        } // Ends the constructor.

        String getMemberId() { // Returns the member ID.
            return memberId; // Returns the immutable ID.
        } // Ends getMemberId.
    } // Ends Member.

    static final class Library { // Coordinates composed Book and Member objects.
        private final Book[] books = new Book[10]; // Stores a fixed-size collection of books.
        private final Member[] members = new Member[10]; // Stores a fixed-size collection of members.
        private int bookCount = 0; // Tracks the next book position.
        private int memberCount = 0; // Tracks the next member position.

        void addBook(Book book) { // Adds a book to the library.
            if (book == null) { // Checks for missing input.
                throw new IllegalArgumentException("Book must not be null."); // Rejects a missing book.
            }
            if (bookCount == books.length) { // Checks whether the fixed collection is full.
                throw new IllegalStateException("Library cannot store another book."); // Rejects overflow.
            }
            books[bookCount] = book; // Stores the book at the next position.
            bookCount++; // Advances the book count.
        } // Ends addBook.

        void addMember(Member member) { // Adds a member to the library.
            if (member == null) { // Checks for missing input.
                throw new IllegalArgumentException("Member must not be null."); // Rejects a missing member.
            }
            if (memberCount == members.length) { // Checks whether the fixed collection is full.
                throw new IllegalStateException("Library cannot store another member."); // Rejects overflow.
            }
            members[memberCount] = member; // Stores the member at the next position.
            memberCount++; // Advances the member count.
        } // Ends addMember.

        Loan checkout(String memberId, String isbn, LocalDate checkoutDate, int loanDays) { // Coordinates a checkout request.
            Member member = findMember(memberId); // Finds the requested member.
            Book book = findBook(isbn); // Finds the requested book.
            if (member == null) { // Checks whether the member exists.
                throw new IllegalArgumentException("Unknown member ID: " + memberId); // Rejects an unknown member.
            }
            if (book == null) { // Checks whether the book exists.
                throw new IllegalArgumentException("Unknown ISBN: " + isbn); // Rejects an unknown book.
            }
            book.markBorrowed(); // Asks the Book object to change its own availability.
            return new Loan(member.getMemberId(), book.getIsbn(), checkoutDate, loanDays); // Creates the loan.
        } // Ends checkout.

        void returnBook(String isbn) { // Coordinates a return request.
            Book book = findBook(isbn); // Finds the requested book.
            if (book == null) { // Checks whether the book exists.
                throw new IllegalArgumentException("Unknown ISBN: " + isbn); // Rejects an unknown book.
            }
            book.markReturned(); // Asks the Book object to change its own availability.
        } // Ends returnBook.

        private Member findMember(String memberId) { // Finds a member by ID.
            for (int index = 0; index < memberCount; index++) { // Visits stored members.
                if (members[index].getMemberId().equals(memberId)) { // Compares the requested ID.
                    return members[index]; // Returns the matching member.
                }
            }
            return null; // Reports that no member matched.
        } // Ends findMember.

        private Book findBook(String isbn) { // Finds a book by ISBN.
            for (int index = 0; index < bookCount; index++) { // Visits stored books.
                if (books[index].getIsbn().equals(isbn)) { // Compares the requested ISBN.
                    return books[index]; // Returns the matching book.
                }
            }
            return null; // Reports that no book matched.
        } // Ends findBook.
    } // Ends Library.

    static final class Loan { // Defines a validated immutable loan.
        private final String memberId; // Stores the member ID.
        private final String bookIsbn; // Stores the book ISBN.
        private final LocalDate checkoutDate; // Stores the checkout date.
        private final LocalDate dueDate; // Stores the due date.

        Loan(String memberId, String bookIsbn, LocalDate checkoutDate, int loanDays) { // Constructs a valid loan.
            if (memberId == null || memberId.isBlank()) { // Checks the required member ID.
                throw new IllegalArgumentException("Member ID must not be blank."); // Rejects a blank ID.
            }
            if (bookIsbn == null || bookIsbn.isBlank()) { // Checks the required ISBN.
                throw new IllegalArgumentException("Book ISBN must not be blank."); // Rejects a blank ISBN.
            }
            if (checkoutDate == null) { // Checks the required date.
                throw new IllegalArgumentException("Checkout date must not be null."); // Rejects a missing date.
            }
            if (loanDays < 1) { // Checks the minimum loan length.
                throw new IllegalArgumentException("Loan days must be at least one."); // Rejects an impossible length.
            }
            this.memberId = memberId; // Assigns the member ID.
            this.bookIsbn = bookIsbn; // Assigns the ISBN.
            this.checkoutDate = checkoutDate; // Assigns the checkout date.
            this.dueDate = checkoutDate.plusDays(loanDays); // Calculates the due date.
        } // Ends the constructor.

        @Override
        public String toString() { // Builds a readable loan description.
            return "member=" + memberId + ", isbn=" + bookIsbn + ", checkout=" + checkoutDate
                    + ", due=" + dueDate; // Returns the loan description.
        } // Ends toString.
    } // Ends Loan.
} // Ends the Day14 class.
