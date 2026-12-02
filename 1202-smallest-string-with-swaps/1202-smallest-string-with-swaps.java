import java.util.*;

class Solution {
   
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
   
        int n = s.length();
   
        parent = new int[n];
        
        // 1. Initialize each index as its own parent
        for (int i = 0; i < n; i++) {
   
            parent[i] = i;
        }

        // 2. Union all connected index pairs
        for (List<Integer> pair : pairs) {
   
            union(pair.get(0), pair.get(1));
        }

        // 3. Group characters by their root parent using a Min-Heap
        Map<Integer, PriorityQueue<Character>> groups = new HashMap<>();
   
        for (int i = 0; i < n; i++) {
   
            int root = find(i);
   
            groups.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        // 4. Reconstruct the smallest string
        StringBuilder result = new StringBuilder();
   
        for (int i = 0; i < n; i++) {
   
            int root = find(i);
   
            result.append(groups.get(root).poll());
   
        }

        return result.toString();
    }

    // Find with path compression
    private int find(int x) {
   
        if (parent[x] != x) {
   
            parent[x] = find(parent[x]);
        }
   
        return parent[x];
    }

    // Union two sets
    private void union(int x, int y) {
   
        int rootX = find(x);
        int rootY = find(y);
   
        if (rootX != rootY) {
   
            parent[rootX] = rootY;
        }
    }
}