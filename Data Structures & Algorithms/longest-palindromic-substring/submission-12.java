class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        int max = 0;
        String ans = s.substring(0,1);
        for(int i=0; i<n-1; i++){
            for(int j = i+1; j<n; j++){
                String sub = s.substring(i,j+1);
                if(isPalindrome(sub)){
                    if(sub.length()>max){
                        ans = sub;
                        max = sub.length();
                    }
                }
            }
        }
        return ans;
    }
    public boolean isPalindrome(String s){
        int n = s.length();
        if(n<2) return true;
        for(int i=0; i<n/2; i++){
            if(s.charAt(i)!=s.charAt(n-1-i)){
                return false;
            }
        }
        System.out.println(s);
        return true;
    }
}
