/*
    Problem: Sort Characters by Frequency
    Platform: LeetCode 451
    Level: Medium
    Approach: Create HashMap which stores the frequency of characters and then sort it in a list and based on the frequency return a string (StringBuilder) .
    Time Complexity: O(n + k log k)
    Space Complexity: O(n + k)
*/

import java.util.*;     

public class SortCharactersByFrequency {
    public static String FreqSorted(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()) {        // O(n)
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        List<Character> list = new ArrayList<>(map.keySet());

        list.sort((a,b) ->          // O(k log k)
            map.get(b) - map.get(a)
        );

        StringBuffer str = new StringBuffer();

        for(char ch : list) {           // O(n)
            int freq = map.get(ch);

            for(int i = 0; i < freq; i++) {
                str.append(ch);
            }
        }
        return str.toString();
    }
    public static void main(String[] args) {
        String s = "tree";
        System.out.println(FreqSorted(s));
    }
}
