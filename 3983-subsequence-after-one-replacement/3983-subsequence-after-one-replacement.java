class Solution {
  
    public boolean canMakeSubsequence(String s, String t) {
  
        int n = s.length();
        int m = t.length();
        
        if (n > m) return false;
        
        int noReplace = 0;  
        int oneReplace = 0; 
        
        for (int i = 0; i < m; i++) {
            
            char tc = t.charAt(i);
            
            if (oneReplace < n && s.charAt(oneReplace) == tc) oneReplace++;            

            oneReplace = Math.max(oneReplace, noReplace + 1);
            
            if (noReplace < n && s.charAt(noReplace) == tc) noReplace++;
            
            if (oneReplace >= n) return true;
        }
        
        return oneReplace >= n;
    }
}