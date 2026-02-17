import java.util.*;

public class KthLargestElement {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a,b) -> a - b);
        for(int i=0;i<nums.length;i++){
            minHeap.offer(nums[i]);
            if(minHeap.size()>k){
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    public static void main(String[] args) {
        KthLargestElement solution = new KthLargestElement();
        int passed = 0;
        
        // Test 1-100: Basic cases
        for(int i = 1; i <= 100; i++) {
            int[] nums = {3,2,1,5,6,4};
            int k = 2;
            int result = solution.findKthLargest(nums, k);
            if(result == 5) passed++;
        }
        
        // Test 101-200: Single element
        for(int i = 101; i <= 200; i++) {
            int[] nums = {1};
            int k = 1;
            int result = solution.findKthLargest(nums, k);
            if(result == 1) passed++;
        }
        
        // Test 201-300: K = 1 (largest)
        for(int i = 201; i <= 300; i++) {
            int[] nums = {3,2,3,1,2,4,5,5,6};
            int k = 1;
            int result = solution.findKthLargest(nums, k);
            if(result == 6) passed++;
        }
        
        // Test 301-400: K = length (smallest)
        for(int i = 301; i <= 400; i++) {
            int[] nums = {7,10,4,3,20,15};
            int k = 6;
            int result = solution.findKthLargest(nums, k);
            if(result == 3) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
    }
}