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

## Day 9 example: line-by-line explanation

File: `examples/day-009/Day9.java`

```java
static ScoreSummary analyzeScores(int[] scores) {
    validateScores(scores);
    int total = calculateTotal(scores);
    int minimum = findMinimum(scores);
    int maximum = findMaximum(scores);
    ...
}
```
- Decomposes the analyzer into small methods with one responsibility each.
- `analyzeScores` coordinates the steps, while helper methods perform validation and calculations.
- Small methods are easier to test and to inspect with a debugger.

```java
for (int index = 0; index < scores.length; index++) {
    if (scores[index] < 0 || scores[index] > 100) {
        throw new IllegalArgumentException(
            "Score at index " + index + " must be between 0 and 100.");
    }
}
```
- Checks every array index before calculations begin.
- The error includes the failing index, which makes the symptom easier to reproduce and diagnose.
- `||` checks both invalid boundaries.

```java
int total = 0;
for (int score : scores) {
    total += score;
}
return total;
```
- Uses an enhanced `for` loop because the score index is not needed.
- The method has a clear input/output contract: an array goes in, a sum comes out.

```java
for (int index = 0; index < values.length; index++) {
    if (values[index] == target) {
        return index;
    }
}
return -1;
```
- Checks values from left to right and returns immediately on the first match.
- `-1` is a clear not-found result because array indices cannot be negative.
- Linear search takes O(n) time in the worst case and O(1) extra space.

## Day 10 example: line-by-line explanation

File: `examples/day-010/Day10.java`

```java
if (!scanner.hasNextInt()) {
    System.out.println("Error: score count must be a whole number.");
    scanner.close();
    return;
}
```
- Checks the input type before reading the score count.
- It reports a clear error and exits instead of allowing a scanner mismatch exception.

```java
int[] scores = readScores(scanner, count);
scanner.close();

if (scores == null) {
    return;
}
```
- Reads all scores into a fixed-size array.
- `null` is used as a clear failure signal when one score is invalid.
- The program stops before calculating a summary for invalid input.

```java
int total = 0;
int minimum = scores[0];
int maximum = scores[0];

for (int index = 0; index < scores.length; index++) {
    int score = scores[index];
    total += score;
    if (score < minimum) {
        minimum = score;
    }
    if (score > maximum) {
        maximum = score;
    }
}
```
- Finds the total, minimum, and maximum in one array traversal.
- Each element is read once, so the algorithm uses O(n) time.
- It uses O(1) extra space because only a few variables are needed.

```java
double average = (double) total / scores.length;
char grade = gradeForAverage(average);
```
- Converts the integer total to a decimal before division.
- Passes the average to a focused grade method with clear input/output behavior.

```java
static char gradeForAverage(double average) {
    if (average >= 90) {
        return 'A';
    } else if (average >= 80) {
        return 'B';
    } ...
}
```
- Checks grade boundaries from highest to lowest.
- The first matching branch returns immediately, so the branches do not overlap.

## Day 11 example: line-by-line explanation

File: `examples/day-011/Day11.java`

```java
Book firstBook = new Book(...);
Book secondBook = new Book(...);
```
- `Book` is the class blueprint, while `firstBook` and `secondBook` are two distinct object instances.
- `new` allocates an object and calls the `Book` constructor.
- Each object stores its own title, author, ISBN, and availability.

```java
private final String title;
private final String author;
private final String isbn;
private boolean available;
```
- Fields store state belonging to each `Book` instance.
- `private` limits direct access to the class.
- `final` prevents the title, author, and ISBN from changing after construction.

```java
Book(String title, String author, String isbn, boolean available) {
    this.title = title;
    this.author = author;
    this.isbn = isbn;
    this.available = available;
}
```
- A constructor initializes a newly created object.
- `this.title` means the field on the current object.
- The unqualified `title` means the constructor parameter.

```java
void borrow() {
    if (!available) {
        throw new IllegalStateException("Book is already borrowed.");
    }
    available = false;
}
```
- An instance method operates on the current object's state.
- Borrowing one book changes only that object's `available` field.
- The method rejects an invalid second borrow with an exception.

```java
for (int value : values) {
    if (value == target) {
        count++;
    }
}
```
- Scans every array value and compares it with the target.
- It counts matching occurrences and returns zero when no value matches.
- The scan takes O(n) time and O(1) extra space.

## Day 12 example: line-by-line explanation

File: `examples/day-012/Day12.java`

```java
private final String memberId;
private String name;
```
- Private fields hide direct state access from other classes.
- `memberId` is final because the member's ID should not change after construction.
- `name` is mutable, but changes must pass through a validated method.

```java
if (!isValidMemberId(memberId)) {
    throw new IllegalArgumentException(...);
}
if (!isValidName(name)) {
    throw new IllegalArgumentException(...);
}
```
- Validates constructor arguments before assigning state.
- This preserves the object's invariants from the moment it is created.
- Invalid data cannot enter through the public construction path.

