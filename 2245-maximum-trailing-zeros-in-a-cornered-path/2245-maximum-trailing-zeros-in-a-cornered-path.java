class Solution {
    
    public int maxTrailingZeros(int[][] grid) {
    
        int m = grid.length;
        int n = grid[0].length;
        
        int[][] row2 = new int[m][n + 1];
        int[][] row5 = new int[m][n + 1];
        int[][] col2 = new int[m + 1][n];
        int[][] col5 = new int[m + 1][n];
        
        for (int i = 0; i < m; i++) {
           
            for (int j = 0; j < n; j++) {
           
                int c2 = countFactor(grid[i][j], 2);
                int c5 = countFactor(grid[i][j], 5);
                
                row2[i][j + 1] = row2[i][j] + c2;
                row5[i][j + 1] = row5[i][j] + c5;
           
                col2[i + 1][j] = col2[i][j] + c2;
                col5[i + 1][j] = col5[i][j] + c5;
            }
        }
        
        int maxZeros = 0;
        
        for (int i = 0; i < m; i++) {
           
            for (int j = 0; j < n; j++) {

                int up2 = col2[i][j];
                int up5 = col5[i][j];
              
                int down2 = col2[m][j] - col2[i + 1][j];
                int down5 = col5[m][j] - col5[i + 1][j];
                
                int left2 = row2[i][j + 1];
                int left5 = row5[i][j + 1];
              
                int right2 = row2[i][n] - row2[i][j];
                int right5 = row5[i][n] - row5[i][j];
                
                maxZeros = Math.max(maxZeros, Math.min(up2 + left2, up5 + left5));
                maxZeros = Math.max(maxZeros, Math.min(up2 + right2, up5 + right5));
                maxZeros = Math.max(maxZeros, Math.min(down2 + left2, down5 + left5));
                maxZeros = Math.max(maxZeros, Math.min(down2 + right2, down5 + right5));
            }
        }
        
        return maxZeros;
    }
    
    private int countFactor(int num, int factor) {
       
        int count = 0;
       
        while (num % factor == 0) {
       
            count++;
       
            num /= factor;
        }
       
        return count;
    }
}