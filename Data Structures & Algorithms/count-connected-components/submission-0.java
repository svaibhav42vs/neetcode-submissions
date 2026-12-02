class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> list = new ArrayList<>();

        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            list.get(u).add(v);
            list.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        int count =0;

        for(int i=0;i<n;i++){
            if(!visited[i]){
                count++;

                Queue<Integer> q = new LinkedList<>();

                q.offer(i);
                visited[i] = true;
                while(!q.isEmpty()){
                    int node = q.poll();
                    for(int neighbour : list.get(node)){
                        if(!visited[neighbour]){
                            visited[neighbour] = true;
                            q.offer(neighbour);
                        }
                    }
                }
            }
        }

        return count;
            }
}
