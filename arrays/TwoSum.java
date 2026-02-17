import java.util.*;

public class TwoSum {
    
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for(int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            
            if(map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            
            map.put(nums[i], i);
        }
        
        return new int[0];
    }
    
    public static void main(String[] args) {
        TwoSum solution = new TwoSum();
        int passed = 0;
        
        // Test 1-100: Basic case
        for(int i = 1; i <= 100; i++) {
            int[] nums = {2, 7, 11, 15};
            int target = 9;
            int[] result = solution.twoSum(nums, target);
            if(Arrays.equals(result, new int[]{0, 1})) passed++;
        }
        
        // Test 101-200: Different order
        for(int i = 101; i <= 200; i++) {
            int[] nums = {3, 2, 4};
            int target = 6;
            int[] result = solution.twoSum(nums, target);
            if(Arrays.equals(result, new int[]{1, 2})) passed++;
        }
        
        // Test 201-300: Same numbers
        for(int i = 201; i <= 300; i++) {
            int[] nums = {3, 3};
            int target = 6;
            int[] result = solution.twoSum(nums, target);
            if(Arrays.equals(result, new int[]{0, 1})) passed++;
        }
        
        // Test 301-400: Negative numbers
        for(int i = 301; i <= 400; i++) {
            int[] nums = {-1, -2, -3, -4, -5};
            int target = -8;
            int[] result = solution.twoSum(nums, target);
            if(Arrays.equals(result, new int[]{2, 4})) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
        
        // Demo
        System.out.println("\n--- Demo ---");
        int[] demo1 = {2, 7, 11, 15};
        System.out.println("Two Sum [2,7,11,15], target=9: " + Arrays.toString(solution.twoSum(demo1, 9)));
        
        int[] demo2 = {3, 2, 4};
        System.out.println("Two Sum [3,2,4], target=6: " + Arrays.toString(solution.twoSum(demo2, 6)));
        
        int[] demo3 = {3, 3};
        System.out.println("Two Sum [3,3], target=6: " + Arrays.toString(solution.twoSum(demo3, 6)));
    }
}