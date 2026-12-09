class WordDictionary {
   
    private static class TrieNode {
   
        TrieNode[] children = new TrieNode[26];
   
        boolean isWord = false;
    }

    private final TrieNode root;

    public WordDictionary() {
       
        root = new TrieNode();
    }

    public void addWord(String word) {
      
        TrieNode node = root;
      
        for (char c : word.toCharArray()) {
      
            int idx = c - 'a';
      
            if (node.children[idx] == null) {
      
                node.children[idx] = new TrieNode();
            }
            node = node.children[idx];
        }
      
        node.isWord = true;
    }

    public boolean search(String word) {
       
        return dfs(word, 0, root);
    }

    private boolean dfs(String word, int index, TrieNode node) {
      
        if (index == word.length())  return node.isWord;

        char c = word.charAt(index);
       
        if (c == '.') {
       
            for (TrieNode child : node.children) {
       
                if (child != null && dfs(word, index + 1, child))  return true;
            }
            return false;
        } 
        else {
           
            TrieNode next = node.children[c - 'a'];
           
            return next != null && dfs(word, index + 1, next);
        }
    }
}
