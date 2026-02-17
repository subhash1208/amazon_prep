import java.util.*;

class courseScheduler {
    // Global sets to track state
    Set<Integer> visited = new HashSet<>();
    Set<Integer> path = new HashSet<>();
    
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // Clear global sets for each test
        visited.clear();
        path.clear();
        
        // 1. Build Adjacency List
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] pair : prerequisites) {
            adj.get(pair[1]).add(pair[0]); // Dependency: pair[1] -> pair[0]
        }
        
        // 2. Main Loop (Handle Disconnected Graphs)
        for (int i = 0; i < numCourses; i++) {
            // Optimization: If already checked, skip!
            if (visited.contains(i)) continue;
            
            // If DFS finds a cycle, return false immediately
            if (dfs(i, adj)) return false;
        }
        
        return true;
    }
    
    private boolean dfs(int course, List<List<Integer>> adj) {
        // Base Case 1: Cycle detected
        if (path.contains(course)) return true;
        
        // Base Case 2: Already verified safe
        if (visited.contains(course)) return false;
        
        // Add to current path (recursion stack)
        path.add(course);
        visited.add(course);
        
        for (int neighbor : adj.get(course)) {
            if (dfs(neighbor, adj)) return true;
        }
        
        // Backtracking: Remove from current path
        path.remove(course);
        
        return false;
    }
    
    public static void main(String[] args) {
        courseScheduler solution = new courseScheduler();
        
        // Test 1: Valid case
        int[][] test1 = {{1,0}};
        System.out.println("Test 1 - Valid: " + solution.canFinish(2, test1));
        
        // Test 2: Cycle case
        int[][] test2 = {{1,0},{0,1}};
        System.out.println("Test 2 - Cycle: " + solution.canFinish(2, test2));
    }
}
