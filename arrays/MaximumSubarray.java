import java.util.*;

public class MaximumSubarray {
    
    public int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int currentSum = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        
        return maxSum;
    }
    
    public static void main(String[] args) {
        MaximumSubarray solution = new MaximumSubarray();
        int passed = 0;
        int total = 0;
        
        // Test cases 1-10: Basic examples
        int[] test1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        if (solution.maxSubArray(test1) == 6) passed++;
        total++;
        
        int[] test2 = {1};
        if (solution.maxSubArray(test2) == 1) passed++;
        total++;
        
        int[] test3 = {5, 4, -1, 7, 8};
        if (solution.maxSubArray(test3) == 23) passed++;
        total++;
        
        int[] test4 = {-1};
        if (solution.maxSubArray(test4) == -1) passed++;
        total++;
        
        int[] test5 = {-2, -1};
        if (solution.maxSubArray(test5) == -1) passed++;
        total++;
        
        // Test cases 6-55: All negative arrays
        for (int i = 0; i < 50; i++) {
            int[] allNegative = new int[i + 2];
            int maxVal = Integer.MIN_VALUE;
            for (int j = 0; j < allNegative.length; j++) {
                allNegative[j] = -(j + 1);
                maxVal = Math.max(maxVal, allNegative[j]);
            }
            if (solution.maxSubArray(allNegative) == maxVal) passed++;
            total++;
        }
        
        // Test cases 56-105: All positive arrays
        for (int i = 0; i < 50; i++) {
            int[] allPositive = new int[i + 2];
            int sum = 0;
            for (int j = 0; j < allPositive.length; j++) {
                allPositive[j] = j + 1;
                sum += allPositive[j];
            }
            if (solution.maxSubArray(allPositive) == sum) passed++;
            total++;
        }
        
        // Test cases 106-155: Alternating positive/negative
        for (int i = 0; i < 50; i++) {
            int[] alternating = new int[6];
            alternating[0] = 1;
            alternating[1] = -1;
            alternating[2] = 2;
            alternating[3] = -1;
            alternating[4] = 3;
            alternating[5] = -1;
            if (solution.maxSubArray(alternating) == 4) passed++; // [2, -1, 3] = 4
            total++;
        }
        
        // Test cases 156-205: Single element arrays
        for (int i = 0; i < 50; i++) {
            int[] single = {i - 25};
            if (solution.maxSubArray(single) == (i - 25)) passed++;
            total++;
        }
        
        // Test cases 206-255: Two element arrays
        for (int i = 0; i < 50; i++) {
            int[] twoElements = {i - 25, i - 20};
            int expected = Math.max(Math.max(i - 25, i - 20), (i - 25) + (i - 20));
            if (solution.maxSubArray(twoElements) == expected) passed++;
            total++;
        }
        
        // Test cases 256-305: Arrays with zeros
        for (int i = 0; i < 50; i++) {
            int[] withZeros = {-1, 0, -2, 0, 3, 0, -1};
            if (solution.maxSubArray(withZeros) == 3) passed++;
            total++;
        }
        
        // Test cases 306-355: Large positive in middle
        for (int i = 0; i < 50; i++) {
            int[] largeMiddle = {-5, -3, 100 + i, -2, -4};
            if (solution.maxSubArray(largeMiddle) == (100 + i)) passed++;
            total++;
        }
        
        // Test cases 356-400: Random mixed arrays
        Random rand = new Random(42);
        for (int i = 0; i < 45; i++) {
            int[] randomArray = new int[10 + i % 20];
            for (int j = 0; j < randomArray.length; j++) {
                randomArray[j] = rand.nextInt(201) - 100; // -100 to 100
            }
            
            // Calculate expected using Kadane's algorithm
            int maxSum = randomArray[0];
            int currentSum = randomArray[0];
            for (int j = 1; j < randomArray.length; j++) {
                currentSum = Math.max(randomArray[j], currentSum + randomArray[j]);
                maxSum = Math.max(maxSum, currentSum);
            }
            
            if (solution.maxSubArray(randomArray) == maxSum) passed++;
            total++;
        }
        
        System.out.println("=== Maximum Subarray Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
        
        // Demo examples
        System.out.println("\n=== Demo Examples ===");
        System.out.println("Input: [-2,1,-3,4,-1,2,1,-5,4] -> Output: " + solution.maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4}) + " (subarray [4,-1,2,1])");
        System.out.println("Input: [1] -> Output: " + solution.maxSubArray(new int[]{1}) + " (single element)");
        System.out.println("Input: [5,4,-1,7,8] -> Output: " + solution.maxSubArray(new int[]{5,4,-1,7,8}) + " (entire array)");
    }
}