public class Day4 {
    public static void main(String[] args) { // Starts the program.
        int score = 92; // Stores a sample score to classify.
        System.out.println("Score " + score + " receives grade " + gradeForScore(score)); // Prints the grade.

        int[] values = {7, 4, 9, 9, 2, 7}; // Stores values with repeated numbers.
        System.out.println("Second-largest distinct value: " + secondLargestDistinct(values)); // Prints the result.
    } // Ends the main method.

    static char gradeForScore(int score) { // Converts a validated score to a letter grade.
        if (score < 0 || score > 100) { // Checks both ends of the valid range.
            throw new IllegalArgumentException("Score must be between 0 and 100."); // Rejects invalid scores.
        }

        if (score >= 90) { // Checks the highest grade boundary first.
            return 'A'; // Returns A for scores from 90 through 100.
        } else if (score >= 80) { // Checks the next boundary only when the first check fails.
            return 'B'; // Returns B for scores from 80 through 89.
        } else if (score >= 70) { // Checks the C boundary.
            return 'C'; // Returns C for scores from 70 through 79.
        } else if (score >= 60) { // Checks the D boundary.
            return 'D'; // Returns D for scores from 60 through 69.
        } else { // Handles every remaining valid score.
            return 'F'; // Returns F for scores from 0 through 59.
        }
    } // Ends gradeForScore.

    static int secondLargestDistinct(int[] values) { // Finds the second-largest distinct value.
        if (values == null || values.length == 0) { // Checks for missing or empty input.
            throw new IllegalArgumentException("Array must contain at least two distinct values."); // Rejects unusable input.
        }

        int largest = values[0]; // Starts with the first value as the largest.
        int secondLargest = Integer.MIN_VALUE; // Uses a sentinel that is lower than every possible int.
        boolean hasSecondLargest = false; // Tracks whether a second distinct value has been found.

        for (int value : values) { // Visits every value in the array.
            if (value > largest) { // Checks whether the current value is a new largest.
                secondLargest = largest; // Moves the old largest into the second-largest position.
                largest = value; // Updates the largest value.
                hasSecondLargest = true; // A former largest value is now a valid second-largest value.
            } else if (value < largest && (!hasSecondLargest || value > secondLargest)) { // Checks for a distinct value between the largest and current second largest.
                secondLargest = value; // Updates the second-largest distinct value.
                hasSecondLargest = true; // Records that a second distinct value now exists.
            }
        }

        if (!hasSecondLargest) { // Checks whether fewer than two distinct values exist.
            throw new IllegalArgumentException("Array must contain at least two distinct values."); // Rejects that input.
        }

        return secondLargest; // Returns the second-largest distinct value.
    } // Ends secondLargestDistinct.
} // Ends the Day4 class.
