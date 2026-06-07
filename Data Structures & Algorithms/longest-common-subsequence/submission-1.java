class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[][] memo = new int[m][n];
        for (int[] row : memo) java.util.Arrays.fill(row, -1);
        if(m<n) return longestCommonSubsequence(text2, text1);
        return f(text1, text2, m-1,n-1, memo);
    }
    public int f(String text1, String text2, int i, int j, int[][] memo){
        if(i==-1 || j== -1) return 0;
        if (memo[i][j] != -1) return memo[i][j];
        if(text1.charAt(i)==text2.charAt(j)) return memo[i][j] = 1+f(text1, text2,i-1,j-1,memo);
        return memo[i][j] =  Math.max(f(text1, text2,i,j-1,memo),f(text1, text2,i-1,j,memo));
    }
}
