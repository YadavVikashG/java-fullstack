import java.util.Scanner; // Imports Scanner so the menu can read console input.

public class Day5 {
    public static void main(String[] args) { // Starts the program.
        Scanner scanner = new Scanner(System.in); // Creates a Scanner connected to console input.
        boolean running = true; // Controls whether the menu loop keeps running.

        int[] values = {3, 5, 8}; // Creates values for the enhanced-for example.
        System.out.println("Enhanced-for array sum: " + sumArray(values)); // Prints the sum from an enhanced for loop.

        while (running) { // Repeats the menu until the user chooses to exit.
            System.out.println(); // Adds a blank line before the menu.
            System.out.println("1. Calculate"); // Shows the calculator option.
            System.out.println("2. Sum from 1 through n"); // Shows the iterative sum option.
            System.out.println("3. Print a multiplication table"); // Shows the nested-loop option.
            System.out.println("0. Exit"); // Shows the exit option.
            System.out.print("Choose an option: "); // Prompts for a menu choice.

            if (!scanner.hasNextInt()) { // Checks whether the user entered an integer.
                System.out.println("Please enter a whole-number option."); // Explains the invalid input.
                scanner.next(); // Discards the invalid token so the loop can continue.
                continue; // Skips the rest of this iteration and shows the menu again.
            }

            int choice = scanner.nextInt(); // Reads the menu choice.

            switch (choice) { // Routes the choice to the matching action.
                case 1: // Runs the calculator branch.
                    calculate(scanner); // Reads two numbers and an operator.
                    break; // Exits the switch, then the loop repeats.
                case 2: // Runs the sum branch.
                    printIterativeSum(scanner); // Reads n and prints the iterative result.
                    break; // Exits the switch.
                case 3: // Runs the table branch.
                    printMultiplicationTable(scanner); // Reads a table size and prints nested rows.
                    break; // Exits the switch.
                case 0: // Runs the exit branch.
                    running = false; // Changes the loop condition so the menu stops.
                    break; // Exits the switch.
                default: // Handles choices that are not in the menu.
                    System.out.println("Unknown option."); // Reports an invalid menu choice.
                    continue; // Skips to the next menu iteration.
            }
        }

        System.out.println("Goodbye."); // Prints a final message after the loop ends.
        scanner.close(); // Closes the Scanner to free its resources.
    } // Ends the main method.

    static void calculate(Scanner scanner) { // Runs one calculator operation.
        System.out.print("Enter the first number: "); // Prompts for the first number.
        double firstNumber = scanner.nextDouble(); // Reads the first number.
        System.out.print("Enter an operator (+, -, *, /): "); // Prompts for the operator.
        String operator = scanner.next(); // Reads the operator.
        System.out.print("Enter the second number: "); // Prompts for the second number.
        double secondNumber = scanner.nextDouble(); // Reads the second number.

        double result; // Declares the result before the switch.
        switch (operator) { // Chooses the operation from the operator.
            case "+": // Handles addition.
                result = firstNumber + secondNumber; // Adds the numbers.
                break; // Exits the operation switch.
            case "-": // Handles subtraction.
                result = firstNumber - secondNumber; // Subtracts the second number.
                break; // Exits the operation switch.
            case "*": // Handles multiplication.
                result = firstNumber * secondNumber; // Multiplies the numbers.
                break; // Exits the operation switch.
            case "/": // Handles division.
                if (secondNumber == 0) { // Checks for division by zero.
                    System.out.println("Error: division by zero is not allowed."); // Reports the error.
                    return; // Leaves this method without printing a result.
                }
                result = firstNumber / secondNumber; // Divides the first number by the second.
                break; // Exits the operation switch.
            default: // Handles an unsupported operator.
                System.out.println("Invalid operator: " + operator); // Reports the operator.
                return; // Leaves this method without printing a result.
        }

        System.out.printf("%.2f %s %.2f = %.2f%n", firstNumber, operator, secondNumber, result); // Prints the result.
    } // Ends calculate.

    static void printIterativeSum(Scanner scanner) { // Calculates 1 through n with a loop.
        System.out.print("Enter n (zero or greater): "); // Prompts for n.
        int n = scanner.nextInt(); // Reads n.

        if (n < 0) { // Checks the input boundary.
            System.out.println("n must be zero or greater."); // Reports invalid input.
            return; // Leaves the method early.
        }

        long total = 0; // Starts the running total at zero.
        for (int number = 1; number <= n; number++) { // Starts at 1 and stops after n.
            total += number; // Adds the current number to the running total.
        }

        long formula = (long) n * ((long) n + 1) / 2; // Computes the same sum with a formula.
        System.out.println("Iterative sum: " + total); // Prints the loop result.
        System.out.println("Formula sum: " + formula); // Prints the formula result.
    } // Ends printIterativeSum.

    static void printMultiplicationTable(Scanner scanner) { // Prints a table using nested loops.
        System.out.print("Enter table size (one or greater): "); // Prompts for the table size.
        int size = scanner.nextInt(); // Reads the table size.

        if (size < 1) { // Checks the input boundary.
            System.out.println("Table size must be one or greater."); // Reports invalid input.
            return; // Leaves the method early.
        }

        for (int row = 1; row <= size; row++) { // Runs once for each row.
            for (int column = 1; column <= size; column++) { // Runs once for each column in a row.
                System.out.printf("%4d", row * column); // Prints the product with spacing.
            }
            System.out.println(); // Moves to the next output row.
        }
    } // Ends printMultiplicationTable.

    static int sumArray(int[] values) { // Adds array values with an enhanced for loop.
        int total = 0; // Starts the total at zero.
        for (int value : values) { // Visits each array value without using an index.
            total += value; // Adds the current value to the total.
        }
        return total; // Returns the array sum.
    } // Ends sumArray.
} // Ends the Day5 class.
