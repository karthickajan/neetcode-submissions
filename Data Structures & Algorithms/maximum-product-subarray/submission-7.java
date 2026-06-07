class Solution {
    public int maxProduct(int[] nums) {
        int res = nums[0];
        int curMax = 1, curMin = 1;
        for (int n : nums) {
            int tmp = curMax * n;
            curMax = Math.max(n, Math.max(tmp, curMin * n));
            curMin = Math.min(n, Math.min(tmp, curMin * n));
            res = Math.max(res, curMax);
        }
        return res;
    }
}

