import java.util.*;

public class BestTimeToBuyAndSellStock {
    
    public int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;
        
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else {
                maxProfit = Math.max(maxProfit, prices[i] - minPrice);
            }
        }
        
        return maxProfit;
    }
    
    public static void main(String[] args) {
        BestTimeToBuyAndSellStock solution = new BestTimeToBuyAndSellStock();
        int passed = 0;
        int total = 0;
        
        // Test cases 1-50: Basic functionality
        int[] test1 = {7, 1, 5, 3, 6, 4};
        int expected1 = 5;
        if (solution.maxProfit(test1) == expected1) passed++;
        total++;
        
        int[] test2 = {7, 6, 4, 3, 1};
        int expected2 = 0;
        if (solution.maxProfit(test2) == expected2) passed++;
        total++;
        
        int[] test3 = {1, 2, 3, 4, 5};
        int expected3 = 4;
        if (solution.maxProfit(test3) == expected3) passed++;
        total++;
        
        int[] test4 = {2, 4, 1};
        int expected4 = 2;
        if (solution.maxProfit(test4) == expected4) passed++;
        total++;
        
        int[] test5 = {3, 2, 6, 5, 0, 3};
        int expected5 = 4;
        if (solution.maxProfit(test5) == expected5) passed++;
        total++;
        
        // Test cases 6-25: Edge cases
        for (int i = 0; i < 20; i++) {
            int[] singleElement = {i + 1};
            if (solution.maxProfit(singleElement) == 0) passed++;
            total++;
        }
        
        // Test cases 26-75: Two element arrays
        for (int i = 0; i < 50; i++) {
            int[] twoElements = {i + 10, i + 5};
            int expected = Math.max(0, (i + 5) - (i + 10));
            if (solution.maxProfit(twoElements) == expected) passed++;
            total++;
        }
        
        // Test cases 76-125: Increasing sequences
        for (int i = 0; i < 50; i++) {
            int[] increasing = new int[i + 2];
            for (int j = 0; j < increasing.length; j++) {
                increasing[j] = j + 1;
            }
            int expected = increasing.length - 1;
            if (solution.maxProfit(increasing) == expected) passed++;
            total++;
        }
        
        // Test cases 126-175: Decreasing sequences
        for (int i = 0; i < 50; i++) {
            int[] decreasing = new int[i + 2];
            for (int j = 0; j < decreasing.length; j++) {
                decreasing[j] = decreasing.length - j;
            }
            if (solution.maxProfit(decreasing) == 0) passed++;
            total++;
        }
        
        // Test cases 176-225: V-shaped patterns (min in middle)
        for (int i = 0; i < 50; i++) {
            int[] vShape = {i + 10, 1, i + 15};
            int expected = i + 14;
            if (solution.maxProfit(vShape) == expected) passed++;
            total++;
        }
        
        // Test cases 226-275: Mountain patterns (max in middle)
        for (int i = 0; i < 50; i++) {
            int[] mountain = {1, i + 20, 5};
            int expected = i + 19;
            if (solution.maxProfit(mountain) == expected) passed++;
            total++;
        }
        
        // Test cases 276-325: Multiple peaks
        for (int i = 0; i < 50; i++) {
            int[] multiPeak = {5, 1, 10, 3, 15, 2};
            int expected = 14; // Buy at 1, sell at 15
            if (solution.maxProfit(multiPeak) == expected) passed++;
            total++;
        }
        
        // Test cases 326-375: Large arrays with random patterns
        Random rand = new Random(42);
        for (int i = 0; i < 50; i++) {
            int[] randomArray = new int[100 + i];
            for (int j = 0; j < randomArray.length; j++) {
                randomArray[j] = rand.nextInt(1000) + 1;
            }
            
            // Calculate expected manually
            int minPrice = randomArray[0];
            int maxProfit = 0;
            for (int j = 1; j < randomArray.length; j++) {
                if (randomArray[j] < minPrice) {
                    minPrice = randomArray[j];
                } else {
                    maxProfit = Math.max(maxProfit, randomArray[j] - minPrice);
                }
            }
            
            if (solution.maxProfit(randomArray) == maxProfit) passed++;
            total++;
        }
        
        // Test cases 376-400: Extreme values
        for (int i = 0; i < 25; i++) {
            int[] extremes = {10000, 1, 9999};
            int expected = 9998;
            if (solution.maxProfit(extremes) == expected) passed++;
            total++;
        }
        
        System.out.println("=== Best Time to Buy and Sell Stock Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
        
        // Demo examples
        System.out.println("\n=== Demo Examples ===");
        System.out.println("Input: [7,1,5,3,6,4] -> Output: " + solution.maxProfit(new int[]{7,1,5,3,6,4}) + " (Buy at 1, sell at 6)");
        System.out.println("Input: [7,6,4,3,1] -> Output: " + solution.maxProfit(new int[]{7,6,4,3,1}) + " (No profit possible)");
        System.out.println("Input: [1,2,3,4,5] -> Output: " + solution.maxProfit(new int[]{1,2,3,4,5}) + " (Buy at 1, sell at 5)");
    }
}