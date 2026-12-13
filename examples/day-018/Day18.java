package day018; // Places the demo in its own package.

import day018.domain.Book; // Imports the domain object.
import day018.repository.BookRepository; // Imports the repository contract.
import day018.repository.InMemoryBookRepository; // Imports the in-memory implementation.
import day018.service.Library; // Imports the service that coordinates the domain and repository.

public class Day18 {
    public static void main(String[] args) { // Starts the package-structure example.
        BookRepository repository = new InMemoryBookRepository(); // Creates a repository through its interface.
        Library library = new Library(repository); // Injects the repository into the service.

        library.addBook(new Book("9780547928227", "The Hobbit")); // Adds a domain object.
        library.addBook(new Book("9780132350884", "Clean Code")); // Adds another domain object.

        System.out.println("Found: " + library.findBook("9780547928227")); // Uses the public service API.
        System.out.println("Missing: " + library.findBook("missing")); // Shows a missing lookup.

        int[] values = {1, 2, 3, 4, 5}; // Creates an array to rotate.
        rotateRight(values, 2); // Rotates the array right by two positions.
        System.out.print("Rotated values: "); // Prints a label.
        for (int index = 0; index < values.length; index++) { // Visits every array index.
            System.out.print(values[index]); // Prints the current value.
            if (index < values.length - 1) { // Checks whether another value follows.
                System.out.print(", "); // Adds a separator.
            }
        }
        System.out.println(); // Moves to the next output line.
    } // Ends the main method.

    static void rotateRight(int[] values, int rotations) { // Rotates an array right in place.
        if (values == null) { // Checks for missing input.
            throw new IllegalArgumentException("Values must not be null."); // Rejects missing input.
        }
        if (values.length < 2) { // Handles arrays that cannot change.
            return; // A zero- or one-element array is already rotated.
        }

        int normalized = rotations % values.length; // Normalizes the rotation to one array length.
        if (normalized < 0) { // Converts a negative remainder to a positive equivalent.
            normalized += values.length; // Adds the length to obtain a nonnegative rotation.
        }
        if (normalized == 0) { // Checks whether no movement is needed.
            return; // Leaves the array unchanged.
        }

        reverse(values, 0, values.length - 1); // Reverses the entire array.
        reverse(values, 0, normalized - 1); // Reverses the first rotation-sized section.
        reverse(values, normalized, values.length - 1); // Reverses the remaining section.
    } // Ends rotateRight.

    private static void reverse(int[] values, int left, int right) { // Reverses one array section.
        while (left < right) { // Continues until the pointers meet or cross.
            int temporary = values[left]; // Saves the left value.
            values[left] = values[right]; // Moves the right value left.
            values[right] = temporary; // Moves the saved value right.
            left++; // Moves the left pointer right.
            right--; // Moves the right pointer left.
        }
    } // Ends reverse.
} // Ends the Day18 class.
