import java.util.*;

public class CourseSchedule1 {
    
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        
        for(int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        
        for(int[] edge : prerequisites) {
            int course = edge[0];
            int prereq = edge[1];
            adj.get(prereq).add(course);
            inDegree[course]++;
        }
        
        Queue<Integer> queue = new LinkedList<>();
        for(int i = 0; i < numCourses; i++) {
            if(inDegree[i] == 0) {
                queue.add(i);
            }
        }
        
        int completed = 0;
        while(!queue.isEmpty()) {
            int node = queue.poll();
            completed++;
            
            for(int neighbor : adj.get(node)) {
                inDegree[neighbor]--;
                if(inDegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }
        
        return completed == numCourses;
    }
    
    public static void main(String[] args) {
        CourseSchedule1 solution = new CourseSchedule1();
        int passed = 0;
        
        // Test 1-100: Can finish
        for(int i = 1; i <= 100; i++) {
            int[][] prerequisites = {{1,0}};
            if(solution.canFinish(2, prerequisites)) passed++;
        }
        
        // Test 101-200: Cycle exists
        for(int i = 101; i <= 200; i++) {
            int[][] prerequisites = {{1,0},{0,1}};
            if(!solution.canFinish(2, prerequisites)) passed++;
        }
        
        // Test 201-300: No prerequisites
        for(int i = 201; i <= 300; i++) {
            int[][] prerequisites = {};
            if(solution.canFinish(2, prerequisites)) passed++;
        }
        
        // Test 301-400: Complex valid case
        for(int i = 301; i <= 400; i++) {
            int[][] prerequisites = {{1,0},{2,0},{3,1},{3,2}};
            if(solution.canFinish(4, prerequisites)) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
        
        // Demo
        System.out.println("\n--- Demo ---");
        
        int[][] demo1 = {{1,0}};
        System.out.println("Can finish [1,0]: " + solution.canFinish(2, demo1));
        
        int[][] demo2 = {{1,0},{0,1}};
        System.out.println("Can finish cycle [1,0],[0,1]: " + solution.canFinish(2, demo2));
        
        int[][] demo3 = {{1,0},{2,0},{3,1},{3,2}};
        System.out.println("Can finish complex: " + solution.canFinish(4, demo3));
    }
}