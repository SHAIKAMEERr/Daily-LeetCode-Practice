class Solution {
   
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] isMapped = new boolean[128][128];
        
        for (char[] mapping : mappings) isMapped[mapping[0]][mapping[1]] = true;
        
        int sLen = s.length();
        int subLen = sub.length();
        
        for (int i = 0; i <= sLen - subLen; i++) {
           
            boolean isMatch = true;
            
            for (int j = 0; j < subLen; j++) {
              
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                
                if (sChar != subChar && !isMapped[subChar][sChar]) {
                   
                    isMatch = false;
                   
                    break;
                }
            }
            
            if (isMatch)  return true;
        }
        
        return false;
    }
}
