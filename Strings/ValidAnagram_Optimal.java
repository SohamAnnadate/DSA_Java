/*
    Problem: Valid Anagram
    Platform: LeetCode 242
    Level: Easy
    Approach: Initialize two freq arrays, iterate through the loop (str length) update the char freq and then compare both freq array (i < 26) check if freq 1 != freq2 if yes then return false or return true.
    Time Complexity: O(n)
    Space Complexity: O(1)
*/
// Approach 1 : 
public class ValidAnagram_Optimal {
    public static boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        
        int[] freqS = new int[26];
        int[] freqT = new int[26];
        
        int n = s.length();
        for(int i = 0; i < n; i++) {
            freqS[s.charAt(i) - 'a']++;
            freqT[t.charAt(i) - 'a']++;
        }

        for (int i = 0; i < freqS.length; i++) {
            if (freqS[i] != freqT[i]) {
                return false;
            }
        }
        return true;
    }
    public static void main(String args[]) {
        String s = "anagram";
        String t = "nagaram";
        System.out.println(isAnagram(s,t));
    }
}

// Approach 2
/* 
public class ValidAnagram_Optimal {
    public static boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        
        int[] cnt = new int[26];

        for(char c : s.toCharArray()) {
            cnt[i - 'a']++;
        }
        for(char c : t.toCharArray()) {
            cnt[i - 'a']--;
        }

        for(int i : cnt) {
            if(cnt[i] != 0) return false;
        }
        return true;
    }
    public static void main(String args[]) {
        String s = "anagram";
        String t = "nagaram";
        System.out.println(isAnagram(s,t));
    }
}
*/