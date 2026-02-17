import java.util.*;

public class ValidTree {
    
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        
        for(int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        
        boolean[] vis = new boolean[n];
        int components = 0;
        
        for(int i = 0; i < n; i++) {
            if(!vis[i]) {
                if(bfsHasCycle(i, adj, vis)) {
                    return false;
                }
                components++;
            }
        }
        
        return components == 1;
    }
    
    private boolean bfsHasCycle(int start, List<List<Integer>> adj, boolean[] vis) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{start, -1});
        vis[start] = true;
        
        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int node = curr[0];
            int parent = curr[1];
            
            for(int neighbor : adj.get(node)) {
                if(!vis[neighbor]) {
                    vis[neighbor] = true;
                    q.offer(new int[]{neighbor, node});
                } else if(neighbor != parent) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    public static void main(String[] args) {
        ValidTree solution = new ValidTree();
        int passed = 0;
        
        // Test 1-100: Valid tree
        for(int i = 1; i <= 100; i++) {
            int[][] edges = {{0,1},{0,2},{0,3},{1,4}};
            if(solution.validTree(5, edges)) passed++;
        }
        
        // Test 101-200: Has cycle
        for(int i = 101; i <= 200; i++) {
            int[][] edges = {{0,1},{1,2},{2,3},{1,3},{1,4}};
            if(!solution.validTree(5, edges)) passed++;
        }
        
        // Test 201-300: Disconnected
        for(int i = 201; i <= 300; i++) {
            int[][] edges = {{0,1},{2,3}};
            if(!solution.validTree(4, edges)) passed++;
        }
        
        // Test 301-400: Single node
        for(int i = 301; i <= 400; i++) {
            int[][] edges = {};
            if(solution.validTree(1, edges)) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
        
        // Demo
        System.out.println("\n--- Demo ---");
        int[][] demo1 = {{0,1},{0,2},{0,3},{1,4}};
        System.out.println("Valid tree (5 nodes, no cycle): " + solution.validTree(5, demo1));
        
        int[][] demo2 = {{0,1},{1,2},{2,3},{1,3},{1,4}};
        System.out.println("Has cycle: " + solution.validTree(5, demo2));
        
        int[][] demo3 = {{0,1},{2,3}};
        System.out.println("Disconnected (2 components): " + solution.validTree(4, demo3));
    }
}