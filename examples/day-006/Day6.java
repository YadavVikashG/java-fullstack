import java.util.Scanner; // Imports Scanner so the calculator can read console input.

public class Day6 {
    public static void main(String[] args) { // Starts the program.
        Scanner scanner = new Scanner(System.in); // Creates a Scanner connected to console input.
        CalculationInput input = readCalculation(scanner); // Reads all calculator input into one object.

        try { // Handles calculation errors without crashing the program.
            double result = calculate(input.firstNumber, input.secondNumber, input.operator); // Calculates the answer.
            printResult(input, result); // Prints the calculation and answer.
        } catch (IllegalArgumentException error) { // Handles invalid operators and division by zero.
            System.out.println("Error: " + error.getMessage()); // Prints the specific error message.
        }

        scanner.close(); // Closes the Scanner after input is complete.

        int[] values = {0, 1, 2, 17, 18, 29}; // Creates boundary and typical values for prime checks.
        for (int value : values) { // Visits each value with an enhanced for loop.
            System.out.println(value + " is prime: " + isPrime(value)); // Prints the prime result.
        }
    } // Ends the main method.

    static CalculationInput readCalculation(Scanner scanner) { // Reads calculator input and returns it as one object.
        System.out.print("Enter the first number: "); // Prompts for the first number.
        double firstNumber = scanner.nextDouble(); // Reads the first number.
        System.out.print("Enter an operator (+, -, *, /): "); // Prompts for the operator.
        String operator = scanner.next(); // Reads the operator.
        System.out.print("Enter the second number: "); // Prompts for the second number.
        double secondNumber = scanner.nextDouble(); // Reads the second number.
        return new CalculationInput(firstNumber, operator, secondNumber); // Returns the grouped input.
    } // Ends readCalculation.

    static double calculate(double firstNumber, double secondNumber, String operator) { // Calculates from arguments.
        switch (operator) { // Chooses the operation from the operator argument.
            case "+": // Handles addition.
                return firstNumber + secondNumber; // Returns the sum.
            case "-": // Handles subtraction.
                return firstNumber - secondNumber; // Returns the difference.
            case "*": // Handles multiplication.
                return firstNumber * secondNumber; // Returns the product.
            case "/": // Handles division.
                if (secondNumber == 0) { // Checks for division by zero.
                    throw new IllegalArgumentException("division by zero is not allowed"); // Rejects the invalid operation.
                }
                return firstNumber / secondNumber; // Returns the quotient.
            default: // Handles an unsupported operator.
                throw new IllegalArgumentException("unsupported operator: " + operator); // Rejects the operator.
        }
    } // Ends calculate.

    static void printResult(CalculationInput input, double result) { // Prints one calculation result.
        System.out.printf("%.2f %s %.2f = %.2f%n", input.firstNumber, input.operator, input.secondNumber, result); // Formats the output.
    } // Ends printResult.

    static boolean isPrime(int number) { // Checks whether an integer is prime.
        if (number < 2) { // Rejects zero, one, and negative integers.
            return false; // Numbers below two cannot be prime.
        }

        for (int divisor = 2; divisor <= number / divisor; divisor++) { // Checks possible divisors without overflow.
            if (number % divisor == 0) { // Checks whether the divisor divides number evenly.
                return false; // A divisor proves that number is composite.
            }
        }

        return true; // No divisor was found, so number is prime.
    } // Ends isPrime.

    static final class CalculationInput { // Groups the three calculator input values.
        final double firstNumber; // Stores the first number.
        final String operator; // Stores the operator.
        final double secondNumber; // Stores the second number.

        CalculationInput(double firstNumber, String operator, double secondNumber) { // Constructs grouped input.
            this.firstNumber = firstNumber; // Assigns the first number.
            this.operator = operator; // Assigns the operator.
            this.secondNumber = secondNumber; // Assigns the second number.
        } // Ends the constructor.
    } // Ends CalculationInput.
} // Ends the Day6 class.
