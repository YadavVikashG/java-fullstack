public class Day12 {
    public static void main(String[] args) { // Starts the program.
        Member member = new Member("M-1042", "Alex"); // Creates a valid member.
        System.out.println(member.getDescription()); // Prints the member's current state.

        member.rename("Alex Rivera"); // Uses an intentional operation to change the name.
        System.out.println("After rename: " + member.getDescription()); // Prints the updated state.

        try { // Demonstrates that invalid construction is rejected.
            new Member("bad-id", "Alex"); // Uses an invalid member ID.
        } catch (IllegalArgumentException error) { // Catches the validation error.
            System.out.println("Invalid member: " + error.getMessage()); // Prints the clear error.
        }

        try { // Demonstrates that invalid renaming is rejected.
            member.rename("   "); // Uses a blank name.
        } catch (IllegalArgumentException error) { // Catches the validation error.
            System.out.println("Invalid rename: " + error.getMessage()); // Prints the clear error.
        }

        int[] values = {0, 3, 0, 2, 0, 5}; // Creates an array containing zeroes.
        moveZeroesToEnd(values); // Moves zeroes without changing nonzero order.
        System.out.print("Moved zeroes: "); // Prints a label.
        for (int index = 0; index < values.length; index++) { // Visits every array index.
            System.out.print(values[index]); // Prints the current value.
            if (index < values.length - 1) { // Checks whether another value follows.
                System.out.print(", "); // Adds a separator.
            }
        }
        System.out.println(); // Moves to the next output line.
    } // Ends the main method.

    static void moveZeroesToEnd(int[] values) { // Moves zeroes to the end in place.
        if (values == null) { // Checks for missing input.
            throw new IllegalArgumentException("Values must not be null."); // Rejects missing input.
        }

        int nextNonzero = 0; // Points to where the next nonzero value belongs.
        for (int index = 0; index < values.length; index++) { // Visits every array index.
            if (values[index] != 0) { // Checks whether the current value is nonzero.
                int temporary = values[nextNonzero]; // Saves the value at the destination.
                values[nextNonzero] = values[index]; // Moves the nonzero value to the destination.
                values[index] = temporary; // Restores the saved value at the current index.
                nextNonzero++; // Advances the destination pointer.
            }
        }
    } // Ends moveZeroesToEnd.

    static final class Member { // Defines a member with protected state.
        private final String memberId; // Stores the immutable validated ID.
        private String name; // Stores the mutable validated name.

        Member(String memberId, String name) { // Constructs a valid member.
            if (!isValidMemberId(memberId)) { // Checks the ID invariant.
                throw new IllegalArgumentException("Member ID must match M- followed by four digits."); // Rejects an invalid ID.
            }
            if (!isValidName(name)) { // Checks the name invariant.
                throw new IllegalArgumentException("Name must not be blank."); // Rejects an invalid name.
            }

            this.memberId = memberId; // Assigns the validated immutable ID.
            this.name = name; // Assigns the validated name.
        } // Ends the constructor.

        String getMemberId() { // Returns the immutable member ID.
            return memberId; // Returns the ID.
        } // Ends getMemberId.

        String getName() { // Returns the current name.
            return name; // Returns the name.
        } // Ends getName.

        void rename(String newName) { // Changes the name through a validated operation.
            if (!isValidName(newName)) { // Checks the new name invariant.
                throw new IllegalArgumentException("Name must not be blank."); // Rejects an invalid name.
            }
            name = newName; // Assigns the validated name.
        } // Ends rename.

        String getDescription() { // Builds a description from encapsulated state.
            return memberId + ": " + name; // Returns the ID and name.
        } // Ends getDescription.

        private static boolean isValidMemberId(String memberId) { // Checks the ID format.
            if (memberId == null || memberId.length() != 6) { // Checks null and exact length.
                return false; // Rejects missing or wrong-length IDs.
            }
            if (!memberId.startsWith("M-")) { // Checks the required prefix.
                return false; // Rejects IDs without the prefix.
            }
            for (int index = 2; index < memberId.length(); index++) { // Checks each digit position.
                if (!Character.isDigit(memberId.charAt(index))) { // Checks whether the character is a digit.
                    return false; // Rejects a non-digit character.
                }
            }
            return true; // Every required character is valid.
        } // Ends isValidMemberId.

        private static boolean isValidName(String name) { // Checks whether a name is usable.
            return name != null && !name.trim().isEmpty(); // Rejects null and blank names.
        } // Ends isValidName.
    } // Ends Member.
} // Ends the Day12 class.
