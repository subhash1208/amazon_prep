import java.util.*;

public class breadthFirstSearch {
    
    // Function to perform BFS traversal
    public static void bfs(List<List<Integer>> graph, int startNode) {
        // TODO: Implement BFS algorithm here
        // Hint: Use a Queue and boolean[] visited array
        boolean[] visited = new boolean[graph.size()];
    	Queue<Integer> q  = new LinkedList<>();
    	q.add(startNode);
    	visited[startNode] = true;
    	while(!q.isEmpty()){
    	    int node = q.poll();
    		System.out.println(node);
    		for(int e : graph.get(node)){
    		    if(!visited[e]){
    		        visited[e] = true;
    		        q.add(e);
    		    }
    		}
        }
    }
    
    public static void main(String[] args) {
        // Sample graph represented as adjacency list
        List<List<Integer>> graph = new ArrayList<>();
        graph.add(Arrays.asList(1, 2));
        graph.add(Arrays.asList(0, 3, 4));
        graph.add(Arrays.asList(0, 4));
        graph.add(Arrays.asList(1, 4));
        graph.add(Arrays.asList(1, 2, 3));
        
        System.out.println("BFS traversal starting from node 0:");
        bfs(graph, 0);
    }
}