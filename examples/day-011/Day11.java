public class Day11 {
    public static void main(String[] args) { // Starts the program.
        Book firstBook = new Book("The Hobbit", "J. R. R. Tolkien", "9780547928227", true); // Creates one Book object.
        Book secondBook = new Book("Clean Code", "Robert C. Martin", "9780132350884", false); // Creates a distinct Book object.

        System.out.println(firstBook.getDescription()); // Prints the first object's state.
        System.out.println(secondBook.getDescription()); // Prints the second object's state.

        firstBook.borrow(); // Changes only the first object's availability.
        System.out.println("After borrowing first book: " + firstBook.getDescription()); // Shows the changed state.
        System.out.println("Second book remains: " + secondBook.getDescription()); // Shows the other object's unchanged state.

        int[] values = {7, 2, 7, 9, 7, 2}; // Creates values for occurrence counting.
        System.out.println("Occurrences of 7: " + countOccurrences(values, 7)); // Prints the target count.
        System.out.println("Occurrences of 5: " + countOccurrences(values, 5)); // Prints a zero count.
    } // Ends the main method.

    static int countOccurrences(int[] values, int target) { // Counts target occurrences by scanning.
        if (values == null) { // Checks for missing input.
            throw new IllegalArgumentException("Values must not be null."); // Rejects missing input.
        }

        int count = 0; // Starts the occurrence count at zero.
        for (int value : values) { // Visits every array value.
            if (value == target) { // Checks whether the current value matches.
                count++; // Increases the count for a match.
            }
        }
        return count; // Returns the total occurrence count.
    } // Ends countOccurrences.

    static final class Book { // Defines a blueprint for library books.
        private final String title; // Stores this object's title.
        private final String author; // Stores this object's author.
        private final String isbn; // Stores this object's ISBN.
        private boolean available; // Stores this object's availability.

        Book(String title, String author, String isbn, boolean available) { // Constructs one Book object.
            this.title = title; // Assigns the constructor argument to this object's title.
            this.author = author; // Assigns the author field.
            this.isbn = isbn; // Assigns the ISBN field.
            this.available = available; // Assigns the availability field.
        } // Ends the constructor.

        void borrow() { // Changes this object's availability.
            if (!available) { // Checks whether the book is already unavailable.
                throw new IllegalStateException("Book is already borrowed."); // Rejects a second borrow.
            }
            available = false; // Marks this specific book as borrowed.
        } // Ends borrow.

        void returnBook() { // Changes this object's availability back to true.
            available = true; // Marks this specific book as available.
        } // Ends returnBook.

        String getDescription() { // Builds a description from this object's fields.
            String availability = available ? "available" : "borrowed"; // Converts the boolean to text.
            return title + " by " + author + " (ISBN " + isbn + ", " + availability + ")"; // Returns the description.
        } // Ends getDescription.
    } // Ends Book.
} // Ends the Day11 class.
