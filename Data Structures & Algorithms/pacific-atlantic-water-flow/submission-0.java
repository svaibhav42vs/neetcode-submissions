class Solution {
    int n,m;
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
         n = heights.length;
         m = heights[0].length;

        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];

        for(int i=0;i<n;i++){
            dfs(heights,i,0,pacific);
        }

        for(int j=0;j<m;j++){
            dfs(heights,0,j,pacific);
        }

        for(int k=0;k<n;k++){
            dfs(heights,k,m-1,atlantic);
        }

        for(int l=0;l<m;l++){
            dfs(heights,n-1,l,atlantic);
        }

        List<List<Integer>> ans = new ArrayList<>();

        // Find common cells
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (pacific[i][j] && atlantic[i][j]) {
                    ans.add(Arrays.asList(i, j));
                }
            }
        }
        return ans;

    }

    private void dfs(int[][] heights,int r,int c,boolean[][] visited){
        if(visited[r][c]){
            return;
        }

        visited[r][c] = true;

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        for (int[] dir : directions) {

            int nr = r + dir[0];
            int nc = c + dir[1];

            if (nr >= 0 && nc >= 0 &&
                nr < n && nc < m &&
                !visited[nr][nc] &&
                heights[nr][nc] >= heights[r][c]) {

                dfs(heights, nr, nc, visited);
            }
        }
        
    }
}
