package org.example.palindrome;

/**
 * Palindrome is a word, phrase, number, or other sequence of characters that reads the same forward and backward (ignoring spaces, punctuation, and capitalization).
 */
class Solution {

    public boolean isPalindrome(String s) {
        String cleanString = s.replaceAll("\\s", "");
        cleanString = cleanString.toLowerCase();

        int head = 0;
        int tail = cleanString.length() - 1;

        while (head < tail) {
            if (!Character.isLetterOrDigit(cleanString.charAt(head))){
                head = head + 1;
                continue;
            }
            if (!Character.isLetterOrDigit(cleanString.charAt(tail))){
                tail = tail - 1;
                continue;
            }
            if (cleanString.charAt(head) != cleanString.charAt(tail))
                return false;

            head = head + 1;
            tail = tail - 1;
        }
        return true;
    }
}