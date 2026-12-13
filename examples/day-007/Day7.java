public class Day7 {
    public static void main(String[] args) { // Starts the program.
        int[] scores = {88, 92, 76, 95, 84}; // Creates a fixed-size array of scores.
        ScoreSummary summary = analyzeScores(scores); // Calculates all score statistics.

        System.out.println("Count: " + summary.count); // Prints the number of scores.
        System.out.println("Total: " + summary.total); // Prints the sum of the scores.
        System.out.println("Minimum: " + summary.minimum); // Prints the smallest score.
        System.out.println("Maximum: " + summary.maximum); // Prints the largest score.
        System.out.printf("Average: %.2f%n", summary.average); // Prints the average with two decimal places.

        int[] values = {1, 2, 3, 4, 5}; // Creates an array to reverse in place.
        reverseInPlace(values); // Reverses the array using two pointers.
        System.out.print("Reversed values: "); // Prints a label before the reversed array.
        for (int index = 0; index < values.length; index++) { // Visits every array index.
            System.out.print(values[index]); // Prints the value at the current index.
            if (index < values.length - 1) { // Checks whether another value follows.
                System.out.print(", "); // Adds a comma between values.
            }
        }
        System.out.println(); // Moves to the next output line.
    } // Ends the main method.

    static ScoreSummary analyzeScores(int[] scores) { // Calculates score statistics.
        if (scores == null || scores.length == 0) { // Checks for missing or empty input.
            throw new IllegalArgumentException("Scores must not be empty."); // Rejects input with no statistics.
        }

        int total = 0; // Starts the running total at zero.
        int minimum = scores[0]; // Starts with the first score as the minimum.
        int maximum = scores[0]; // Starts with the first score as the maximum.

        for (int index = 0; index < scores.length; index++) { // Visits every valid array index.
            int score = scores[index]; // Reads the score at the current index.
            total += score; // Adds the score to the running total.
            if (score < minimum) { // Checks for a new minimum.
                minimum = score; // Updates the minimum.
            }
            if (score > maximum) { // Checks for a new maximum.
                maximum = score; // Updates the maximum.
            }
        }

        double average = (double) total / scores.length; // Converts the division to a decimal average.
        return new ScoreSummary(scores.length, total, minimum, maximum, average); // Returns all statistics.
    } // Ends analyzeScores.

    static void reverseInPlace(int[] values) { // Reverses an array with two pointers.
        int left = 0; // Starts the left pointer at the first index.
        int right = values.length - 1; // Starts the right pointer at the last index.

        while (left < right) { // Continues until the pointers meet or cross.
            int temporary = values[left]; // Saves the left value before swapping.
            values[left] = values[right]; // Moves the right value to the left index.
            values[right] = temporary; // Moves the saved left value to the right index.
            left++; // Moves the left pointer toward the center.
            right--; // Moves the right pointer toward the center.
        }
    } // Ends reverseInPlace.

    static final class ScoreSummary { // Groups the five score statistics.
        final int count; // Stores the number of scores.
        final int total; // Stores the sum of the scores.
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
} // Ends the Day7 class.
