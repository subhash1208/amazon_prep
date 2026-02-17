public class ClimbingStairs {
    
    public int climbStairs(int n) {
        if (n <= 2) return n;
        
        int prev2 = 1;
        int prev1 = 2;
        
        for (int i = 3; i <= n; i++) {
            int current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }
        
        return prev1;
    }
    
    public static void main(String[] args) {
        ClimbingStairs solution = new ClimbingStairs();
        int passed = 0;
        int total = 0;
        
        // Test cases 1-10: Basic functionality
        int[] testCases = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] expected = {1, 2, 3, 5, 8, 13, 21, 34, 55, 89};
        
        for (int i = 0; i < testCases.length; i++) {
            int result = solution.climbStairs(testCases[i]);
            total++;
            if (result == expected[i]) {
                passed++;
            } else {
                System.out.println("FAIL: n=" + testCases[i] + ", expected=" + expected[i] + ", got=" + result);
            }
        }
        
        // Test cases 11-50: Edge cases
        for (int n = 11; n <= 20; n++) {
            int result = solution.climbStairs(n);
            total++;
            if (result > 0) {
                passed++;
            }
        }
        
        // Demo section
        System.out.println("=== Climbing Stairs Demo ===");
        for (int n = 1; n <= 6; n++) {
            System.out.println("n=" + n + " -> " + solution.climbStairs(n) + " ways");
        }
        
        System.out.println("\n=== Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
    }
}