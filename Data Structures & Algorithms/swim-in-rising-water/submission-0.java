class Solution {
    int n;
    boolean[][] visited;
    public int swimInWater(int[][] grid) {
        n = grid.length;
        visited = new boolean[n][n];

        int minT = grid[0][0], maxT = grid[0][0];

        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                minT = Integer.min(minT, grid[i][j]);
                maxT = Integer.max(maxT, grid[i][j]);
            }
        }

        for(int t = minT; t<maxT; t++) {
            if(dfs(grid, 0, 0, t)) {
                return t;
            }

            for(int i=0; i<n; i++)
                Arrays.fill(visited[i], false);
        }

        return maxT;
    }

    boolean dfs(int[][] grid, int i, int j, int t) {

        if(i<0 || j<0 || i>=n || j>=n || visited[i][j] || t<grid[i][j])
            return false;

        if(i==n-1 && j==n-1)
            return true;
        
        visited[i][j] = true;

        return dfs(grid, i+1, j, t) || dfs(grid, i, j+1, t) || dfs(grid, i-1, j, t) || dfs(grid, i, j-1, t);
    }
}
