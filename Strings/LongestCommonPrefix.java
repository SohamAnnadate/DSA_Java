/*
    Problem: Largest Common Prefix
    Platform: LeetCode 14
    Level: Easy
    Approach: Sort the Array first, the compare first and last string's char one by one. 
    Time Complexity: O(n log n × m)
    Space Complexity: O(n + m)

                                        BRUTE FORCE
*/


import java.util.Arrays;
public class LongestCommonPrefix {
    public static String longestCommonPrefix(String[] str) {
        String ans = "";
        Arrays.sort(str);
        String first = str[0];
        String last = str[str.length - 1];
        int min = Math.min(first.length(), last.length());

        for(int i = 0; i < min; i++) {
            if(first.charAt(i) != last.charAt(i)) return ans;
            ans += first.charAt(i);
        }
        return ans;
    }
    public static void main(String[] args) {
        String[] str = {"flowers", "flow", "fly", "flight"};
        System.out.println(longestCommonPrefix(str));
    }
}
