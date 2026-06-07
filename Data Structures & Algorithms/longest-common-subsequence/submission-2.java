class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[][] memo = new int[m+1][n+1];
        for (int[] row : memo) java.util.Arrays.fill(row, -1);
        if(m<n) return longestCommonSubsequence(text2, text1);
        return f(text1, text2, m,n, memo);
    }
    public int f(String text1, String text2, int i, int j, int[][] memo){
        if(i==0 || j==0) return 0;
        if (memo[i][j] != -1) return memo[i][j];
        if(text1.charAt(i-1)==text2.charAt(j-1)) return memo[i][j] = 1+f(text1, text2,i-1,j-1,memo);
        return memo[i][j] =  Math.max(f(text1, text2,i,j-1,memo),f(text1, text2,i-1,j,memo));
    }
}
