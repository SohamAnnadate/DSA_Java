/*
    Problem: Valid Anagram
    Platform: LeetCode 242 [ Easy ]
    Approach: Count Frequency of each String in HashMap 

    Time Complexity: O(n)
    Space Complexity: O(1)
*/

import java.util.HashMap;
class ValidAnagram {
    public static boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();

        for(char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for(char c : t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) - 1);

            if(map.get(c) < 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";

        System.out.println(isAnagram(s, t));
    }
}