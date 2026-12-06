class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        Map<Integer,List<int[]>> graph = new HashMap<>();

        for(int i=0;i<n;i++){
            graph.put(i,new ArrayList<>());

            for(int j=0;j<n;j++){
                if(i == j){
                    continue;
                }

                int wt = 
                Math.abs(points[i][0]-points[j][0]) +
                Math.abs(points[i][1]-points[j][1]);

                graph.get(i).add(new int[]{j,wt});
            }
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[1],b[1])
        );

        boolean[] visited = new boolean[n];

        pq.offer(new int[]{0,0});

        int totalCost =0;
        int count=0;

        while(!pq.isEmpty() && count< n){

            int[] curr = pq.poll();
            int node = curr[0];
            int wt = curr[1];

            if(visited[node]){
                continue;
            }

            visited[node] = true;
            totalCost+=wt;
            count++;

            for(int[] neighbour : graph.get(node)){
                int nextNode = neighbour[0];
                int nextWt = neighbour[1];

                if(!visited[nextNode]){
                    pq.offer(new int[]{nextNode,nextWt});
                }
            }



        }

        return totalCost;
    }
}
