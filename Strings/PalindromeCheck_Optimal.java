/*
    Problem: Palindrome Check
    Platform: LeetCode 125
    Level: Easy
    Approach: Remove all non-alphanumeric characters, convert the string to lowercase, and use two pointers from opposite ends to compare characters until they meet or a mismatch is found.
    Time Complexity: O(n)
    Space Complexity: O(n)

                                        OPTIMAL (Two Pointer)
*/

class PalindromeCheck_Optimal {
    public static boolean isPalindrome(String s) {
            String temp = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            int first = 0;
            int last = temp.length() - 1;
            while(first < last) {
                if(temp.charAt(first) != temp.charAt(last)) {
                    return false;
                }
                first++;
                last--;
            }
            return true;
    }
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
        System.out.println(isPalindrome(s));
    }
}