
/*
    Problem: Reverse String
    Platform: LeetCode 344
    Level: Easy
    Approach: Traverse through the Char arr and shift the values to the temp char array & then reverse temp element to the original array.
    Time Complexity: O(n)
    Space Complexity: O(n)


                                        BRUTE FORCE
*/



class ReverseString {
    public static void reverseString(char[] s) {
        int n = s.length;
        char[] temp = new char[n];
        for(int i = 0; i < n; i++) {
            temp[n - i - 1] = s[i];
        }
        for(int i = 0; i < n; i++) {
            s[i] = temp[i];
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
