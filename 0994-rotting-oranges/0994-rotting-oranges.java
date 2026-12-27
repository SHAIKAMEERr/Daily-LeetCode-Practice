import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
  
    public int orangesRotting(int[][] grid) {
  
        if (grid == null || grid.length == 0) return -1;
        
        int rows = grid.length;
        int cols = grid[0].length;
  
        Queue<int[]> queue = new ArrayDeque<>();
  
        int freshCount = 0;

        for (int r = 0; r < rows; r++) {

            for (int c = 0; c < cols; c++) {

                if (grid[r][c] == 2) queue.offer(new int[]{r, c});
               
                else if (grid[r][c] == 1) freshCount++;
            }
        }

        if (freshCount == 0) return 0;

        int minutes = 0;
       
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!queue.isEmpty() && freshCount > 0) {

            int size = queue.size();

            minutes++;

            for (int i = 0; i < size; i++) {
             
                int[] current = queue.poll();

                for (int[] dir : directions) {
             
                    int newRow = current[0] + dir[0];
                    int newCol = current[1] + dir[1];

                    if (newRow >= 0 && newRow < rows && 

                        newCol >= 0 && newCol < cols && 
                        grid[newRow][newCol] == 1) {
                        
                        grid[newRow][newCol] = 2;
                        freshCount--;

                        queue.offer(new int[]{newRow, newCol});
                    }
                }
            }
        }

        return freshCount == 0 ? minutes : -1;
    }
}
