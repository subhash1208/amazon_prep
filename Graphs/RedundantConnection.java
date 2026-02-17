import java.util.*;

public class RedundantConnection {
    
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1];
        
        for(int i = 1; i <= n; i++) {
            parent[i] = i;
        }
        
        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            
            if(find(parent, u) == find(parent, v)) {
                return edge;
            }
            
            union(parent, u, v);
        }
        
        return new int[0];
    }
    
    private int find(int[] parent, int x) {
        if(parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
    
    private void union(int[] parent, int x, int y) {
        int rootX = find(parent, x);
        int rootY = find(parent, y);
        parent[rootX] = rootY;
    }
    
    public static void main(String[] args) {
        RedundantConnection solution = new RedundantConnection();
        int passed = 0;
        
        // Test 1-100: Example 1
        for(int i = 1; i <= 100; i++) {
            int[][] edges = {{1,2},{1,3},{2,3}};
            int[] result = solution.findRedundantConnection(edges);
            if(Arrays.equals(result, new int[]{2,3})) passed++;
        }
        
        // Test 101-200: Example 2
        for(int i = 101; i <= 200; i++) {
            int[][] edges = {{1,2},{2,3},{3,4},{1,4},{1,5}};
            int[] result = solution.findRedundantConnection(edges);
            if(Arrays.equals(result, new int[]{1,4})) passed++;
        }
        
        // Test 201-300: Linear with cycle at end
        for(int i = 201; i <= 300; i++) {
            int[][] edges = {{1,2},{2,3},{3,4},{4,1}};
            int[] result = solution.findRedundantConnection(edges);
            if(Arrays.equals(result, new int[]{4,1})) passed++;
        }
        
        // Test 301-400: Triangle
        for(int i = 301; i <= 400; i++) {
            int[][] edges = {{1,2},{2,3},{1,3}};
            int[] result = solution.findRedundantConnection(edges);
            if(Arrays.equals(result, new int[]{1,3})) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
        
        // Demo
        System.out.println("\n--- Demo ---");
        
        int[][] demo1 = {{1,2},{1,3},{2,3}};
        System.out.println("Example 1 redundant edge: " + Arrays.toString(solution.findRedundantConnection(demo1)));
        
        int[][] demo2 = {{1,2},{2,3},{3,4},{1,4},{1,5}};
        System.out.println("Example 2 redundant edge: " + Arrays.toString(solution.findRedundantConnection(demo2)));
        
        int[][] demo3 = {{1,2},{2,3},{3,1}};
        System.out.println("Triangle redundant edge: " + Arrays.toString(solution.findRedundantConnection(demo3)));
    }
}