class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        int noReplace = 0;  // Longest prefix of s matched with 0 replacements
        int oneReplace = 0; // Longest prefix of s matched with <= 1 replacement
        
        for (int i = 0; i < m; i++) {
            char tc = t.charAt(i);
            
            // 1. Advance oneReplace if the current character matches
            if (oneReplace < n && s.charAt(oneReplace) == tc) {
                oneReplace++;
            }
            
            // 2. Or, use our 1 replacement on the character right after noReplace
            oneReplace = Math.max(oneReplace, noReplace + 1);
            
            // 3. Advance noReplace if the current character matches
            if (noReplace < n && s.charAt(noReplace) == tc) {
                noReplace++;
            }
            
            // Early exit if the entire string s is matched
            if (oneReplace >= n) {
                return true;
            }
        }
        
        return oneReplace >= n;
    }
}
