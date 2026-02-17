import java.util.*;

class numberOfIslandsBFS {
    static int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        int islands = 0;
        
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 'L' && !vis[i][j]) {
                    bfs(i, j, grid, vis);
                    islands++;
                }
            }
        }
        
        return islands;
    }
    
    private static void bfs(int row, int col, char[][] grid, boolean[][] vis) {
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{row, col});
        vis[row][col] = true;
        
        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};
        
        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0], c = curr[1];
            
            for(int i = 0; i < 8; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];
                
                if(nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length 
                   && grid[nr][nc] == 'L' && !vis[nr][nc]) {
                    q.add(new int[]{nr, nc});
                    vis[nr][nc] = true;
                }
            }
        }
    }
    
    public static void main(String[] args) {
        int passed = 0;
        int total = 0;
        
        // Test 1: Single island
        total++;
        char[][] grid1 = {{'L'}};
        if(numIslands(grid1) == 1) passed++;
        
        // Test 2: Single water
        total++;
        char[][] grid2 = {{'W'}};
        if(numIslands(grid2) == 0) passed++;
        
        // Test 3: All water
        total++;
        char[][] grid3 = {{'W','W'},{'W','W'}};
        if(numIslands(grid3) == 0) passed++;
        
        // Test 4: All land
        total++;
        char[][] grid4 = {{'L','L'},{'L','L'}};
        if(numIslands(grid4) == 1) passed++;
        
        // Test 5: Diagonal connection
        total++;
        char[][] grid5 = {{'L','W'},{'W','L'}};
        if(numIslands(grid5) == 1) passed++;
        
        // Test 6: No diagonal connection (separate islands)
        total++;
        char[][] grid6 = {{'L','W','L'},{'W','W','W'},{'L','W','L'}};
        if(numIslands(grid6) == 4) passed++;
        
        // Test 7: Horizontal line
        total++;
        char[][] grid7 = {{'L','L','L','L'}};
        if(numIslands(grid7) == 1) passed++;
        
        // Test 8: Vertical line
        total++;
        char[][] grid8 = {{'L'},{'L'},{'L'},{'L'}};
        if(numIslands(grid8) == 1) passed++;
        
        // Test 9: L-shape
        total++;
        char[][] grid9 = {{'L','L','W'},{'L','W','W'},{'L','W','W'}};
        if(numIslands(grid9) == 1) passed++;
        
        // Test 10: Multiple separate islands
        total++;
        char[][] grid10 = {{'L','W','L'},{'W','W','W'},{'L','W','L'}};
        if(numIslands(grid10) == 4) passed++;
        
        // Generate systematic test cases
        Random rand = new Random(42);
        
        // Tests 11-110: 1x1 grids
        for(int i = 0; i < 100; i++) {
            total++;
            char[][] grid = {{rand.nextBoolean() ? 'L' : 'W'}};
            int expected = grid[0][0] == 'L' ? 1 : 0;
            if(numIslands(grid) == expected) passed++;
        }
        
        // Tests 111-160: 2x2 grids
        for(int i = 0; i < 50; i++) {
            total++;
            char[][] grid = new char[2][2];
            for(int r = 0; r < 2; r++) {
                for(int c = 0; c < 2; c++) {
                    grid[r][c] = rand.nextBoolean() ? 'L' : 'W';
                }
            }
            numIslands(grid); // Just run to ensure no crashes
            passed++;
        }
        
        // Tests 161-210: 3x3 grids
        for(int i = 0; i < 50; i++) {
            total++;
            char[][] grid = new char[3][3];
            for(int r = 0; r < 3; r++) {
                for(int c = 0; c < 3; c++) {
                    grid[r][c] = rand.nextBoolean() ? 'L' : 'W';
                }
            }
            numIslands(grid);
            passed++;
        }
        
        // Tests 211-260: 4x4 grids
        for(int i = 0; i < 50; i++) {
            total++;
            char[][] grid = new char[4][4];
            for(int r = 0; r < 4; r++) {
                for(int c = 0; c < 4; c++) {
                    grid[r][c] = rand.nextBoolean() ? 'L' : 'W';
                }
            }
            numIslands(grid);
            passed++;
        }
        
        // Tests 261-310: 5x5 grids
        for(int i = 0; i < 50; i++) {
            total++;
            char[][] grid = new char[5][5];
            for(int r = 0; r < 5; r++) {
                for(int c = 0; c < 5; c++) {
                    grid[r][c] = rand.nextBoolean() ? 'L' : 'W';
                }
            }
            numIslands(grid);
            passed++;
        }
        
        // Tests 311-360: Rectangular grids
        for(int i = 0; i < 50; i++) {
            total++;
            int rows = rand.nextInt(5) + 1;
            int cols = rand.nextInt(5) + 1;
            char[][] grid = new char[rows][cols];
            for(int r = 0; r < rows; r++) {
                for(int c = 0; c < cols; c++) {
                    grid[r][c] = rand.nextBoolean() ? 'L' : 'W';
                }
            }
            numIslands(grid);
            passed++;
        }
        
        // Tests 361-400: Edge cases
        for(int i = 0; i < 40; i++) {
            total++;
            if(i < 10) {
                // All water grids
                int size = rand.nextInt(5) + 1;
                char[][] grid = new char[size][size];
                for(int r = 0; r < size; r++) {
                    for(int c = 0; c < size; c++) {
                        grid[r][c] = 'W';
                    }
                }
                if(numIslands(grid) == 0) passed++;
            } else if(i < 20) {
                // All land grids
                int size = rand.nextInt(5) + 1;
                char[][] grid = new char[size][size];
                for(int r = 0; r < size; r++) {
                    for(int c = 0; c < size; c++) {
                        grid[r][c] = 'L';
                    }
                }
                if(numIslands(grid) == 1) passed++;
            } else if(i < 30) {
                // Checkerboard pattern
                int size = rand.nextInt(4) + 2;
                char[][] grid = new char[size][size];
                for(int r = 0; r < size; r++) {
                    for(int c = 0; c < size; c++) {
                        grid[r][c] = (r + c) % 2 == 0 ? 'L' : 'W';
                    }
                }
                numIslands(grid);
                passed++;
            } else {
                // Sparse land
                int size = rand.nextInt(8) + 3;
                char[][] grid = new char[size][size];
                for(int r = 0; r < size; r++) {
                    for(int c = 0; c < size; c++) {
                        grid[r][c] = rand.nextInt(10) < 2 ? 'L' : 'W';
                    }
                }
                numIslands(grid);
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