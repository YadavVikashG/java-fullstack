# Java Study Notes and Daily Reminder

## Rule for every future day

For every new lesson day:

1. Read the lesson in `curriculum/days/day-XXX.md`.
2. Create or update the matching Java example in `examples/day-XXX/DayX.java`.
3. Add comments explaining each important line of code.
4. Explain the purpose of variables, operators, loops, conditions, and methods in plain English.
5. Compile and run the program to verify it works.
6. Write a brief summary in this file so it is easy to review later.
7. Keep the explanation simple enough to teach back out loud.

## Reminder for future work

Do not skip the line-by-line explanation. This helps with:

- remembering syntax
- understanding logic
- interviews and teaching
- debugging later
- learning by explaining, not just copying

## Day 3 example: line-by-line explanation

File: `examples/day-003/Day3.java`

```java
import java.util.Scanner;
```
- Brings in the `Scanner` class so the program can read user input from the keyboard.

```java
public class Day3 {
```
- Declares the Java class. The class name must match the file name.

```java
public static void main(String[] args) {
```
- The main method is where Java starts running the program.

```java
Scanner scanner = new Scanner(System.in);
```
- Creates a `Scanner` object connected to console input.

```java
System.out.print("Enter the first number: ");
```
- Prints a prompt without moving to a new line.

```java
double firstNumber = scanner.nextDouble();
```
- Reads the user's first value as a decimal number and stores it in a variable.

```java
System.out.print("Enter an operator (+, -, *, /): ");
```
- Asks the user for the operation symbol.

```java
String operator = scanner.next();
```
- Reads the operator as a String, such as `+` or `-`.

```java
double secondNumber = scanner.nextDouble();
```
- Reads the second value as a decimal number.

```java
double result;
```
- Declares a variable that will store the answer.

```java
switch (operator) {
```
- Checks the value of `operator` against several possible cases.

```java
case "+":
    result = firstNumber + secondNumber;
    break;
```
- If the operator is `+`, add the values together.

```java
case "-":
    result = firstNumber - secondNumber;
    break;
```
- If the operator is `-`, subtract the second number from the first.

```java
case "*":
    result = firstNumber * secondNumber;
    break;
```
- If the operator is `*`, multiply the values.

```java
case "/":
    if (secondNumber == 0) {
        System.out.println("Error: division by zero is not allowed.");
        scanner.close();
        return;
    }
    result = firstNumber / secondNumber;
    break;
```
- If the operator is `/`, first prevent division by zero.
- Then divide the first number by the second number.
- `return` exits the program early when the input is invalid.

```java
default:
    System.out.println("Invalid operator: " + operator);
    scanner.close();
    return;
```
- Handles any operator that is not supported.

```java
System.out.printf("%.2f %s %.2f = %.2f%n", firstNumber, operator, secondNumber, result);
```
- Prints the calculation in a clear format with two decimal places.

```java
int[] values = {7, 2, 9, 4};
```
- Creates an integer array with four values.

```java
System.out.println("Array sum: " + sumArray(values));
```
- Calls `sumArray` and prints the total.

```java
static int sumArray(int[] numbers) {
```
- Defines a helper method that accepts an integer array and returns an integer total.

```java
if (numbers.length == 0) {
    throw new IllegalArgumentException("Array must not be empty.");
}
```
- Checks for an empty array and stops with a clear error if needed.

```java
int total = 0;
```
- Starts the running total at zero.

```java
for (int value : numbers) {
    total += value;
}
```
- Loops through every element in the array and adds it to the running total.

```java
return total;
```
- Sends the final sum back to the caller.

## Day 4 example: line-by-line explanation

File: `examples/day-004/Day4.java`

```java
if (score < 0 || score > 100) {
    throw new IllegalArgumentException("Score must be between 0 and 100.");
}
```
- Uses `||` to check both invalid boundaries.
- An invalid score throws an exception instead of producing a misleading grade.

```java
if (score >= 90) {
    return 'A';
} else if (score >= 80) {
    return 'B';
} else if (score >= 70) {
    return 'C';
} else if (score >= 60) {
    return 'D';
} else {
    return 'F';
}
```
- Checks grade boundaries from highest to lowest.
- Each `else if` runs only when all earlier conditions were false.
- This creates clear, non-overlapping grade ranges.

```java
int largest = values[0];
int secondLargest = Integer.MIN_VALUE;
boolean hasSecondLargest = false;
```
- Starts by treating the first value as the largest.
- Uses a boolean to distinguish “not found yet” from a valid integer value.

```java
if (value > largest) {
    secondLargest = largest;
    largest = value;
    hasSecondLargest = true;
} else if (value < largest && (!hasSecondLargest || value > secondLargest)) {
    secondLargest = value;
    hasSecondLargest = true;
}
```
- A new largest moves the old largest into the second-largest position.
- A smaller value updates the second-largest position only when it is distinct and larger than the current second-largest value.
- `&&` short-circuits, so the second comparison is skipped when the first condition is false.

```java
if (!hasSecondLargest) {
    throw new IllegalArgumentException("Array must contain at least two distinct values.");
}
```
- Rejects arrays with fewer than two distinct values because no second-largest distinct value exists.

## Day 5 example: line-by-line explanation

File: `examples/day-005/Day5.java`

```java
while (running) {
    ...
}
```
- Repeats the menu while `running` is true.
- The loop condition is checked before every iteration, so it stops when `running` becomes false.

```java
if (!scanner.hasNextInt()) {
    System.out.println("Please enter a whole-number option.");
    scanner.next();
    continue;
}
```
- Checks input before reading it as an integer.
- `continue` skips the remaining menu work and starts the next iteration.
- Discarding the bad token prevents the same invalid input from being read forever.

