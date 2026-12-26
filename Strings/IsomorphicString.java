/*
    Problem: Isomorphic String
    Platform: LeetCode 205
    Level: Easy
    Approach: Compare each char form both string and check its presence at sMap & tMap and updtes its one way pair
    Time Complexity: O(n)
    Space Complexity: O(2 * 256)
*/

class IsomorphicString {
    public static boolean isIsomorphicString(String s, String t) {
        int[] sMap = new int[256], tMap = new int[256];
        int n = s.length();
        for(int i = 0; i < n; i++) {
            if(sMap[s.charAt(i)] != tMap[t.charAt(i)]) {
                return false;
            }
            sMap[s.charAt(i)] = i + 1;
            tMap[t.charAt(i)] = i + 1;
        }
        return true;
        // Isomorphic Strings
    }
    public static void main(String[] args) {
        String s = "egg";
        String t = "add";
        if(isIsomorphicString(s,t)) {
            System.out.println("Strings are Isomorphic.");
        } else {
            System.out.println("Strings are not Isomorphic.");
        }
    }
}