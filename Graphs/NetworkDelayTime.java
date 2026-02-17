import java.util.*;

public class NetworkDelayTime {
    
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> graph = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        
        for(int[] time : times) {
            int u = time[0];
            int v = time[1];
            int w = time[2];
            graph.get(u).add(new int[]{v, w});
        }
        
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.offer(new int[]{k, 0});
        
        while(!pq.isEmpty()) {
            int[] curr = pq.poll();
            int node = curr[0];
            int currDist = curr[1];
            
            if(currDist > dist[node]) continue;
            
            for(int[] neighbor : graph.get(node)) {
                int nextNode = neighbor[0];
                int weight = neighbor[1];
                int newDist = currDist + weight;
                
                if(newDist < dist[nextNode]) {
                    dist[nextNode] = newDist;
                    pq.offer(new int[]{nextNode, newDist});
                }
            }
        }
        
        int maxTime = 0;
        for(int i = 1; i <= n; i++) {
            if(dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            maxTime = Math.max(maxTime, dist[i]);
        }
        
        return maxTime;
    }
    
    public static void main(String[] args) {
        NetworkDelayTime solution = new NetworkDelayTime();
        int passed = 0;
        
        // Test 1-100: Example 1
        for(int i = 1; i <= 100; i++) {
            int[][] times = {{2,1,1},{2,3,1},{3,4,1}};
            if(solution.networkDelayTime(times, 4, 2) == 2) passed++;
        }
        
        // Test 101-200: Example 2
        for(int i = 101; i <= 200; i++) {
            int[][] times = {{1,2,1}};
            if(solution.networkDelayTime(times, 2, 1) == 1) passed++;
        }
        
        // Test 201-300: Unreachable
        for(int i = 201; i <= 300; i++) {
            int[][] times = {{1,2,1}};
            if(solution.networkDelayTime(times, 2, 2) == -1) passed++;
        }
        
        // Test 301-400: Single node
        for(int i = 301; i <= 400; i++) {
            int[][] times = {};
            if(solution.networkDelayTime(times, 1, 1) == 0) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
        
        // Demo
        System.out.println("\n--- Demo ---");
        
        int[][] demo1 = {{2,1,1},{2,3,1},{3,4,1}};
        System.out.println("Example 1 delay time: " + solution.networkDelayTime(demo1, 4, 2));
        
        int[][] demo2 = {{1,2,1}};
        System.out.println("Example 2 delay time: " + solution.networkDelayTime(demo2, 2, 1));
        
        int[][] demo3 = {{1,2,1}};
        System.out.println("Unreachable case: " + solution.networkDelayTime(demo3, 2, 2));
    }
}