class Solution {
        private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int orangesRotting(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        int fresh = 0;

        for(int r = 0;r<rows;r++){
            for(int c = 0;c<cols;c++){
                if(grid[r][c] == 2) queue.offer(new int[]{r,c});
                else if(grid[r][c] ==1) fresh++;
            }
        }

        int mins = 0;
        while(!queue.isEmpty() && fresh > 0){
            int size = queue.size();
            for(int i =0;i<size;i++){
                int[] cell = queue.poll();
                int r = cell[0], c = cell[1];
                for(int[] d : DIRS){
                    int nr = r+d[0], nc = c+d[1];
                    if(nr>=0 && nr<rows && nc>=0 && nc<cols && grid[nr][nc] ==1){
                        grid[nr][nc] = 2;
                        fresh--;
                        queue.offer(new int[]{nr,nc});
                    }
                }
            }
            mins++;
        }
        
        return fresh == 0 ? mins : -1;
    }
}