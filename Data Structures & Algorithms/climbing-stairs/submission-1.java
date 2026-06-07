class Solution {
    public int climbStairs(int n) {
        int one = 1;
        int two = 1;
        if(n<2){
            return n;
        }
        int ans =0;
        for(int i=1;i<n;i++){
            ans= one+two;
            one = two;
            two = ans; 
        }
        return ans;
    }
}
