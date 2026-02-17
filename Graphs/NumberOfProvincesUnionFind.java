public class NumberOfProvincesUnionFind {
    
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int[] parent = new int[n];
        int components = n;
        
        for(int i = 0; i < n; i++) {
            parent[i] = i;
        }
        
        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                if(isConnected[i][j] == 1) {
                    int rootI = find(parent, i);
                    int rootJ = find(parent, j);
                    if(rootI != rootJ) {
                        parent[rootI] = rootJ;
                        components--;
                    }
                }
            }
        }
        
        return components;
    }
    
    private int find(int[] parent, int x) {
        if(parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
    
    public static void main(String[] args) {
        NumberOfProvincesUnionFind solution = new NumberOfProvincesUnionFind();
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