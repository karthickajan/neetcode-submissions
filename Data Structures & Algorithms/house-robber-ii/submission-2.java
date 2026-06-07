public class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int max = 0;
        if(n<4){
            
            for(int i: nums){
                max = i>max?i:max;
            }
            return max;
        }
        int prev2 = nums[n-1];
        int prev1 = Math.max(prev2,nums[0]);
        int max1 =0;
        for(int i=1;i<n-2; i++){
            max1 = Math.max(prev2+nums[i], prev1);
            prev2 = prev1;
            prev1 = max1;
        }
        prev1 = nums[0];
        prev2 = 0;
        int max2 =0;
        for(int i=1;i<n-1; i++){
            max2 = Math.max(prev2+nums[i], prev1);
            prev2 = prev1;
            prev1 = max2;
        }
        return max1>max2?max1:max2;
    }
}

