class Solution {
   
    private int[][] circles;
    private int xCorner, yCorner;
    private boolean[] visited;

    public boolean canReachCorner(int xCorner, int yCorner, int[][] circles) {
       
        int n = circles.length;
      
        this.circles = circles;
        this.xCorner = xCorner;
        this.yCorner = yCorner;
        this.visited = new boolean[n];

        for (int i = 0; i < n; i++) {
           
            long x = circles[i][0];
            long y = circles[i][1];
            long r = circles[i][2];

            if (inCircle(0, 0, x, y, r) || inCircle(xCorner, yCorner, x, y, r)) return false;

            if (!visited[i] && touchesLeftOrTop(x, y, r) && dfs(i)) return false;
        }
        return true;
    }

    private boolean dfs(int i) {
        
        long x1 = circles[i][0];
        long y1 = circles[i][1];
        long r1 = circles[i][2];

        if (touchesRightOrBottom(x1, y1, r1)) return true;

        visited[i] = true;

        for (int j = 0; j < circles.length; j++) {
           
            if (visited[j]) continue;

            long x2 = circles[j][0];
            long y2 = circles[j][1];
            long r2 = circles[j][2];

            long dx = x1 - x2;
            long dy = y1 - y2;
            long rSum = r1 + r2;
           
            if (dx * dx + dy * dy > rSum * rSum) continue;

            if (x1 * r2 + x2 * r1 < rSum * xCorner && y1 * r2 + y2 * r1 < rSum * yCorner) {
              
                if (dfs(j)) return true;
            }
        }
        return false;
    }

    private boolean inCircle(long px, long py, long cx, long cy, long r) {
      
        return (px - cx) * (px - cx) + (py - cy) * (py - cy) <= r * r;
    }

    private boolean touchesLeftOrTop(long cx, long cy, long r) {
      
        boolean touchesLeft = Math.abs(cx) <= r && cy >= 0 && cy <= yCorner;
        boolean touchesTop = Math.abs(cy - yCorner) <= r && cx >= 0 && cx <= xCorner;
      
        return touchesLeft || touchesTop;
    }

    private boolean touchesRightOrBottom(long cx, long cy, long r) {
      
        boolean touchesRight = Math.abs(cx - xCorner) <= r && cy >= 0 && cy <= yCorner;
        boolean touchesBottom = Math.abs(cy) <= r && cx >= 0 && cx <= xCorner;
      
        return touchesRight || touchesBottom;
    }
}
