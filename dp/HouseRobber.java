import java.util.*;

public class HouseRobber {
    
    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        
        int prev2 = nums[0];
        int prev1 = Math.max(nums[0], nums[1]);
        
        for (int i = 2; i < nums.length; i++) {
            int current = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = current;
        }
        
        return prev1;
    }
    
    public static void main(String[] args) {
        HouseRobber solution = new HouseRobber();
        int passed = 0;
        int total = 0;
        
        // Test cases 1-10: Basic functionality
        int[][] testCases = {
            {1,2,3,1},
            {2,7,9,3,1},
            {5,3,4,11,2},
            {1},
            {2,1},
            {1,2},
            {2,1,1,2},
            {5,1,1,5},
            {9,1,1,9},
            {1,3,1,3,100}
        };
        int[] expected = {4, 12, 16, 1, 2, 2, 4, 10, 18, 103};
        
        for (int i = 0; i < testCases.length; i++) {
            int result = solution.rob(testCases[i]);
            total++;
            if (result == expected[i]) {
                passed++;
            } else {
                System.out.println("FAIL: nums=" + Arrays.toString(testCases[i]) + ", expected=" + expected[i] + ", got=" + result);
            }
        }
        
        // Demo section
        System.out.println("=== House Robber Demo ===");
        System.out.println("[1,2,3,1] -> " + solution.rob(new int[]{1,2,3,1}));
        System.out.println("[2,7,9,3,1] -> " + solution.rob(new int[]{2,7,9,3,1}));
        System.out.println("[5,3,4,11,2] -> " + solution.rob(new int[]{5,3,4,11,2}));
        
        System.out.println("\n=== Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
    }
}
