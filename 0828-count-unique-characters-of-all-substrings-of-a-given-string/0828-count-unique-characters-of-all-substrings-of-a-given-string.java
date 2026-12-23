import java.util.Arrays;

class Solution {
   
    public int uniqueLetterString(String s) {
   
        int n = s.length();

        int[][] lastSeen = new int[26][2];

        for (int[] row : lastSeen) Arrays.fill(row, -1);

        int total = 0;

        for (int i = 0; i < n; i++) {
           
            int charIdx = s.charAt(i) - 'A';
            
            if (lastSeen[charIdx][1] != -1) {
              
                int prev = lastSeen[charIdx][0];
                int curr = lastSeen[charIdx][1];
              
                total += (curr - prev) * (i - curr);
            }

            lastSeen[charIdx][0] = lastSeen[charIdx][1];
            lastSeen[charIdx][1] = i;
        }

        for (int c = 0; c < 26; c++) {
           
            if (lastSeen[c][1] != -1) {
           
                int prev = lastSeen[c][0];
                int curr = lastSeen[c][1];
           
                total += (curr - prev) * (n - curr);
            }
        }

        return total;
    }
}