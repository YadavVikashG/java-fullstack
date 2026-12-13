public class Day17 {
    public static void main(String[] args) { // Starts the program.
        Loan loan = new Loan("M-1042", "9780547928227", LoanStatus.ACTIVE); // Creates an active loan.
        System.out.println("Initial: " + loan); // Prints the initial state.

        loan = loan.transitionTo(LoanStatus.RETURNED); // Uses a valid transition.
        System.out.println("Returned: " + loan); // Prints the new loan state.

        try { // Demonstrates an invalid transition.
            loan.transitionTo(LoanStatus.ACTIVE); // Tries to reactivate a returned loan.
        } catch (IllegalStateException error) { // Catches the invalid transition.
            System.out.println("Invalid transition: " + error.getMessage()); // Prints the clear error.
        }

        SearchResult result = new SearchResult("The Hobbit", "9780547928227", 3); // Creates a search-result record.
        System.out.println("Search result: " + result); // Prints the record.

        int[] values = {2, 2, 1, 2, 3, 2, 2}; // Creates an array with a guaranteed majority.
        System.out.println("Majority element: " + findMajority(values)); // Prints the majority element.
    } // Ends the main method.

    static int findMajority(int[] values) { // Finds a guaranteed majority element.
        if (values == null || values.length == 0) { // Checks for missing or empty input.
            throw new IllegalArgumentException("Values must not be empty."); // Rejects unusable input.
        }

        int candidate = values[0]; // Starts with the first value as the candidate.
        int count = 0; // Starts the candidate count at zero.

        for (int value : values) { // Visits every value.
            if (count == 0) { // Chooses a new candidate when the count reaches zero.
                candidate = value; // Stores the current value as the candidate.
            }
            if (value == candidate) { // Checks whether the value matches the candidate.
                count++; // Increases the candidate's balance.
            } else { // Handles a value that differs from the candidate.
                count--; // Decreases the candidate's balance.
            }
        }

        int occurrences = 0; // Starts the verification count at zero.
        for (int value : values) { // Visits every value again.
            if (value == candidate) { // Checks for a matching value.
                occurrences++; // Counts the candidate.
            }
        }
        if (occurrences <= values.length / 2) { // Checks whether the candidate is truly a majority.
            throw new IllegalArgumentException("Array has no majority element."); // Rejects an invalid assumption.
        }

        return candidate; // Returns the majority element.
    } // Ends findMajority.

    enum LoanStatus { // Defines the finite set of loan states.
        ACTIVE, // The loan is currently checked out.
        OVERDUE, // The loan is past its due date.
        RETURNED // The loan has been returned.
    } // Ends LoanStatus.

    static final class Loan { // Defines a loan whose state changes through valid transitions.
        private final String memberId; // Stores the member ID.
        private final String bookIsbn; // Stores the book ISBN.
        private final LoanStatus status; // Stores the current finite state.

        Loan(String memberId, String bookIsbn, LoanStatus status) { // Constructs a valid loan.
            if (memberId == null || memberId.isBlank()) { // Checks the required member ID.
                throw new IllegalArgumentException("Member ID must not be blank."); // Rejects a blank ID.
            }
            if (bookIsbn == null || bookIsbn.isBlank()) { // Checks the required ISBN.
                throw new IllegalArgumentException("Book ISBN must not be blank."); // Rejects a blank ISBN.
            }
            if (status == null) { // Checks the required status.
                throw new IllegalArgumentException("Status must not be null."); // Rejects a missing state.
            }
            this.memberId = memberId; // Assigns the member ID.
            this.bookIsbn = bookIsbn; // Assigns the ISBN.
            this.status = status; // Assigns the initial status.
        } // Ends the constructor.

        Loan transitionTo(LoanStatus nextStatus) { // Creates a loan with a valid next state.
            if (nextStatus == null) { // Checks the requested state.
                throw new IllegalArgumentException("Next status must not be null."); // Rejects a missing state.
            }

            boolean valid = switch (status) { // Chooses valid transitions from the current state.
                case ACTIVE -> nextStatus == LoanStatus.OVERDUE || nextStatus == LoanStatus.RETURNED; // Active can become overdue or returned.
                case OVERDUE -> nextStatus == LoanStatus.RETURNED; // Overdue can only become returned.
                case RETURNED -> false; // Returned is terminal and cannot transition.
            };

            if (!valid) { // Checks whether the transition is allowed.
                throw new IllegalStateException("Cannot transition from " + status + " to " + nextStatus); // Rejects an invalid transition.
            }
            return new Loan(memberId, bookIsbn, nextStatus); // Returns a new loan with the next state.
        } // Ends transitionTo.

        @Override
        public String toString() { // Builds a readable loan description.
            return "member=" + memberId + ", isbn=" + bookIsbn + ", status=" + status; // Returns the description.
        } // Ends toString.
    } // Ends Loan.

    record SearchResult(String title, String isbn, int matchScore) { // Defines an immutable search-result data carrier.
        SearchResult { // Adds compact record validation.
            if (title == null || title.isBlank()) { // Checks the required title.
                throw new IllegalArgumentException("Title must not be blank."); // Rejects a blank title.
            }
            if (isbn == null || isbn.isBlank()) { // Checks the required ISBN.
                throw new IllegalArgumentException("ISBN must not be blank."); // Rejects a blank ISBN.
            }
            if (matchScore < 0) { // Checks the score boundary.
                throw new IllegalArgumentException("Match score must not be negative."); // Rejects a negative score.
            }
        } // Ends compact constructor.
    } // Ends SearchResult.
} // Ends the Day17 class.
