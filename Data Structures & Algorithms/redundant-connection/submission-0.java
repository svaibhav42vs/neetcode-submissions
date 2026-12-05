class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        List<List<Integer>> list = new ArrayList<>();
        for(int i=0;i<=n;i++){
            list.add(new ArrayList<>());
        }

        for(int[] edge:edges){
            int u = edge[0];
            int v = edge[1];

            boolean[] visited = new boolean[n+1];
            if(dfs(list,u,v,visited)){
                return edge;
            }

            list.get(u).add(v);
            list.get(v).add(u);
        }
        return new int[0];
    }

    private boolean dfs(List<List<Integer>> graph,int current,int target,boolean[] visited){

        if(current == target){
            return true;
        }

        visited[current] = true;

        for(int neighbour : graph.get(current)){
            if(!visited[neighbour]){
                if(dfs(graph,neighbour,target,visited)){
                    return true;
                }
            }
        }
        return false;
    }
}
