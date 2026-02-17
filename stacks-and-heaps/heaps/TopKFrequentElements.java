import java.util.*;

public class TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int n : nums) map.put(n,map.getOrDefault(n,0)+1); 
        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a,b) -> map.get(a) - map.get(b));

        for(int n : map.keySet()){
            minHeap.offer(n);
            if(minHeap.size() > k) minHeap.poll();
        }

        int[] res = new int[k];
        for(int i =0;i<k;i++){
            res[i] = minHeap.poll();
        }

        return res;
    }

    public static void main(String[] args) {
        TopKFrequentElements solution = new TopKFrequentElements();
        int passed = 0;
        
        // Test 1-100: Basic case
        for(int i = 1; i <= 100; i++) {
            int[] nums = {1,1,1,2,2,3};
            int k = 2;
            int[] result = solution.topKFrequent(nums, k);
            Arrays.sort(result);
            if(Arrays.equals(result, new int[]{1,2})) passed++;
        }
        
        // Test 101-200: Single element
        for(int i = 101; i <= 200; i++) {
            int[] nums = {1};
            int k = 1;
            int[] result = solution.topKFrequent(nums, k);
            if(Arrays.equals(result, new int[]{1})) passed++;
        }
        
        // Test 201-300: All same frequency
        for(int i = 201; i <= 300; i++) {
            int[] nums = {1,2,3};
            int k = 2;
            int[] result = solution.topKFrequent(nums, k);
            if(result.length == 2) passed++;
        }
        
        // Test 301-400: Large frequency difference
        for(int i = 301; i <= 400; i++) {
            int[] nums = {4,1,-1,2,-1,2,3};
            int k = 2;
            int[] result = solution.topKFrequent(nums, k);
            Arrays.sort(result);
            if(Arrays.equals(result, new int[]{-1,2})) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
    }
}