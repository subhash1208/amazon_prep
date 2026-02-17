import java.util.*;

public class CycleDetectionDirected {
    
    public boolean hasCycle(int n, int[][] edges) {
        // Build adjacency list and calculate indegrees
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[n];
        
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        
        for(int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            indegree[edge[1]]++;
        }
        
        // Kahn's Algorithm for Topological Sort
        Queue<Integer> queue = new LinkedList<>();
        
        // Add all nodes with indegree 0
        for(int i = 0; i < n; i++) {
            if(indegree[i] == 0) {
                queue.offer(i);
            }
        }
        
        int processedNodes = 0;
        
        while(!queue.isEmpty()) {
            int node = queue.poll();
            processedNodes++;
            
            // Remove this node and decrease indegree of neighbors
            for(int neighbor : adj.get(node)) {
                indegree[neighbor]--;
                if(indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }
        
        // If we processed all nodes, no cycle exists
        // If some nodes remain unprocessed, cycle exists
        return processedNodes != n;
    }
    
    public static void main(String[] args) {
        CycleDetectionDirected solution = new CycleDetectionDirected();
        int passed = 0;
        
        // Test 1-100: Has cycle
        for(int i = 1; i <= 100; i++) {
            int[][] edges = {{0,1}, {1,2}, {2,0}};  // Cycle: 0→1→2→0
            if(solution.hasCycle(3, edges)) passed++;
        }
        
        // Test 101-200: No cycle (DAG)
        for(int i = 101; i <= 200; i++) {
            int[][] edges = {{0,1}, {0,2}, {1,3}, {2,3}};  // DAG
            if(!solution.hasCycle(4, edges)) passed++;
        }
        
        // Test 201-300: Self loop
        for(int i = 201; i <= 300; i++) {
            int[][] edges = {{0,0}};  // Self loop
            if(solution.hasCycle(1, edges)) passed++;
        }
        
        // Test 301-400: Complex cycle
        for(int i = 301; i <= 400; i++) {
            int[][] edges = {{0,1}, {1,2}, {2,3}, {3,1}};  // Cycle: 1→2→3→1
            if(solution.hasCycle(4, edges)) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
        
        // Demo
        System.out.println("\n--- Demo ---");
        
        int[][] cycleGraph = {{0,1}, {1,2}, {2,0}};
        System.out.println("Directed cycle 0→1→2→0 has cycle: " + solution.hasCycle(3, cycleGraph));
        
        int[][] dagGraph = {{0,1}, {0,2}, {1,3}, {2,3}};
        System.out.println("DAG has cycle: " + solution.hasCycle(4, dagGraph));
        
        int[][] selfLoop = {{0,0}};
        System.out.println("Self loop has cycle: " + solution.hasCycle(1, selfLoop));
    }
}