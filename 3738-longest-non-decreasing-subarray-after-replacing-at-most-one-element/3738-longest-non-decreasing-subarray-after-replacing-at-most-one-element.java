
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] l = new int[n], r = new int[n];

        for (int i = 0; i < n; i++) {
            l[i] = 1;
            if (i > 0 && nums[i] >= nums[i-1])
                l[i] = l[i-1] + 1;
        }

        for (int i = n-1; i >= 0; i--) {
            r[i] = 1;
            if (i < n-1 && nums[i] <= nums[i+1])
                r[i] = r[i+1] + 1;
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {
            int a = i > 0 ? l[i-1] : 0;
            int b = i < n-1 ? r[i+1] : 0;

            ans = Math.max(ans, Math.max(a, b) + 1);

            if (i > 0 && i < n-1 &&
                nums[i-1] <= nums[i+1])
                ans = Math.max(ans, a + b + 1);
        }

        return Math.min(ans, n);
    }
}
