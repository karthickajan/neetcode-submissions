class Solution {
    public void islandsAndTreasure(int[][] grid) {
        if(grid== null || grid.length == 0) return;
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        for(int i=0; i < m; i++){
            for(int j =0; j < n; j++){
                if(grid[i][j]==0) queue.add(new int[]{i,j});
            }
        }
        int[][] dirs = {{1,0},{0,1},{-1,0},{0,-1}};
        while(!queue.isEmpty()){
            int[] curr = queue.poll();
            for (int[] d : dirs) {
                int r = curr[0] + d[0], c = curr[1] + d[1];
                if(r>=0 && r<m && c>=0 && c<n && grid[r][c]==Integer.MAX_VALUE){
                    grid[r][c] = grid[curr[0]][curr[1]] + 1;
                    queue.add(new int[]{r, c});
                }
            }
        }
    }
}
