/*
    Problem: Rotate String 
    Platform: LeetCode 796
    Level: Easy
    Approach: First check length of both string and goal if is equal then iterate through the string
                add the substring[i] + substring[0,i] into the result string then check if it matches to the goal string if yes return true else perform iteration until string ends.
    Time Complexity: O(n x n)
    Space Complexity: O(n)
*/

public class RotateString {
    public static boolean rotateString(String s, String goal) {
        if(s.length() != goal.length()) return false;
        for(int i = 0; i < s.length(); i++) {
            String result = s.substring(i) + s.substring(0, i);
            if(result.equals(goal)) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        String s = "abcde";
        String goal = "cdeab";
        System.out.println(rotateString(s, goal));
    }
}
