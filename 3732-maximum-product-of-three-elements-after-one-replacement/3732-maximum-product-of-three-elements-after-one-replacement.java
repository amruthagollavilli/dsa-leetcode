class Solution {
    public long maxProduct(int[] nums) {
        long mx1 = 0;
        long mx2 = 0;

        for (int x : nums) {
            long v = Math.abs((long) x);
            if (v > mx1) {
                mx2 = mx1;
                mx1 = v;
            } else if (v > mx2) {
                mx2 = v;
            }
        }

        return mx1 * mx2 * 100_000L;
    }
}