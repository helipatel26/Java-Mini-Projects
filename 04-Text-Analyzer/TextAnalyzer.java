/*
 * MINI-PROJECT 4: TEXT ANALYZER
 *
 * Description:
 * A program that analyzes text entered by the user.
 * It counts words, identifies unique words, finds the most
 * frequent word, reverses the word order, and checks for palindromes.
 */

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Locale;

public class TextAnalyzer {

    // OPTION 1: Count the total number of words
    public static int countWords(String[] words) {

        return words.length;
    }

    // OPTION 2: Count the number of unique words (ignoring case)
    public static int countUniqueWords(String[] words) {

        // HashSet stores only unique words
        HashSet<String> uniqueWords = new HashSet<>();

        // Convert words to lowercase before adding them
        // This ensures that "Java" and "java" are treated equally
        for (String word : words) {
            uniqueWords.add(word.toLowerCase(Locale.ROOT));
        }

        // Return the number of unique words
        return uniqueWords.size();
    }

    // OPTION 3: Find the most frequent word and its count
    public static void findMostFrequentWord(String[] words) {

        // HashMap stores each word and its frequency
        HashMap<String, Integer> wordCount = new HashMap<>();

        // Count the frequency of each word
        for (String word : words) {

            // Convert the word to lowercase
            String lowerWord = word.toLowerCase(Locale.ROOT);

            // Increase the frequency by 1
            // If the word is not present, its initial count is 0
            wordCount.put(lowerWord,
                    wordCount.getOrDefault(lowerWord, 0) + 1);
        }

        // Variables to store the most frequent word and its count
        String mostFrequent = "";
        int maxCount = 0;

        // Find the word with the highest frequency
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {

            if (entry.getValue() > maxCount) {

                maxCount = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }

        // Display the result
        System.out.println("Most frequent word: " + mostFrequent);
        System.out.println("Frequency: " + maxCount);
    }

    // OPTION 4: Reverse the order of words
    public static String reverseWords(String[] words) {

        // StringBuilder efficiently builds the reversed sentence
        StringBuilder reversed = new StringBuilder();

        // Start from the last word and move towards the first
        for (int i = words.length - 1; i >= 0; i--) {

            // Add the current word
            reversed.append(words[i]);

            // Add a space between words
            // Avoid adding an extra space at the end
            if (i > 0) {
                reversed.append(" ");
            }
        }

        // Convert StringBuilder into a String and return it
        return reversed.toString();
    }

    // OPTION 5: Check whether the text is a palindrome
    public static boolean isPalindrome(String text) {

        // Convert the text to lowercase
        text = text.toLowerCase(Locale.ROOT);

        // Store only English letters (a-z)
        StringBuilder letters = new StringBuilder();

        // Ignore spaces, numbers and special characters
        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                letters.append(ch);
            }
        }

        // Reverse the cleaned text
        String reversed = new StringBuilder(letters)
                .reverse()
                .toString();

        // Compare the original cleaned text with its reverse
        return letters.toString().equals(reversed);
    }

    // MAIN METHOD: Entry point of the program
    public static void main(String[] args) {

        // Scanner reads input entered by the user
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a line of text: ");

        // Read the complete line and remove leading/trailing spaces
        String text = sc.nextLine().trim();

        // Check whether the user entered empty text
        if (text.isEmpty()) {
            System.out.println("No text entered.");
            sc.close();
            return;
        }

        /*
         * Remove punctuation at the beginning and end of words.
         * Split the sentence using one or more whitespace characters.
         */
        String cleanedText = text.replaceAll(
                "(?U)^[\\p{Punct}\\p{Punct}]+|[\\p{Punct}\\p{Punct}]+$", ""
        );

        String[] words = cleanedText.trim().split("\\s+");

        // Display the total number of words
        System.out.println("\nNumber of words: " + countWords(words));

        // Display the number of unique words
        System.out.println("Number of unique words: "
                + countUniqueWords(words));

        // Find and display the most frequent word
        findMostFrequentWord(words);

        // Reverse the order of words and display the result
        System.out.println("Reversed text: " + reverseWords(words));

        // Check whether the original text is a palindrome
        System.out.println("Palindrome: " + isPalindrome(text));

        // Close the Scanner
        sc.close();
    }
}