```java
void rename(String newName) {
    if (!isValidName(newName)) {
        throw new IllegalArgumentException(...);
    }
    name = newName;
}
```
- Exposes an intentional operation instead of a generic setter.
- It validates the new value before changing state.
- The method protects the invariant that a member name cannot be blank.

```java
int nextNonzero = 0;
for (int index = 0; index < values.length; index++) {
    if (values[index] != 0) {
        int temporary = values[nextNonzero];
        values[nextNonzero] = values[index];
        values[index] = temporary;
        nextNonzero++;
    }
}
```
- Uses `nextNonzero` as the destination for the next nonzero value.
- It swaps each nonzero into its final relative position.
- The array is modified in place with O(n) time and O(1) extra space.

## Day 13 example: line-by-line explanation

File: `examples/day-013/Day13.java`

```java
static final class Loan {
    private final String memberId;
    private final String bookIsbn;
    private final LocalDate checkoutDate;
    private final LocalDate dueDate;
}
```
- `final` fields can be assigned only during construction.
- The class has no setter methods, so its state cannot change after construction.
- `LocalDate` is immutable, so its date values cannot be changed in place.

```java
if (checkoutDate == null) {
    throw new IllegalArgumentException("Checkout date must not be null.");
}
if (loanDays < 1) {
    throw new IllegalArgumentException("Loan days must be at least one.");
}
```
- Validates required values before assigning state.
- A loan cannot exist without a checkout date or with a non-positive loan length.
- Constructor validation ensures every created loan satisfies the same invariants.

```java
this.checkoutDate = checkoutDate;
this.dueDate = checkoutDate.plusDays(loanDays);
```
- Stores the checkout date and calculates the due date once.
- `plusDays` returns a new `LocalDate`, leaving the original date unchanged.

```java
while (firstIndex < first.length && secondIndex < second.length) {
    if (first[firstIndex] <= second[secondIndex]) {
        merged[mergedIndex] = first[firstIndex];
        firstIndex++;
    } else {
        merged[mergedIndex] = second[secondIndex];
        secondIndex++;
    }
    mergedIndex++;
}
```
- Compares the next values from both sorted arrays.
- It copies the smaller value, advances one pointer, and writes the result.
- The remaining values are copied by separate loops.
- The merge takes O(n + m) time and O(n + m) extra space for the result.

## Day 14 example: line-by-line explanation

File: `examples/day-014/Day14.java`

```java
static final class Library {
    private final Book[] books = new Book[10];
    private final Member[] members = new Member[10];
}
```
- `Library` is composed of `Book` and `Member` objects.
- The library owns collections of those objects, but each object keeps its own focused state and behavior.
- Composition models a has-a relationship without using inheritance.

```java
Loan checkout(String memberId, String isbn, LocalDate checkoutDate, int loanDays) {
    Member member = findMember(memberId);
    Book book = findBook(isbn);
    ...
    book.markBorrowed();
    return new Loan(...);
}
```
- Coordinates the checkout request across multiple objects.
- The library finds the member and book, then asks the book to change its own state.
- The library creates a `Loan` only after the required objects are found and the book is available.
- This keeps lookup and coordination in the library while availability remains the book's responsibility.

```java
int uniqueLength = 1;
for (int index = 1; index < values.length; index++) {
    if (values[index] != values[uniqueLength - 1]) {
        values[uniqueLength] = values[index];
        uniqueLength++;
    }
}
return uniqueLength;
```
- Uses the first value as the initial unique value.
- Copies only values that differ from the last unique value.
- The array is modified in place and the returned length defines the logical array size.
- The algorithm takes O(n) time and O(1) extra space.

## Day 15 example: line-by-line explanation

File: `examples/day-015/Day15.java`

```java
Notification email = new EmailNotification(...);
Notification sms = new SmsNotification(...);
sendNotification(email, "...");
sendNotification(sms, "...");
```
- Both objects are stored through the shared `Notification` interface.
- The caller depends only on the `send` operation, not on either implementation.
- Each call uses dynamic dispatch to run the implementation selected at runtime.

```java
interface Notification {
    void send(String message);
}
```
- Defines a focused contract for interchangeable notification implementations.
- An interface keeps unrelated types from being forced into an inheritance hierarchy.

```java
static abstract class BaseNotification implements Notification {
    ...
    protected abstract String getChannel();
}

static final class EmailNotification extends BaseNotification {
    EmailNotification(String address) {
        super(address);
    }
}
```
- Uses an abstract base to share validation and output behavior across related notification types.
- `extends` creates an inheritance relationship, and `super(address)` calls the base constructor.
- Subclasses override `getChannel` to provide their own runtime behavior.

```java
@Override
public void send(String message) {
    ...
}
```
- `@Override` documents that the method implements the interface contract.
- The compiler checks that the method signature matches the interface.
- Email and SMS provide different behavior for the same operation.

```java
long expectedSum = (long) maximum * (maximum + 1) / 2;
long actualSum = 0;
...
return (int) (expectedSum - actualSum);
```
- Calculates the sum of the full range and subtracts the sum of present values.
- The remaining difference is the missing number.
- It uses O(n) time and O(1) extra space but can overflow an `int`, so the calculation uses `long`.

