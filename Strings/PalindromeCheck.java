/*
    Problem: Palindrome Check
    Platform: LeetCode 125
    Level: Easy
    Approach: Check whether the given string is a palindrome by removing all non-alphanumeric characters, converting the remaining characters to lowercase, reversing the cleaned string, and comparing it with the original cleaned string.
    Time Complexity: O(n)
    Space Complexity: O(n)

                                        BRUTE FORCE
*/

class PalindromeCheck {
    public static boolean isPalindrome(String s) {
            String temp = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            char[] str = temp.toCharArray();
            int first = 0, last = str.length - 1;
            while(first < last) {
                char temp1 = str[last];
                str[last] = str[first];
                str[first] = temp1;

                first++;
                last--;
            }
            String res = new String(str);
            if(temp.equals(res)) {
                return true;
            }
            return false;
    }

    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
        System.out.println(isPalindrome(s));
    }
}