class Solution {
    private static final int[][] DIRS = {{-1,0,},{1,0},{0,-1},{0,1}};
    public int numIslands(char[][] grid) {
        int count = 0;
        for(int r = 0;r<grid.length;r++){
            for(int c = 0;c<grid[0].length;c++){
                if(grid[r][c] == '1'){
                    count++;
                    sink(grid,r,c);
                }
            }
        }
        return count;
    }

    private void sink(char[][] grid,int r,int c){
        if(r<0 || r>=grid.length || c<0 || c>= grid[0].length) return;
        if(grid[r][c] != '1') return;
        grid[r][c] = 0;
        for(int[] d : DIRS){
            sink(grid,r+d[0],c+d[1]);
        }
    }
}