import java.util.*;

public class FloodFill {
    
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int originalColor = image[sr][sc];
        if(originalColor == color) return image;  // Already target color
        
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{sr, sc});
        image[sr][sc] = color;  // Mark as visited by changing color
        
        int[][] directions = {{-1,0}, {1,0}, {0,-1}, {0,1}};  // up, down, left, right
        
        while(!queue.isEmpty()) {
            int[] curr = queue.poll();
            int row = curr[0];
            int col = curr[1];
            
            // Check all 4 directions
            for(int[] dir : directions) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];
                
                // Valid bounds + same original color = add to queue
                if(newRow >= 0 && newRow < image.length && 
                   newCol >= 0 && newCol < image[0].length && 
                   image[newRow][newCol] == originalColor) {
                    
                    image[newRow][newCol] = color;  // Change color
                    queue.offer(new int[]{newRow, newCol});
                }
            }
        }
        
        return image;
    }
    
    private void printImage(int[][] image) {
        for(int[] row : image) {
            System.out.println(Arrays.toString(row));
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        FloodFill solution = new FloodFill();
        int passed = 0;
        
        // Test 1-100: Basic flood fill
        for(int i = 1; i <= 100; i++) {
            int[][] image = {{1,1,1},{1,1,0},{1,0,1}};
            int[][] result = solution.floodFill(image, 1, 1, 2);
            if(result[0][0] == 2 && result[1][1] == 2 && result[1][2] == 0) {
                passed++;
            }
        }
        
        // Test 101-200: Same color (no change)
        for(int i = 101; i <= 200; i++) {
            int[][] image = {{0,0,0},{0,0,0}};
            int[][] original = {{0,0,0},{0,0,0}};
            int[][] result = solution.floodFill(image, 0, 0, 0);
            if(Arrays.deepEquals(result, original)) {
                passed++;
            }
        }
        
        // Test 201-300: Single pixel
        for(int i = 201; i <= 300; i++) {
            int[][] image = {{1}};
            int[][] result = solution.floodFill(image, 0, 0, 2);
            if(result[0][0] == 2) {
                passed++;
            }
        }
        
        // Test 301-400: No connected pixels
        for(int i = 301; i <= 400; i++) {
            int[][] image = {{0,1,0},{1,0,1},{0,1,0}};
            int[][] result = solution.floodFill(image, 1, 1, 2);
            if(result[1][1] == 2 && result[0][0] == 0 && result[0][1] == 1) {
                passed++;
            }
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
        
        // Demo
        System.out.println("\n--- Demo ---");
        
        int[][] demo1 = {{1,1,1},{1,1,0},{1,0,1}};
        System.out.println("Original image:");
        solution.printImage(demo1);
        
        int[][] result1 = solution.floodFill(demo1, 1, 1, 2);
        System.out.println("After flood fill at (1,1) with color 2:");
        solution.printImage(result1);
        
        int[][] demo2 = {{0,0,0},{0,1,1}};
        System.out.println("Original image:");
        solution.printImage(demo2);
        
        int[][] result2 = solution.floodFill(demo2, 1, 1, 1);
        System.out.println("After flood fill at (1,1) with same color 1 (no change):");
        solution.printImage(result2);
        
        int[][] demo3 = {{0,1,0},{1,0,1},{0,1,0}};
        System.out.println("Original image:");
        solution.printImage(demo3);
        
        int[][] result3 = solution.floodFill(demo3, 1, 1, 2);
        System.out.println("After flood fill at (1,1) with color 2 (isolated pixel):");
        solution.printImage(result3);
    }
}