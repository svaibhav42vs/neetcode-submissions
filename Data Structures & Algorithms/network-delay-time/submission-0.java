class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
       Map<Integer,List<int[]>> graph = new HashMap<>();

        for(int[] edge:times){
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            graph.computeIfAbsent(
                u,key -> new ArrayList<>())
                .add(new int[]{v,wt});
            
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[0],b[0])
        );

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            list.add(Integer.MAX_VALUE);
        }

        list.set(k,0);

        pq.offer(new int[]{0,k});

        while(!pq.isEmpty()){
            int d = pq.peek()[0];
            int u = pq.peek()[1];

            pq.poll();

            if(d > list.get(u)){
                continue;
            }


            for(int[] x :graph.getOrDefault(
                u,Collections.emptyList())){
                    int v = x[0];
                    int wt = x[1];

                    int newdist = d+wt;

                    if(newdist < list.get(v)){
                        list.set(v,newdist);

                        pq.offer(new int[]{newdist,v});
                    }
                }
        }

        int ans =0;
        for(int i=1;i<=n;i++){
            if(list.get(i) == Integer.MAX_VALUE){
                return -1;
            }

            ans = Math.max(ans,list.get(i));
        }

        return ans;


    }
}
