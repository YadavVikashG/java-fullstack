import java.util.Scanner; // Imports Scanner to read command-line input.

public class Day10 {
    public static void main(String[] args) { // Starts the gradebook program.
        Scanner scanner = new Scanner(System.in); // Creates a Scanner connected to console input.
        System.out.print("How many scores? "); // Prompts for the number of scores.

        if (!scanner.hasNextInt()) { // Checks whether the count is an integer.
            System.out.println("Error: score count must be a whole number."); // Reports invalid count input.
            scanner.close(); // Closes the Scanner before exiting.
            return; // Stops the program.
        }

        int count = scanner.nextInt(); // Reads the number of scores.
        if (count < 1) { // Checks the minimum count.
            System.out.println("Error: enter at least one score."); // Reports an invalid count.
            scanner.close(); // Closes the Scanner before exiting.
            return; // Stops the program.
        }

        int[] scores = readScores(scanner, count); // Reads and validates the requested scores.
        scanner.close(); // Closes the Scanner after all input is read.

        if (scores == null) { // Checks whether invalid score input stopped reading.
            return; // Stops without showing a summary.
        }

        GradeSummary summary = analyzeScores(scores); // Calculates all gradebook statistics.
        printSummary(summary); // Prints the average, grade, and range.
    } // Ends the main method.

    static int[] readScores(Scanner scanner, int count) { // Reads count scores from the console.
        int[] scores = new int[count]; // Creates a fixed-size array for the scores.

        for (int index = 0; index < count; index++) { // Reads one score at each index.
            System.out.print("Enter score " + (index + 1) + ": "); // Prompts with a one-based position.
            if (!scanner.hasNextInt()) { // Checks whether the next token is an integer.
                System.out.println("Error: score must be a whole number."); // Reports invalid score input.
                return null; // Signals that reading failed.
            }

            int score = scanner.nextInt(); // Reads the score.
            if (score < 0 || score > 100) { // Checks both valid-range boundaries.
                System.out.println("Error: score must be between 0 and 100."); // Reports an out-of-range score.
                return null; // Signals that reading failed.
            }

            scores[index] = score; // Stores the validated score at the current index.
        }

        return scores; // Returns the completed score array.
    } // Ends readScores.

    static GradeSummary analyzeScores(int[] scores) { // Calculates gradebook statistics.
        if (scores == null || scores.length == 0) { // Checks for missing or empty input.
            throw new IllegalArgumentException("Scores must not be empty."); // Rejects unusable input.
        }

        int total = 0; // Starts the total at zero.
        int minimum = scores[0]; // Starts with the first score as the minimum.
        int maximum = scores[0]; // Starts with the first score as the maximum.

        for (int index = 0; index < scores.length; index++) { // Visits every array index.
            int score = scores[index]; // Reads the score at the current index.
            total += score; // Adds the score to the total.
            if (score < minimum) { // Checks for a new minimum.
                minimum = score; // Updates the minimum.
            }
            if (score > maximum) { // Checks for a new maximum.
                maximum = score; // Updates the maximum.
            }
        }

        double average = (double) total / scores.length; // Calculates the decimal average.
        char grade = gradeForAverage(average); // Converts the average to a letter grade.
        return new GradeSummary(scores.length, average, grade, minimum, maximum); // Returns all results.
    } // Ends analyzeScores.

    static char gradeForAverage(double average) { // Converts an average to a letter grade.
        if (average >= 90) { // Checks the A boundary.
            return 'A'; // Returns A for averages from 90 through 100.
        } else if (average >= 80) { // Checks the B boundary.
            return 'B'; // Returns B for averages from 80 through 89.99.
        } else if (average >= 70) { // Checks the C boundary.
            return 'C'; // Returns C for averages from 70 through 79.99.
        } else if (average >= 60) { // Checks the D boundary.
            return 'D'; // Returns D for averages from 60 through 69.99.
        } else { // Handles every remaining average.
            return 'F'; // Returns F for averages below 60.
        }
    } // Ends gradeForAverage.

    static void printSummary(GradeSummary summary) { // Prints the gradebook summary.
        System.out.println(); // Adds a blank line before the summary.
        System.out.println("Score count: " + summary.count); // Prints the number of scores.
        System.out.printf("Average: %.2f%n", summary.average); // Prints the average with two decimals.
        System.out.println("Grade: " + summary.grade); // Prints the letter grade.
        System.out.println("Minimum: " + summary.minimum); // Prints the smallest score.
        System.out.println("Maximum: " + summary.maximum); // Prints the largest score.
    } // Ends printSummary.

    static final class GradeSummary { // Groups the five gradebook results.
        final int count; // Stores the number of scores.
        final double average; // Stores the decimal average.
        final char grade; // Stores the letter grade.
        final int minimum; // Stores the smallest score.
        final int maximum; // Stores the largest score.

        GradeSummary(int count, double average, char grade, int minimum, int maximum) { // Constructs a summary.
            this.count = count; // Assigns the count.
            this.average = average; // Assigns the average.
            this.grade = grade; // Assigns the grade.
            this.minimum = minimum; // Assigns the minimum.
            this.maximum = maximum; // Assigns the maximum.
        } // Ends the constructor.
    } // Ends GradeSummary.
} // Ends the Day10 class.
