class Solution {
    int maxArea;
    int [][] grid;
    boolean [][] visited;
    public int maxAreaOfIsland(int[][] grid) {
        maxArea = 0;
        this.grid = grid;
        visited = new boolean[grid.length][grid[0].length];
        for(int i = 0; i<grid.length; i++){
            for(int j = 0; j<grid[i].length; j++){
                if(grid[i][j] == 1 && visited[i][j] == false){
                    maxArea = Math.max(maxArea,dfs(i, j));
                }
            }
        }
        return maxArea;
    }

    int dfs(int i, int j){
        if(i >= grid.length || j >= grid[0].length) {
            return 0;
        } 

        int area = 1;
        visited[i][j] = true;
        //top
        if(i-1>=0 && !visited[i-1][j] && grid[i-1][j]==1){
            area = area + dfs(i-1, j);
        }
        //bottom
        if(i+1 < grid.length && !visited[i+1][j] && grid[i+1][j] == 1){
            area = area + dfs(i+1, j);
        }
        //left
        if(j -1>=0 && !visited[i][j-1] && grid[i][j-1]==1){
            area = area + dfs(i, j-1);
        }
        //right
        if(j+1< grid[0].length && !visited[i][j+1] && grid[i][j+1] ==1){
            area = area+dfs(i, j+1);
        }

        return area;

    }
}
