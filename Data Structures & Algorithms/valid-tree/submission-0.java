class Solution {
    public boolean validTree(int n, int[][] edges) {

if (edges.length != n - 1) {
            return false;
        }
        List<List<Integer>> list = new ArrayList<>();



for (int i = 0; i < n; i++) {
            list.add(new ArrayList<>());
        }
        for(int [] edge: edges){
            int u = edge[0];
            int v = edge[1];
            list.get(u).add(v);
            list.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        dfs(0,list,visited);

        for (boolean v : visited) {
            if (!v) {
                return false;
            }
        }

        return true;

    }

    private void dfs(int node,List<List<Integer>> graph,boolean[] visited){
        visited[node] = true;

        for(int neighbour : graph.get(node)){
            if(!visited[neighbour]){
                dfs(neighbour,graph,visited);
            }
        }
    }
}
