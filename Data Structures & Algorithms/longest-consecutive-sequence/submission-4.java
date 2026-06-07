class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int n : nums) set.add(n);
        int max = 1;
        if(set.isEmpty()) return 0;
        for(int s: set){
            if(!set.contains(s-1)){
                int curr = s;
                int streak = 1;
                while(set.contains(curr+1)){
                    curr++;
                    streak++;
                    max = Math.max(max, streak);
                }
            }
        }
        return max;
    }
}
