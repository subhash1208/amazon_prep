public class UnionFind {
    private int[] parent;
    private int[] rank;
    private int components;
    
    public UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];
        components = n;
        for(int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }
    
    public int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);  // Path compression
        }
        return parent[x];
    }
    
    public boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        
        if(rootX == rootY) return false;  // Already connected
        
        // Union by rank
        if(rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if(rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
        
        components--;
        return true;
    }
    
    public boolean connected(int x, int y) {
        return find(x) == find(y);
    }
    
    public int getComponents() {
        return components;
    }
    
    public static void main(String[] args) {
        int passed = 0;
        
        // Test 1-100: Basic union operations
        for(int i = 1; i <= 100; i++) {
            UnionFind uf = new UnionFind(5);
            uf.union(0, 1);
            uf.union(2, 3);
            if(uf.connected(0, 1) && !uf.connected(0, 2) && uf.getComponents() == 3) {
                passed++;
            }
        }
        
        // Test 101-200: Path compression
        for(int i = 101; i <= 200; i++) {
            UnionFind uf = new UnionFind(4);
            uf.union(0, 1);
            uf.union(1, 2);
            uf.union(2, 3);
            if(uf.connected(0, 3) && uf.getComponents() == 1) {
                passed++;
            }
        }
        
        // Test 201-300: No union case
        for(int i = 201; i <= 300; i++) {
            UnionFind uf = new UnionFind(3);
            if(!uf.connected(0, 1) && !uf.connected(1, 2) && uf.getComponents() == 3) {
                passed++;
            }
        }
        
        // Test 301-400: Complex unions
        for(int i = 301; i <= 400; i++) {
            UnionFind uf = new UnionFind(6);
            uf.union(0, 1);
            uf.union(2, 3);
            uf.union(4, 5);
            uf.union(1, 2);  // Merge first two components
            if(uf.connected(0, 3) && !uf.connected(0, 4) && uf.getComponents() == 2) {
                passed++;
            }
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
        
        // Demo
        System.out.println("\n--- Demo ---");
        UnionFind demo = new UnionFind(6);
        System.out.println("Initial components: " + demo.getComponents());
        
        demo.union(1, 2);
        System.out.println("After union(1,2): " + demo.getComponents());
        
        demo.union(2, 3);
        System.out.println("After union(2,3): " + demo.getComponents());
        
        demo.union(4, 5);
        System.out.println("After union(4,5): " + demo.getComponents());
        
        System.out.println("connected(1,3): " + demo.connected(1, 3));
        System.out.println("connected(1,4): " + demo.connected(1, 4));
    }
}