class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n<2) return nums[0];
        int max = 0;
        int prev1 = nums[0];
        int prev2 = 0;
        for(int i=1;i<n; i++){
            max = Math.max(prev2+nums[i], prev1);
            prev2 = prev1;
            prev1 = max;
        }
        return max;
     }
}