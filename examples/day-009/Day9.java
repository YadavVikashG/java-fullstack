public class Day9 {
    public static void main(String[] args) { // Starts the program.
        int[] scores = {72, 88, 95, 88, 61}; // Creates a fixed set of scores.
        ScoreSummary summary = analyzeScores(scores); // Runs the decomposed analyzer.

        System.out.println("Count: " + summary.count); // Prints the number of scores.
        System.out.println("Total: " + summary.total); // Prints the total.
        System.out.println("Minimum: " + summary.minimum); // Prints the smallest score.
        System.out.println("Maximum: " + summary.maximum); // Prints the largest score.
        System.out.printf("Average: %.2f%n", summary.average); // Prints the decimal average.

        int[] searchValues = {12, 7, 31, 7, 42}; // Creates values for linear search.
        System.out.println("First index of 7: " + findFirstIndex(searchValues, 7)); // Prints the first match.
        System.out.println("First index of 99: " + findFirstIndex(searchValues, 99)); // Prints the not-found result.

        try { // Demonstrates clear handling for invalid input.
            analyzeScores(new int[]{72, 101, 88}); // Contains a score outside the valid range.
        } catch (IllegalArgumentException error) { // Catches the input error.
            System.out.println("Input error: " + error.getMessage()); // Prints the error message.
        }
    } // Ends the main method.

    static ScoreSummary analyzeScores(int[] scores) { // Coordinates score validation and statistics.
        validateScores(scores); // Checks the array and every score before analysis.

        int total = calculateTotal(scores); // Calculates the total in a focused method.
        int minimum = findMinimum(scores); // Finds the minimum in a focused method.
        int maximum = findMaximum(scores); // Finds the maximum in a focused method.
        double average = (double) total / scores.length; // Calculates the average from the validated data.

        return new ScoreSummary(scores.length, total, minimum, maximum, average); // Returns the summary.
    } // Ends analyzeScores.

    static void validateScores(int[] scores) { // Validates the array and its values.
        if (scores == null || scores.length == 0) { // Checks for missing or empty input.
            throw new IllegalArgumentException("Scores must not be empty."); // Rejects unusable input.
        }

        for (int index = 0; index < scores.length; index++) { // Visits every score index.
            if (scores[index] < 0 || scores[index] > 100) { // Checks both valid-range boundaries.
                throw new IllegalArgumentException("Score at index " + index + " must be between 0 and 100."); // Reports the failing index.
            }
        }
    } // Ends validateScores.

    static int calculateTotal(int[] scores) { // Calculates the sum of the scores.
        int total = 0; // Starts the total at zero.
        for (int score : scores) { // Visits every score without using an index.
            total += score; // Adds the current score.
        }
        return total; // Returns the sum.
    } // Ends calculateTotal.

    static int findMinimum(int[] scores) { // Finds the smallest score.
        int minimum = scores[0]; // Starts with the first score.
        for (int index = 1; index < scores.length; index++) { // Visits every remaining index.
            if (scores[index] < minimum) { // Checks whether the current score is smaller.
                minimum = scores[index]; // Updates the minimum.
            }
        }
        return minimum; // Returns the smallest score.
    } // Ends findMinimum.

    static int findMaximum(int[] scores) { // Finds the largest score.
        int maximum = scores[0]; // Starts with the first score.
        for (int index = 1; index < scores.length; index++) { // Visits every remaining index.
            if (scores[index] > maximum) { // Checks whether the current score is larger.
                maximum = scores[index]; // Updates the maximum.
            }
        }
        return maximum; // Returns the largest score.
    } // Ends findMaximum.

    static int findFirstIndex(int[] values, int target) { // Finds the first matching index.
        if (values == null) { // Checks for missing input.
            throw new IllegalArgumentException("Values must not be null."); // Rejects missing input.
        }

        for (int index = 0; index < values.length; index++) { // Visits every valid index.
            if (values[index] == target) { // Checks the current value.
                return index; // Returns the first match immediately.
            }
        }

        return -1; // Uses -1 to clearly represent not found.
    } // Ends findFirstIndex.

    static final class ScoreSummary { // Groups the five score statistics.
        final int count; // Stores the number of scores.
        final int total; // Stores the sum.
        final int minimum; // Stores the smallest score.
        final int maximum; // Stores the largest score.
        final double average; // Stores the decimal average.

        ScoreSummary(int count, int total, int minimum, int maximum, double average) { // Constructs a summary.
            this.count = count; // Assigns the count.
            this.total = total; // Assigns the total.
            this.minimum = minimum; // Assigns the minimum.
            this.maximum = maximum; // Assigns the maximum.
            this.average = average; // Assigns the average.
        } // Ends the constructor.
    } // Ends ScoreSummary.
} // Ends the Day9 class.
