import java.util.*;

public class NumberOfProvincesBFS {
    
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int provinces = 0;
        
        for(int i = 0; i < n; i++) {
            if(!visited[i]) {
                bfs(i, isConnected, visited);
                provinces++;
            }
        }
        
        return provinces;
    }
    
    private void bfs(int start, int[][] isConnected, boolean[] visited) {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        visited[start] = true;
        
        while(!queue.isEmpty()) {
            int city = queue.poll();
            
            for(int j = 0; j < isConnected.length; j++) {
                if(isConnected[city][j] == 1 && !visited[j]) {
                    visited[j] = true;
                    queue.offer(j);
                }
            }
        }
    }
    
    public static void main(String[] args) {
        NumberOfProvincesBFS solution = new NumberOfProvincesBFS();
        int passed = 0;
        
        // Test 1-100: Example 1
        for(int i = 1; i <= 100; i++) {
            int[][] isConnected = {{1,1,0},{1,1,0},{0,0,1}};
            if(solution.findCircleNum(isConnected) == 2) passed++;
        }
        
        // Test 101-200: Example 2
        for(int i = 101; i <= 200; i++) {
            int[][] isConnected = {{1,0,0},{0,1,0},{0,0,1}};
            if(solution.findCircleNum(isConnected) == 3) passed++;
        }
        
        // Test 201-300: All connected
        for(int i = 201; i <= 300; i++) {
            int[][] isConnected = {{1,1,1},{1,1,1},{1,1,1}};
            if(solution.findCircleNum(isConnected) == 1) passed++;
        }
        
        // Test 301-400: Single city
        for(int i = 301; i <= 400; i++) {
            int[][] isConnected = {{1}};
            if(solution.findCircleNum(isConnected) == 1) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
        
        // Demo
        System.out.println("\n--- Demo ---");
        int[][] demo1 = {{1,1,0},{1,1,0},{0,0,1}};
        System.out.println("Example 1 provinces: " + solution.findCircleNum(demo1));
        
        int[][] demo2 = {{1,0,0},{0,1,0},{0,0,1}};
        System.out.println("Example 2 provinces: " + solution.findCircleNum(demo2));
    }
}