```java
for (int number = 1; number <= n; number++) {
    total += number;
}
```
- Initializes `number` at 1, checks `number <= n`, then increments it after each iteration.
- This is the iterative sum from 1 through `n`.
- It takes O(n) time and O(1) extra space.

```java
long formula = (long) n * (n + 1) / 2;
```
- Computes the same result with the arithmetic-series formula.
- The cast to `long` prevents multiplication overflow for larger `int` values.
- This formula takes O(1) time and O(1) extra space.

```java
for (int value : values) {
    total += value;
}
```
- Uses an enhanced `for` loop to visit each array value.
- It is concise when the index is not needed.

```java
for (int row = 1; row <= size; row++) {
    for (int column = 1; column <= size; column++) {
        System.out.printf("%4d", row * column);
    }
}
```
- Uses nested `for` loops to generate rows and columns.
- The inner loop finishes for every row before the outer loop advances.

## Day 6 example: line-by-line explanation

File: `examples/day-006/Day6.java`

```java
static CalculationInput readCalculation(Scanner scanner) {
    ...
    return new CalculationInput(firstNumber, operator, secondNumber);
}
```
- Defines a method whose parameter is a `Scanner`.
- The method reads input and returns a grouped `CalculationInput` object.
- A parameter is the variable declared by the method; the actual `Scanner` passed at the call site is an argument.

```java
static double calculate(double firstNumber, double secondNumber, String operator) {
    ...
}
```
- Defines a calculation method with three parameters and a `double` return type.
- It contains only calculation logic, so it can be called and tested without console input.
- It throws `IllegalArgumentException` for an unsupported operator or division by zero.

```java
static void printResult(CalculationInput input, double result) {
    System.out.printf(...);
}
```
- Defines an output method that accepts the input and calculated result.
- `void` means the method performs output but does not return a value.

```java
static boolean isPrime(int number) {
    if (number < 2) {
        return false;
    }

    for (int divisor = 2; divisor <= number / divisor; divisor++) {
        if (number % divisor == 0) {
            return false;
        }
    }

    return true;
}
```
- Returns `false` for integers below two.
- Checks only divisors up to `number / divisor`, which is equivalent to checking through the square root without overflowing.
- A divisor proves the number is composite; no divisor means the number is prime.
- This method takes O(sqrt(n)) time in the worst case and O(1) extra space.

## Day 7 example: line-by-line explanation

File: `examples/day-007/Day7.java`

```java
int[] scores = {88, 92, 76, 95, 84};
```
- Creates an integer array with a fixed size of five.
- The valid indices are 0 through `scores.length - 1`.
- An array cannot grow after it is created; a dynamic collection would be needed for changing size.

```java
for (int index = 0; index < scores.length; index++) {
    int score = scores[index];
}
```
- Starts at index 0 and stops before `scores.length`.
- This boundary prevents `ArrayIndexOutOfBoundsException`.
- The loop uses `scores[index]` to read one value at each index.

```java
double average = (double) total / scores.length;
```
- Converts `total` to a `double` before division.
- Without the cast, integer division would discard the decimal part.

```java
int left = 0;
int right = values.length - 1;

while (left < right) {
    int temporary = values[left];
    values[left] = values[right];
    values[right] = temporary;
    left++;
    right--;
}
```
- Uses one pointer at the first index and another at the last index.
- Each swap places two values in their final positions.
- The pointers move toward the center until they meet or cross.
- Reversing in place uses O(1) extra space and O(n) time.

## Day 8 example: line-by-line explanation

File: `examples/day-008/Day8.java`

```java
String literalOne = "Java";
String literalTwo = "Java";
String constructed = new String("Java");
```
- String literals with the same value may share an interned object.
- `new String("Java")` creates a distinct object even when the value is the same.
- `==` compares object references, while `equals` compares String values.

```java
if (text == null) {
    throw new IllegalArgumentException("Text must not be null.");
}
```
- Checks for `null` before calling String methods.
- This prevents a `NullPointerException` and gives a clear error for missing input.

```java
if (Character.isLetter(character)) {
    if (!inWord) {
        words++;
        inWord = true;
    }
}
```
- Counts a word only when the first letter of a new word appears.
- A sequence of letters is one word; punctuation or spaces set `inWord` to false.

```java
if ("aeiouAEIOU".indexOf(character) >= 0) {
    vowels++;
}
```
- Searches for the character in a String containing all supported vowels.
- An index of 0 or greater means the character was found.

```java
while (left < right) {
    while (left < right && !Character.isLetterOrDigit(text.charAt(left))) {
        left++;
    }
    while (left < right && !Character.isLetterOrDigit(text.charAt(right))) {
        right--;
    }
    if (left < right && Character.toLowerCase(text.charAt(left))
            != Character.toLowerCase(text.charAt(right))) {
        return false;
    }
    left++;
    right--;
}
```
- Skips punctuation and other non-alphanumeric characters at both pointers.
- Compares characters after converting them to lowercase.
- It returns false on the first mismatch and true when every pair matches.
- The algorithm uses O(1) extra space and O(n) time.

```java
StringBuilder builder = new StringBuilder();
builder.append("Java").append(" ").append("Strings");
```
- `StringBuilder` is mutable, so repeated appends change one buffer.
- This avoids creating many intermediate immutable String objects during repeated concatenation.

## Quick learning habit

After each day, say this out loud:

- What did the program do?
- Why did each line matter?
- What would happen if the input changed?
- What is the output of the program?

This habit will make future Java lessons much easier to remember.
