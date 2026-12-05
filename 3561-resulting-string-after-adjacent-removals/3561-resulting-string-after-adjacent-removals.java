class Solution {
   
    public String resultingString(String s) {
   
        StringBuilder sb = new StringBuilder();
        
        for (char c : s.toCharArray()) {
   
            if (sb.length() > 0 && isAdjacent(sb.charAt(sb.length() - 1), c))
   
                sb.deleteCharAt(sb.length() - 1);
            
            else sb.append(c);
        }
        
        return sb.toString();
    }
    
    private boolean isAdjacent(char a, char b) {
        
        int diff = Math.abs(a - b);
        
        return diff == 1 || diff == 25;
    }
}