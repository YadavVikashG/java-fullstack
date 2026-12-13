import java.time.LocalDate; // Imports an immutable date type.

public class Day13 {
    public static void main(String[] args) { // Starts the program.
        Loan loan = new Loan("M-1042", "9780547928227", LocalDate.of(2026, 12, 1), 14); // Creates a valid loan.
        System.out.println(loan); // Prints the immutable loan record.

        try { // Demonstrates impossible date validation.
            new Loan("M-1042", "9780547928227", LocalDate.of(2026, 12, 1), -1); // Uses a negative loan length.
        } catch (IllegalArgumentException error) { // Catches the validation error.
            System.out.println("Invalid loan: " + error.getMessage()); // Prints the clear error.
        }

        int[] first = {1, 3, 5, 7}; // Creates the first sorted array.
        int[] second = {2, 4, 6, 8}; // Creates the second sorted array.
        int[] merged = mergeSorted(first, second); // Merges both arrays into sorted order.

        System.out.print("Merged values: "); // Prints a label.
        for (int index = 0; index < merged.length; index++) { // Visits every merged index.
            System.out.print(merged[index]); // Prints the current value.
            if (index < merged.length - 1) { // Checks whether another value follows.
                System.out.print(", "); // Adds a separator.
            }
        }
        System.out.println(); // Moves to the next output line.
    } // Ends the main method.

    static int[] mergeSorted(int[] first, int[] second) { // Merges two sorted arrays.
        if (first == null || second == null) { // Checks for missing input.
            throw new IllegalArgumentException("Arrays must not be null."); // Rejects missing input.
        }

        int[] merged = new int[first.length + second.length]; // Creates a result with both lengths.
        int firstIndex = 0; // Points to the next value in the first array.
        int secondIndex = 0; // Points to the next value in the second array.
        int mergedIndex = 0; // Points to the next result position.

        while (firstIndex < first.length && secondIndex < second.length) { // Continues while both arrays have values.
            if (first[firstIndex] <= second[secondIndex]) { // Chooses the smaller or equal value.
                merged[mergedIndex] = first[firstIndex]; // Copies from the first array.
                firstIndex++; // Moves the first pointer forward.
            } else { // Handles a smaller value in the second array.
                merged[mergedIndex] = second[secondIndex]; // Copies from the second array.
                secondIndex++; // Moves the second pointer forward.
            }
            mergedIndex++; // Moves the result pointer forward.
        }

        while (firstIndex < first.length) { // Copies any remaining first-array values.
            merged[mergedIndex] = first[firstIndex]; // Copies the current value.
            firstIndex++; // Moves the first pointer forward.
            mergedIndex++; // Moves the result pointer forward.
        }

        while (secondIndex < second.length) { // Copies any remaining second-array values.
            merged[mergedIndex] = second[secondIndex]; // Copies the current value.
            secondIndex++; // Moves the second pointer forward.
            mergedIndex++; // Moves the result pointer forward.
        }

        return merged; // Returns the sorted merged array.
    } // Ends mergeSorted.

    static final class Loan { // Defines an immutable loan object.
        private final String memberId; // Stores the required member ID.
        private final String bookIsbn; // Stores the required book ISBN.
        private final LocalDate checkoutDate; // Stores the immutable checkout date.
        private final LocalDate dueDate; // Stores the immutable due date.

        Loan(String memberId, String bookIsbn, LocalDate checkoutDate, int loanDays) { // Constructs a validated loan.
            if (memberId == null || memberId.isBlank()) { // Checks the required member ID.
                throw new IllegalArgumentException("Member ID must not be blank."); // Rejects a missing member ID.
            }
            if (bookIsbn == null || bookIsbn.isBlank()) { // Checks the required book ISBN.
                throw new IllegalArgumentException("Book ISBN must not be blank."); // Rejects a missing ISBN.
            }
            if (checkoutDate == null) { // Checks the required checkout date.
                throw new IllegalArgumentException("Checkout date must not be null."); // Rejects a missing date.
            }
            if (loanDays < 1) { // Checks the minimum loan length.
                throw new IllegalArgumentException("Loan days must be at least one."); // Rejects an impossible length.
            }

            this.memberId = memberId; // Assigns the validated member ID.
            this.bookIsbn = bookIsbn; // Assigns the validated ISBN.
            this.checkoutDate = checkoutDate; // Assigns the immutable checkout date.
            this.dueDate = checkoutDate.plusDays(loanDays); // Calculates the due date once.
        } // Ends the constructor.

        String getMemberId() { // Returns the member ID.
            return memberId; // Returns the immutable value.
        } // Ends getMemberId.

        String getBookIsbn() { // Returns the book ISBN.
            return bookIsbn; // Returns the immutable value.
        } // Ends getBookIsbn.

        LocalDate getCheckoutDate() { // Returns the checkout date.
            return checkoutDate; // Returns the immutable date.
        } // Ends getCheckoutDate.

        LocalDate getDueDate() { // Returns the due date.
            return dueDate; // Returns the immutable date.
        } // Ends getDueDate.

        @Override
        public String toString() { // Builds a readable immutable description.
            return "Loan{memberId=" + memberId + ", bookIsbn=" + bookIsbn
                    + ", checkoutDate=" + checkoutDate + ", dueDate=" + dueDate + "}"; // Returns the description.
        } // Ends toString.
    } // Ends Loan.
} // Ends the Day13 class.
