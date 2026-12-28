class Solution {
    private static final int[][] DIRS = {{-1,0},{1,0},{0,-1},{0,1}};
    public int maxAreaOfIsland(int[][] grid) {
        int area = 0;
        for(int r = 0;r<grid.length;r++){
            for(int c = 0; c<grid[0].length;c++){
                if(grid[r][c] == 1){
                    area = Math.max(maxArea(grid,r,c),area);
                }
            }
        }
        return area;
    }
    private int maxArea(int[][] grid, int r, int c){
        if(r<0 || r>=grid.length || c<0 || c>= grid[0].length) return 0;
        if(grid[r][c] != 1) return 0;
        grid[r][c] = 0;
        int area = 1;
        for(int[] d : DIRS){
            area+= maxArea(grid,r+d[0],c+d[1]);
        }
        return area;
    }
}