/*
    Problem: Frequency of the Most Frequent Element
    Platform: LeetCode 1838
    Level: Medium
    Approach: Sort the array, then use a sliding window to find the maximum number of elements that can be made equal to the largest element in the window using at most `k` increments.
    Time Complexity: O(n lon n)
    Space Complexity: O(log n)
*/


import java.util.Arrays;

class FrequencyoftheMostFrequentElement {
    public static int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int l = 0;
        int r = 0;
        int res = 0;
        long total = 0;

        while(r < nums.length) {
            total += nums[r];

            while((long)nums[r] * (r - l + 1) > total + k) {
                total -= nums[l];
                l++;
            }
            res = Math.max(res, r-l+1);
            r++;
        }
        return res;
    }
    public static void main(String[] args) {
        int[] nums = new int[] {1,2,4};
        int k = 5;
        System.out.println(maxFrequency(nums, k));
    }
}
