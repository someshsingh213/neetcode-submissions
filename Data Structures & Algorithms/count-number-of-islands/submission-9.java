class Solution {
    boolean [][] visited;
    int res;
    char[][] grid;
    public int numIslands(char[][] grid) {
        visited = new boolean[grid.length][grid[0].length];
        this.grid = grid;
        this.res = 0;
        for(int i = 0; i<grid.length; i++){
            for(int j = 0; j<grid[i].length; j++){
                if(grid[i][j] == '1' && visited[i][j] == false) {
                    dfs(i, j);
                    res++;
                }
            }
        }

        return res;
    }

        void dfs(int i, int j){
            //mark it visited
            visited[i][j] = true;
            //top
            if(i-1 >= 0 && visited[i-1][j] == false && grid[i-1][j] == '1'){
                dfs(i-1, j);
            }
            //bottom
            if(i+1 <= grid.length - 1 && visited[i+1][j] == false && grid[i+1][j] == '1'){
                dfs(i+1, j);
            }
            //left
            if(j-1>=0 && visited[i][j-1] == false && grid[i][j-1] == '1') {
                dfs(i, j-1);
            }
            //right
            if(j+1<=grid[i].length-1 && visited[i][j+1] == false && grid[i][j+1] == '1') {
                dfs(i, j+1);
            }
            
        }
    }

