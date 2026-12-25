/*
    Problem: Largest Odd Number in String
    Platform: LeetCode 1903
    Level: Easy
    Approach: You are given a string num, representing a large integer. Return the largest-valued odd integer (as a string) that is a non-empty substring of num, or an empty string "" if no odd integer exists.
    Time Complexity: O(n)
    Space Complexity: O(1)

                                        BRUTE FORCE
*/
 
public class LargestOddNum {
    public static String largestOddNumber(String num) {
        int res = -1;
        int n = num.length();
        int i;
        for(i = n - 1; i >= 0; i--) {
            if((num.charAt(i) - '0') % 2 == 1) {
                res = i;
                break;
            }
        }
        if(res == -1) return "";

        i = 0;
        while(i <= res) {
            if(num.charAt(i) != 0) break;
            i++;
        }
        return num.substring(i, res + 1);
    }
    public static void main(String[] args) {
        String num = "52";
        System.out.println(largestOddNumber(num));
    }
}
