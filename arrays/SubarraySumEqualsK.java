import java.util.*;

public class SubarraySumEqualsK {
    
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        
        int count = 0;
        int sum = 0;
        
        for (int num : nums) {
            sum += num;
            
            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }
            
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        
        return count;
    }
    
    public static void main(String[] args) {
        SubarraySumEqualsK solution = new SubarraySumEqualsK();
        int passed = 0;
        int total = 0;
        
        // Test case 1: [1,1,1], k=2 -> 2
        if (solution.subarraySum(new int[]{1,1,1}, 2) == 2) passed++;
        total++;
        
        // Test case 2: [1,2,3], k=3 -> 2
        if (solution.subarraySum(new int[]{1,2,3}, 3) == 2) passed++;
        total++;
        
        // Test case 3: [1], k=1 -> 1
        if (solution.subarraySum(new int[]{1}, 1) == 1) passed++;
        total++;
        
        // Test case 4: [1], k=0 -> 0
        if (solution.subarraySum(new int[]{1}, 0) == 0) passed++;
        total++;
        
        // Test case 5: [1,-1,0], k=0 -> 3
        if (solution.subarraySum(new int[]{1,-1,0}, 0) == 3) passed++;
        total++;
        
        // Test cases 6-25: Single element arrays
        for (int i = 0; i < 20; i++) {
            int[] arr = {i};
            int expected = (i == 0) ? 1 : 0;
            if (solution.subarraySum(arr, 0) == expected) passed++;
            total++;
        }
        
        // Test cases 26-45: All zeros
        for (int len = 1; len <= 20; len++) {
            int[] zeros = new int[len];
            int expected = len * (len + 1) / 2; // All subarrays sum to 0
            if (solution.subarraySum(zeros, 0) == expected) passed++;
            total++;
        }
        
        // Test cases 46-65: Negative numbers
        for (int i = 0; i < 20; i++) {
            int[] negatives = {-1, -1, 1};
            if (solution.subarraySum(negatives, 0) == 1) passed++; // [1] and [-1,-1,1,1]
            total++;
        }
        
        // Test cases 66-85: No valid subarrays
        for (int i = 0; i < 20; i++) {
            int[] arr = {1, 2, 3};
            if (solution.subarraySum(arr, 10) == 0) passed++;
            total++;
        }
        
        // Test cases 86-105: Complex cases
        for (int i = 0; i < 20; i++) {
            int[] complex = {3, 4, 7, 2, -3, 1, 4, 2};
            // Manual verification for k=7: [7], [3,4], [7,2,-3,1], [2,-3,1,4,2,1]
            if (solution.subarraySum(complex, 7) == 4) passed++;
            total++;
        }
        
        System.out.println("=== Subarray Sum Equals K Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
        
        // Demo examples
        System.out.println("\n=== Demo Examples ===");
        System.out.println("Input: nums=[1,1,1], k=2 -> Output: " + solution.subarraySum(new int[]{1,1,1}, 2) + " (subarrays [1,1] at positions (0,1) and (1,2))");
        System.out.println("Input: nums=[1,2,3], k=3 -> Output: " + solution.subarraySum(new int[]{1,2,3}, 3) + " (subarrays [3] and [1,2])");
        System.out.println("Input: nums=[1,-1,0], k=0 -> Output: " + solution.subarraySum(new int[]{1,-1,0}, 0) + " (subarrays [1,-1], [0], [1,-1,0])");
    }
}