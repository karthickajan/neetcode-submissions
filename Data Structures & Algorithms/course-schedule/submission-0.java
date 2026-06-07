class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[numCourses];
        for(int i=0; i<numCourses;i++) adj.add(new ArrayList<>());
        for(int[] pre: prerequisites){
            adj.get(pre[1]).add(pre[0]);
            indegree[pre[0]]++;
        }
        Queue<Integer> queue = new LinkedList<>();
        for(int i =0; i<numCourses; i++){
            if(indegree[i]==0) queue.offer(i);
        }
        int count = 0;
        while(!queue.isEmpty()){
            int current = queue.poll();
            count++;
            for(int neighbor: adj.get(current)){
                if(--indegree[neighbor]==0) queue.offer(neighbor);
            }
        }
        return count==numCourses;
    }
}
