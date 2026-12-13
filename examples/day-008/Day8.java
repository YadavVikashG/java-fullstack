public class Day8 {
    public static void main(String[] args) { // Starts the program.
        String text = "Java is fun!"; // Creates the text to analyze.
        TextSummary summary = analyzeText(text); // Calculates the text statistics.

        System.out.println("Text: " + text); // Prints the original text.
        System.out.println("Characters: " + summary.characters); // Prints the character count.
        System.out.println("Words: " + summary.words); // Prints the word count.
        System.out.println("Vowels: " + summary.vowels); // Prints the vowel count.

        String literalOne = "Java"; // Creates one String literal.
        String literalTwo = "Java"; // Reuses the same interned literal value.
        String constructed = new String("Java"); // Creates a distinct String object with the same value.
        System.out.println("== for literals: " + (literalOne == literalTwo)); // Compares object references.
        System.out.println("== for constructed String: " + (literalOne == constructed)); // Shows reference inequality.
        System.out.println("equals for constructed String: " + literalOne.equals(constructed)); // Compares values.
        System.out.println("equalsIgnoreCase: " + literalOne.equalsIgnoreCase("JAVA")); // Ignores case for value comparison.

        String[] samples = {"", "a", "Racecar", "A man, a plan, a canal: Panama!"}; // Creates palindrome test cases.
        for (String sample : samples) { // Visits every test case.
            System.out.println("\"" + sample + "\" is palindrome: " + isPalindrome(sample)); // Prints each result.
        }

        StringBuilder builder = new StringBuilder(); // Creates a mutable text builder.
        builder.append("Java").append(" ").append("Strings"); // Builds text without repeated immutable String replacement.
        System.out.println("StringBuilder result: " + builder); // Prints the built text.
    } // Ends the main method.

    static TextSummary analyzeText(String text) { // Counts characters, words, and vowels.
        if (text == null) { // Checks for a missing String.
            throw new IllegalArgumentException("Text must not be null."); // Rejects missing input.
        }

        int characters = text.length(); // Counts every character, including spaces and punctuation.
        int words = 0; // Starts the word count at zero.
        boolean inWord = false; // Tracks whether the current character belongs to a word.
        int vowels = 0; // Starts the vowel count at zero.

        for (int index = 0; index < text.length(); index++) { // Visits every valid character index.
            char character = text.charAt(index); // Reads the character at the current index.
            if (Character.isLetter(character)) { // Checks whether the character is a letter.
                if (!inWord) { // Checks whether a new word starts.
                    words++; // Counts the new word.
                    inWord = true; // Marks that a word is currently active.
                }
                if ("aeiouAEIOU".indexOf(character) >= 0) { // Checks whether the letter is a vowel.
                    vowels++; // Counts the vowel.
                }
            } else { // Handles spaces, punctuation, and other nonletters.
                inWord = false; // Ends the current word.
            }
        }

        return new TextSummary(characters, words, vowels); // Returns the three statistics.
    } // Ends analyzeText.

    static boolean isPalindrome(String text) { // Checks palindrome value after normalization.
        if (text == null) { // Checks for missing input.
            throw new IllegalArgumentException("Text must not be null."); // Rejects missing input.
        }

        int left = 0; // Starts at the first character.
        int right = text.length() - 1; // Starts at the last character.

        while (left < right) { // Moves the pointers toward the center.
            while (left < right && !Character.isLetterOrDigit(text.charAt(left))) { // Skips non-alphanumeric left characters.
                left++; // Moves the left pointer right.
            }
            while (left < right && !Character.isLetterOrDigit(text.charAt(right))) { // Skips non-alphanumeric right characters.
                right--; // Moves the right pointer left.
            }
            if (left < right && Character.toLowerCase(text.charAt(left)) != Character.toLowerCase(text.charAt(right))) { // Compares normalized characters.
                return false; // Different characters prove the text is not a palindrome.
            }
            left++; // Moves the left pointer toward the center.
            right--; // Moves the right pointer toward the center.
        }

        return true; // Every compared pair matched.
    } // Ends isPalindrome.

    static final class TextSummary { // Groups the three text statistics.
        final int characters; // Stores the character count.
        final int words; // Stores the word count.
        final int vowels; // Stores the vowel count.

        TextSummary(int characters, int words, int vowels) { // Constructs a text summary.
            this.characters = characters; // Assigns the character count.
            this.words = words; // Assigns the word count.
            this.vowels = vowels; // Assigns the vowel count.
        } // Ends the constructor.
    } // Ends TextSummary.
} // Ends the Day8 class.