```java
int missing = maximum;
for (int index = 1; index < maximum; index++) {
    missing ^= index;
}
for (int value : values) {
    missing ^= value;
}
return missing;
```
- XORs every number in the full range, then XORs every present value.
- Matching values cancel because `x ^ x == 0`, leaving only the missing number.
- It uses O(n) time and O(1) extra space with no sum overflow risk.

## Day 16 example: line-by-line explanation

File: `examples/day-016/Day16.java`

```java
interface BookRepository {
    void save(Book book);
    Book findByIsbn(String isbn);
    boolean removeByIsbn(String isbn);
}
```
- Defines the behavior required from a book repository.
- The interface does not prescribe whether storage is memory, a file, or a database.
- The library can depend on this contract instead of a concrete storage class.

```java
static final class Library {
    private final BookRepository repository;

    Library(BookRepository repository) {
        this.repository = repository;
    }
}
```
- Injects a `BookRepository` implementation through the constructor.
- The library can use any implementation that honors the interface.
- Swapping implementations does not require changing the library's calling code.

```java
default boolean contains(String isbn) {
    return findByIsbn(isbn) != null;
}
```
- Adds a default method implemented in the interface.
- It uses the required `findByIsbn` operation, so implementations do not need separate contains code.

```java
int[] frequencies = new int[26];
for (int index = 0; index < first.length(); index++) {
    frequencies[Character.toLowerCase(first.charAt(index)) - 'a']++;
    frequencies[Character.toLowerCase(second.charAt(index)) - 'a']--;
}
```
- Uses an array of 26 counts for lowercase English letters.
- It increments one string's frequency and decrements the other's frequency.
- All frequencies must be zero for the strings to be anagrams.
- This approach takes O(n) time and O(1) extra space for a fixed alphabet.

## Day 17 example: line-by-line explanation

File: `examples/day-017/Day17.java`

```java
enum LoanStatus {
    ACTIVE,
    OVERDUE,
    RETURNED
}
```
- Defines a finite set of named loan states.
- An enum prevents arbitrary strings such as `"active "` or `"DONE"` from representing state.
- The compiler can check that switch cases cover every enum value.

```java
boolean valid = switch (status) {
    case ACTIVE -> nextStatus == LoanStatus.OVERDUE
            || nextStatus == LoanStatus.RETURNED;
    case OVERDUE -> nextStatus == LoanStatus.RETURNED;
    case RETURNED -> false;
};
```
- Uses a switch expression to return a valid-transition result.
- Active can become overdue or returned, overdue can become returned, and returned is terminal.
- An invalid transition throws an exception instead of creating an impossible loan state.

```java
record SearchResult(String title, String isbn, int matchScore) {
    SearchResult {
        ...
    }
}
```
- Defines a compact immutable data carrier for a search result.
- A record automatically provides fields, accessors, `equals`, `hashCode`, and `toString`.
- The compact constructor validates data before the record is created.

```java
int candidate = values[0];
int count = 0;

for (int value : values) {
    if (count == 0) {
        candidate = value;
    }
    if (value == candidate) {
        count++;
    } else {
        count--;
    }
}
```
- Uses Boyer-Moore voting to find a possible majority candidate.
- Matching values add to the balance; differing values subtract from it.
- A majority element remains as the candidate after the scan.
- The second pass verifies the guarantee because the input may not contain a majority.

## Day 18 example: line-by-line explanation

Files:
- `examples/day-018/Day18.java`
- `examples/day-018/domain/Book.java`
- `examples/day-018/repository/BookRepository.java`
- `examples/day-018/repository/InMemoryBookRepository.java`
- `examples/day-018/service/Library.java`

```java
package day018.domain;
```
- Places `Book` in a package named for its domain responsibility.
- Package names group related types and support Java's visibility rules.

```java
public interface BookRepository {
    void save(Book book);
    Book findByIsbn(String isbn);
}
```
- Defines the repository contract without exposing storage details.
- The service depends on this interface, not on the in-memory implementation.

```java
public final class Library {
    private final BookRepository repository;

    public Library(BookRepository repository) {
        this.repository = repository;
    }
}
```
- Keeps repository dependency injection in the service package.
- The library exposes only the operations needed by callers.
- A different repository implementation can be supplied without changing the library's public API.

```java
int normalized = rotations % values.length;
if (normalized < 0) {
    normalized += values.length;
}
```
- Converts any rotation count to an equivalent value from 0 through `values.length - 1`.
- This prevents a large rotation from requiring many moves.
- It also gives negative rotations a positive equivalent.

```java
reverse(values, 0, values.length - 1);
reverse(values, 0, normalized - 1);
reverse(values, normalized, values.length - 1);
```
- Reverses the whole array, then reverses the two sections that form the rotated result.
- The reversal approach uses O(n) time and O(1) extra space.
- An extra-array approach also takes O(n) time but uses O(n) additional space.

## Quick learning habit

After each day, say this out loud:

- What did the program do?
- Why did each line matter?
- What would happen if the input changed?
- What is the output of the program?

This habit will make future Java lessons much easier to remember.
