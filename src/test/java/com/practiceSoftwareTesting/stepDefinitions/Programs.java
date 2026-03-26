package com.practiceSoftwareTesting.stepDefinitions;

import io.cucumber.java.en.Given;

import java.util.*;

public class Programs {

    @Given("Finding the Palindrome word in a Sentence")
    public void findingThePalindromeWordInASentence() {
        String sentence = "My mom name is a Nayan";

        String[] words = sentence.split(" ");

        List<String> palindromeWords = new ArrayList<>();

        for (String word : words) {
            word = word.toLowerCase();

            if (isPalindrome(word) && word.length() > 1) {
                palindromeWords.add(word);
            }
        }

        System.out.println("Palindrome words: " + palindromeWords);
    }

    public boolean isPalindrome(String word) {
        boolean isPalindrome = true;

        for (int i = 0; i < word.length() / 2; i++) {
            if (word.charAt(i) != word.charAt(word.length() - i - 1)) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome && word.length() > 1)
            System.out.println(word + " is a Palindrome word");

        return isPalindrome;
    }

    @Given("Find the count of the Palindrome words in a {string}")
    public List<String> findTheCountOfThePalindromeWordsInASentence(String sentence) {
        // Removing all special characters
        sentence = sentence.replaceAll("[^a-zA-Z0-9 ]", "");

        String[] words = sentence.split(" ");
        List<String> palindromeWords = new ArrayList<>();
        List<String> nonPalindromeWords = new ArrayList<>();
        List<String> replaceNonPalindromeWordsWithX = new ArrayList<>();

        if (!sentence.isEmpty()) {
            for (String word : words) {
                word = word.toLowerCase();
                boolean isPalindrome = true;

                for (int i = 0; i < word.length() / 2; i++) {
                    if (word.charAt(i) != word.charAt(word.length() - i - 1)) {
                        isPalindrome = false;
                        break;
                    }
                }

                // Get Palindromes and skip letter
                if (isPalindrome && word.length() > 1)
                    palindromeWords.add(word);
                else if (!isPalindrome && word.length() > 1)
                    nonPalindromeWords.add(word);

                // Replace Non-Palindrome words with X
                if (isPalindrome && word.length() > 1)
                    replaceNonPalindromeWordsWithX.add(word);
                else if (!isPalindrome && word.length() > 1)
                    replaceNonPalindromeWordsWithX.add("X");
            }

            System.out.println("Replace Non-Palindrome words with X: " + replaceNonPalindromeWordsWithX);

            System.out.println("Non-Palindrome words: " + nonPalindromeWords);

            // To find out the Frequency of the Palindrome words
            Map<String, Integer> palindromeWordsCount = new LinkedHashMap<>();

            for (String palindromeWord : palindromeWords) {
                if (!palindromeWord.isEmpty())
                    palindromeWordsCount.put(palindromeWord, palindromeWordsCount.getOrDefault(palindromeWord, 0) + 1);
            }

            for (Map.Entry<String, Integer> entry : palindromeWordsCount.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }

            if (!nonPalindromeWords.isEmpty())
                System.out.println("First Non-Palindrome word: " + nonPalindromeWords.get(0));

            System.out.println("Palindrome words: " + palindromeWords);
            System.out.println("Palindrome words count: " + palindromeWords.size());

            //Finding the longest Palindrome word
            String longestPalindromeWord = "";

            for (int j = 0; j < palindromeWords.size(); j++) {
                for (int k = 0; k < palindromeWords.size(); k++) {
                    if (palindromeWords.get(j).length() < palindromeWords.get(k).length()) {
                        longestPalindromeWord = palindromeWords.get(k);
                    }
                }
            }

            System.out.println("Longest Palindrome word : " + longestPalindromeWord);
        } else
            System.out.println("Empty Sentence");

        return palindromeWords;
    }

    @Given("Find the count of the unique Palindrome words in a {string}")
    public void findTheCountOfTheUniquePalindromeWordsInASentence(String sentence) {
        Set<String> uniquePalindromeWords = new LinkedHashSet<>(findTheCountOfThePalindromeWordsInASentence(sentence));

        System.out.println("Unique Palindrome words: " + uniquePalindromeWords);
    }
}
