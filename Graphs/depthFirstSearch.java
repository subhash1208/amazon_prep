import java.util.*;

public class depthFirstSearch {
    
    // Function to perform DFS traversal
    public static ArrayList<Integer> dfs(List<List<Integer>> graph, int startNode) {
        ArrayList<Integer> result = new ArrayList<>();
        boolean[] visited = new boolean[graph.size()];
        dfsHelper(startNode, graph, visited, result);
        return result;
    }
    
    private static void dfsHelper(int node, List<List<Integer>> graph, boolean[] visited, ArrayList<Integer> result) {
        visited[node] = true;
        result.add(node);
        
        for(int neighbor : graph.get(node)) {
            if(!visited[neighbor]) {
                dfsHelper(neighbor, graph, visited, result);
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
        
        System.out.println("DFS traversal starting from node 0:");
        ArrayList<Integer> result = dfs(graph, 0);
        System.out.println(result);
    }
}