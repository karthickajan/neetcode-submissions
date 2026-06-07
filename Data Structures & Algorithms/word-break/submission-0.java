class Solution {
    HashSet<String> wordSet;
    public boolean wordBreak(String s, List<String> wordDict) {
        wordSet = new HashSet<>(wordDict);
        int maxLen = 0;
        int n = s.length();
        for(String word: wordDict){
            maxLen = Math.max(word.length(), maxLen);
        }
        boolean[] dp = new boolean[n+1];
        dp[0] = true;
        for(int i =0; i<=n; i++){
            for(int j= i-1;j>=Math.max(0,i-maxLen);j--){
                if(dp[j] && wordSet.contains(s.substring(j,i))){
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n];
    }
}
