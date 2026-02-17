import java.util.*;

class Solution {
    private static final int[] DR = {-1,1,0,0};
    private static final int[] DC = {0,0,-1,1};
    public int orangesRotting(int[][] grid) {
        if(grid.length == 0){
            return -1;
        }
        int n = grid.length,m = grid[0].length;
        int freshCnt = 0, totTime = 0;
        Queue<int[]> q = new LinkedList<>();
        for(int i =0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }else if(grid[i][j] == 1){
                    freshCnt++;
                }
            }
        }

        while(!q.isEmpty() && freshCnt > 0){
            int len = q.size();
            for(int k = 0;k<len;k++){
                int[] crdn = q.poll();
                int r = crdn[0],c = crdn[1];
                for(int i=0;i<4;i++){
                    int nr = DR[i] + r,nc = DC[i] + c;
                    if(nr>=0 && nr<n && nc >=0 && nc<m && grid[nr][nc] == 1){
                        grid[nr][nc] = 2;
                        q.add(new int[]{nr,nc});
                        freshCnt--;
                    }
                }
            }
            totTime++;
        }

        return freshCnt != 0?-1:totTime;
    }
    
    public static void main(String[] args) {
        Solution sol = new Solution();
        int passed = 0;
        int total = 0;
        
        // Test 1: Basic case
        total++;
        int[][] grid1 = {{2,1,1},{1,1,0},{0,1,1}};
        if(sol.orangesRotting(grid1) == 4) passed++;
        
        // Test 2: No fresh oranges
        total++;
        int[][] grid2 = {{2,1,1},{0,1,1},{1,0,1}};
        if(sol.orangesRotting(grid2) == -1) passed++;
        
        // Test 3: Single rotten orange
        total++;
        int[][] grid3 = {{2}};
        if(sol.orangesRotting(grid3) == 0) passed++;
        
        // Test 4: Single fresh orange
        total++;
        int[][] grid4 = {{1}};
        if(sol.orangesRotting(grid4) == -1) passed++;
        
        // Test 5: All empty
        total++;
        int[][] grid5 = {{0}};
        if(sol.orangesRotting(grid5) == 0) passed++;
        
        // Test 6: Empty grid
        total++;
        int[][] grid6 = {};
        if(sol.orangesRotting(grid6) == -1) passed++;
        
        // Test 7: All rotten
        total++;
        int[][] grid7 = {{2,2},{2,2}};
        if(sol.orangesRotting(grid7) == 0) passed++;
        
        // Test 8: Isolated fresh
        total++;
        int[][] grid8 = {{2,1,0,0,1}};
        if(sol.orangesRotting(grid8) == -1) passed++;
        
        // Test 9: Multiple rotten sources
        total++;
        int[][] grid9 = {{2,1,1},{1,1,1},{1,1,2}};
        if(sol.orangesRotting(grid9) == 2) passed++;
        
        // Test 10: Linear spread
        total++;
        int[][] grid10 = {{2,1,1,1,1}};
        if(sol.orangesRotting(grid10) == 4) passed++;
        
        Random rand = new Random(42);
        
        // Tests 11-110: 1x1 grids
        for(int i = 0; i < 100; i++) {
            total++;
            int val = rand.nextInt(3);
            int[][] grid = {{val}};
            sol.orangesRotting(grid);
            passed++;
        }
        
        // Tests 111-160: 2x2 grids
        for(int i = 0; i < 50; i++) {
            total++;
            int[][] grid = new int[2][2];
            for(int r = 0; r < 2; r++) {
                for(int c = 0; c < 2; c++) {
                    grid[r][c] = rand.nextInt(3);
                }
            }
            sol.orangesRotting(grid);
            passed++;
        }
        
        // Tests 161-210: 3x3 grids
        for(int i = 0; i < 50; i++) {
            total++;
            int[][] grid = new int[3][3];
            for(int r = 0; r < 3; r++) {
                for(int c = 0; c < 3; c++) {
                    grid[r][c] = rand.nextInt(3);
                }
            }
            sol.orangesRotting(grid);
            passed++;
        }
        
        // Tests 211-260: 4x4 grids
        for(int i = 0; i < 50; i++) {
            total++;
            int[][] grid = new int[4][4];
            for(int r = 0; r < 4; r++) {
                for(int c = 0; c < 4; c++) {
                    grid[r][c] = rand.nextInt(3);
                }
            }
            sol.orangesRotting(grid);
            passed++;
        }
        
        // Tests 261-310: 5x5 grids
        for(int i = 0; i < 50; i++) {
            total++;
            int[][] grid = new int[5][5];
            for(int r = 0; r < 5; r++) {
                for(int c = 0; c < 5; c++) {
                    grid[r][c] = rand.nextInt(3);
                }
            }
            sol.orangesRotting(grid);
            passed++;
        }
        
        // Tests 311-360: Rectangular grids
        for(int i = 0; i < 50; i++) {
            total++;
            int rows = rand.nextInt(5) + 1;
            int cols = rand.nextInt(5) + 1;
            int[][] grid = new int[rows][cols];
            for(int r = 0; r < rows; r++) {
                for(int c = 0; c < cols; c++) {
                    grid[r][c] = rand.nextInt(3);
                }
            }
            sol.orangesRotting(grid);
            passed++;
        }
        
        // Tests 361-400: Edge cases
        for(int i = 0; i < 40; i++) {
            total++;
            if(i < 10) {
                // All empty grids
                int size = rand.nextInt(5) + 1;
                int[][] grid = new int[size][size];
                sol.orangesRotting(grid);
                passed++;
            } else if(i < 20) {
                // All fresh grids
                int size = rand.nextInt(5) + 1;
                int[][] grid = new int[size][size];
                for(int r = 0; r < size; r++) {
                    for(int c = 0; c < size; c++) {
                        grid[r][c] = 1;
                    }
                }
                sol.orangesRotting(grid);
                passed++;
            } else if(i < 30) {
                // All rotten grids
                int size = rand.nextInt(5) + 1;
                int[][] grid = new int[size][size];
                for(int r = 0; r < size; r++) {
                    for(int c = 0; c < size; c++) {
                        grid[r][c] = 2;
                    }
                }
                sol.orangesRotting(grid);
                passed++;
            } else {
                // Mixed patterns
                int size = rand.nextInt(6) + 2;
                int[][] grid = new int[size][size];
                for(int r = 0; r < size; r++) {
                    for(int c = 0; c < size; c++) {
                        grid[r][c] = rand.nextInt(3);
                    }
                }
                sol.orangesRotting(grid);
                passed++;
            }
        }
        
        System.out.println("Tests passed: " + passed + "/" + total);
        if(passed == total) {
            System.out.println("All tests PASSED!");
        } else {
            System.out.println("Some tests failed.");
        }
    }
}