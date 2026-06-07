class Solution {
    public int maxSubArray(int[] nums) {
        int curSum = 0;
        int sum = 0;
        int currMAx = Integer.MIN_VALUE;
        for(int i: nums){
            if(i>sum && sum<0){
                sum = 0;
            }
            sum += i;
            currMAx = Math.max(currMAx, sum);
        }
        return currMAx;
    }
}
