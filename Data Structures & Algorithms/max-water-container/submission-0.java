class Solution {
    public int maxArea(int[] heights) {
        int left =0;
        int n = heights.length;
        int right = n-1;
        int a =0;
        while(left<right){
            int h = Math.min(heights[left], heights[right]);
            a = Math.max(a, h * (right - left));
            if(heights[left]>heights[right]){
                right--;
            }else {
                left++;
            }
        }
        return a;
    }
}
