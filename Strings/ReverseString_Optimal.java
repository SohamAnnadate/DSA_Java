/*
    Problem: Reverse String
    Platform: LeetCode 344
    Level: Easy
    Approach: Using Two Pointer Approach 
    Time Complexity: O(n)
    Space Complexity: O(1)


                                        OPTIMAL SOLUTION (Two Pointers)
*/
public class ReverseString_Optimal {
    public static void reverseString(char[] s) {
        int left = 0;
        int right = s.length-1;  // n - 1

        while(left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        char s[] = {'h','e','l','l','o'};
        reverseString(s);
        for(char i : s) {
            System.out.println(i + " ");
        }
    }
}
