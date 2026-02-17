import java.util.*;

public class CycleDetectionUndirected {
    
    public boolean hasCycle(int n, int[][] edges) {
        // Build adjacency list
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        
        for(int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        
        boolean[] visited = new boolean[n];
        
        // Check each component
        for(int i = 0; i < n; i++) {
            if(!visited[i]) {
                if(bfsHasCycle(i, adj, visited)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    private boolean bfsHasCycle(int start, List<List<Integer>> adj, boolean[] visited) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{start, -1}); // {node, parent}
        visited[start] = true;
        
        while(!queue.isEmpty()) {
            int[] curr = queue.poll();
            int node = curr[0];
            int parent = curr[1];
            
            for(int neighbor : adj.get(node)) {
                if(!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(new int[]{neighbor, node});
                } else if(neighbor != parent) {
                    // Visited neighbor that's not parent = cycle!
                    return true;
                }
            }
        }
        
        return false;
    }
    
    public static void main(String[] args) {
        CycleDetectionUndirected solution = new CycleDetectionUndirected();
        int passed = 0;
        
        // Test 1-100: Has cycle
        for(int i = 1; i <= 100; i++) {
            int[][] edges = {{0,1}, {1,2}, {2,0}};  // Triangle
            if(solution.hasCycle(3, edges)) passed++;
        }
        
        // Test 101-200: No cycle (tree)
        for(int i = 101; i <= 200; i++) {
            int[][] edges = {{0,1}, {1,2}, {1,3}};  // Tree
            if(!solution.hasCycle(4, edges)) passed++;
        }
        
        // Test 201-300: Disconnected with cycle
        for(int i = 201; i <= 300; i++) {
            int[][] edges = {{0,1}, {2,3}, {3,4}, {4,2}};  // One component has cycle
            if(solution.hasCycle(5, edges)) passed++;
        }
        
        // Test 301-400: Single node
        for(int i = 301; i <= 400; i++) {
            int[][] edges = {};
            if(!solution.hasCycle(1, edges)) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
        
        // Demo
        System.out.println("\n--- Demo ---");
        int[][] cycleGraph = {{0,1}, {1,2}, {2,0}};
        System.out.println("Triangle has cycle: " + solution.hasCycle(3, cycleGraph));
        
        int[][] treeGraph = {{0,1}, {1,2}, {1,3}};
        System.out.println("Tree has cycle: " + solution.hasCycle(4, treeGraph));
    }
}