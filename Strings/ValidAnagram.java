/*
    Problem: Valid Anagram
    Platform: LeetCode 242
    Level: Easy
    Approach: Fisrt convert both strings to char array then Sort both string and then compare them return true if equals else return false 
    Time Complexity: O(n log n)
    Space Complexity: O(n)
*/

import java.util.Arrays;

class ValidAnagram {
    public static boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        
        char[] x = s.toCharArray();
        char[] y = t.toCharArray();
        
        Arrays.sort(x);
        Arrays.sort(y);

        return Arrays.equals(x, y);
    }
    public static void main(String args[]) {
        String s = "anagram";
        String t = "nagaram";
        System.out.println(isAnagram(s,t));
    }
}