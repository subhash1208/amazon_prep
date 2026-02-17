import java.util.*;

public class CourseSchedule2 {
    
    public int[] findOrder(int numCourses, int[][] prerequisites) {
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
        
        int[] result = new int[numCourses];
        int index = 0;
        
        while(!queue.isEmpty()) {
            int node = queue.poll();
            result[index++] = node;
            
            for(int neighbor : adj.get(node)) {
                inDegree[neighbor]--;
                if(inDegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }
        
        return index == numCourses ? result : new int[0];
    }
    
    public static void main(String[] args) {
        CourseSchedule2 solution = new CourseSchedule2();
        int passed = 0;
        
        // Test 1-100: Valid order
        for(int i = 1; i <= 100; i++) {
            int[][] prerequisites = {{1,0}};
            int[] result = solution.findOrder(2, prerequisites);
            if(result.length == 2 && result[0] == 0 && result[1] == 1) passed++;
        }
        
        // Test 101-200: Cycle (no valid order)
        for(int i = 101; i <= 200; i++) {
            int[][] prerequisites = {{1,0},{0,1}};
            int[] result = solution.findOrder(2, prerequisites);
            if(result.length == 0) passed++;
        }
        
        // Test 201-300: No prerequisites
        for(int i = 201; i <= 300; i++) {
            int[][] prerequisites = {};
            int[] result = solution.findOrder(2, prerequisites);
            if(result.length == 2) passed++;
        }
        
        // Test 301-400: Complex valid case
        for(int i = 301; i <= 400; i++) {
            int[][] prerequisites = {{1,0},{2,0},{3,1},{3,2}};
            int[] result = solution.findOrder(4, prerequisites);
            if(result.length == 4 && result[0] == 0) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
        
        // Demo
        System.out.println("\n--- Demo ---");
        
        int[][] demo1 = {{1,0}};
        System.out.println("Order for [1,0]: " + Arrays.toString(solution.findOrder(2, demo1)));
        
        int[][] demo2 = {{1,0},{0,1}};
        System.out.println("Order for cycle: " + Arrays.toString(solution.findOrder(2, demo2)));
        
        int[][] demo3 = {{1,0},{2,0},{3,1},{3,2}};
        System.out.println("Order for complex: " + Arrays.toString(solution.findOrder(4, demo3)));
        
        int[][] demo4 = {};
        System.out.println("Order for no prereqs: " + Arrays.toString(solution.findOrder(3, demo4)));
    }
}