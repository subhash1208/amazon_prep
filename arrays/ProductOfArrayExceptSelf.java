import java.util.*;

public class ProductOfArrayExceptSelf {
    
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        
        // Left pass: store prefix products
        result[0] = 1;
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }
        
        // Right pass: multiply by suffix products
        int rightProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * rightProduct;
            rightProduct = rightProduct * nums[i];
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        ProductOfArrayExceptSelf solution = new ProductOfArrayExceptSelf();
        int passed = 0;
        int total = 0;
        
        // Test case 1: Basic example
        int[] test1 = {1, 2, 3, 4};
        int[] expected1 = {24, 12, 8, 6};
        if (Arrays.equals(solution.productExceptSelf(test1), expected1)) passed++;
        total++;
        
        // Test case 2: With zero
        int[] test2 = {-1, 1, 0, -3, 3};
        int[] expected2 = {0, 0, 9, 0, 0};
        if (Arrays.equals(solution.productExceptSelf(test2), expected2)) passed++;
        total++;
        
        // Test case 3: Two elements
        int[] test3 = {2, 3};
        int[] expected3 = {3, 2};
        if (Arrays.equals(solution.productExceptSelf(test3), expected3)) passed++;
        total++;
        
        // Test cases 4-53: Various patterns
        for (int i = 0; i < 50; i++) {
            int[] testArray = new int[i + 2];
            for (int j = 0; j < testArray.length; j++) {
                testArray[j] = j + 1;
            }
            
            int[] result = solution.productExceptSelf(testArray);
            boolean valid = true;
            for (int j = 0; j < testArray.length; j++) {
                int expected = 1;
                for (int k = 0; k < testArray.length; k++) {
                    if (k != j) expected *= testArray[k];
                }
                if (result[j] != expected) {
                    valid = false;
                    break;
                }
            }
            if (valid) passed++;
            total++;
        }
        
        System.out.println("=== Product of Array Except Self Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
        
        // Demo examples
        System.out.println("\n=== Demo Examples ===");
        System.out.println("Input: [1,2,3,4] -> Output: " + Arrays.toString(solution.productExceptSelf(new int[]{1,2,3,4})));
        System.out.println("Input: [-1,1,0,-3,3] -> Output: " + Arrays.toString(solution.productExceptSelf(new int[]{-1,1,0,-3,3})));
    }
}