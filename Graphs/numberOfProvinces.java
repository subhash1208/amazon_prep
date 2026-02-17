import java.util.*;

class Solution {
    static int numProvinces(int[][] matrix) {
        int n = matrix.length;
        boolean[] vis = new boolean[n];
        int provinces = 0;
        
        for(int i = 0; i < n; i++) {
            if(!vis[i]) {
                bfs(i, matrix, vis);
                provinces++;
            }
        }
        
        return provinces;
    }
    
    private static void bfs(int start, int[][] matrix, boolean[] vis) {
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        vis[start] = true;
        
        while(!q.isEmpty()) {
            int node = q.poll();
            for(int j = 0; j < matrix.length; j++) {
                if(matrix[node][j] == 1 && !vis[j]) {
                    q.add(j);
                    vis[j] = true;
                }
            }
        }
    }
}