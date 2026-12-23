import java.util.Arrays;

class Solution {
   
    public long appealSum(String s) {
   
        long totalAppeal = 0;
        long currentSubstringsAppeal = 0;
   
        int[] lastSeen = new int[26];
   
        Arrays.fill(lastSeen, -1);

        for (int i = 0; i < s.length(); i++) {
   
            int charIndex = s.charAt(i) - 'a';
            
            currentSubstringsAppeal += i - lastSeen[charIndex];
            
            totalAppeal += currentSubstringsAppeal;
            
            lastSeen[charIndex] = i;
        }

        return totalAppeal;
    }
}