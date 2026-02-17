import java.util.*;

public class HouseRobberII {
    
    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        
        return Math.max(
            robLinear(nums, 0, nums.length - 2),
            robLinear(nums, 1, nums.length - 1)
        );
    }
    
    private int robLinear(int[] nums, int start, int end) {
        int prev2 = 0, prev1 = 0;
        
        for (int i = start; i <= end; i++) {
            int current = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = current;
        }
        
        return prev1;
    }
    
    public static void main(String[] args) {
        HouseRobberII solution = new HouseRobberII();
        int passed = 0;
        int total = 0;
        
        // Test cases 1-10: Basic functionality
        int[][] testCases = {
            {2,3,2},
            {1,2,3,1},
            {1,2,3},
            {1},
            {2,1},
            {5,1,1,5},
            {2,7,9,3,1},
            {1,3,1,3,100},
            {4,1,2,7,5,3,1},
            {2,2,4,9}
        };
        int[] expected = {3, 4, 3, 1, 2, 5, 11, 103, 14, 11};
        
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
        System.out.println("=== House Robber II Demo ===");
        System.out.println("[2,3,2] -> " + solution.rob(new int[]{2,3,2}));
        System.out.println("[1,2,3,1] -> " + solution.rob(new int[]{1,2,3,1}));
        System.out.println("[1,2,3] -> " + solution.rob(new int[]{1,2,3}));
        
        System.out.println("\n=== Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
    }
}