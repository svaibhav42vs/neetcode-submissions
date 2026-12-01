class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
     List<List<Integer>> adj = new ArrayList<>();

     for(int i=0;i<numCourses;i++){
        adj.add(new ArrayList<>());
     }

     int[] indegree = new int[numCourses];

     for(int[] p : prerequisites){
        int courses = p[0];
        int pre = p[1];

        adj.get(pre).add(courses);
        indegree[courses]++;
     }   

     Queue<Integer> q = new LinkedList<>();

     for(int i=0;i<numCourses;i++){
        if(indegree[i] == 0){
            q.offer(i);
        }
     }

     List<Integer> ans = new ArrayList<>();

     while(!q.isEmpty()){
        int curr = q.poll();

        ans.add(curr);

        for(int next : adj.get(curr)){
            indegree[next]--;

            if(indegree[next] == 0){
                q.offer(next);
            }
        }
     }

     if(ans.size() != numCourses){
        return new int[0];
     }

     int[] result = new int[numCourses];

     for (int i = 0; i < numCourses; i++) {
            result[i] = ans.get(i);
        }

        return result;
         }
}
