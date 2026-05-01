import java.util.ArrayList;
import java.util.List;

public class DFSTraversal {
    public static List<Integer> dfs(int vertices, List<List<Integer>> graph, int start) {
        boolean[] visited = new boolean[vertices];
        List<Integer> traversal = new ArrayList<>();
        dfsHelper(graph, start, visited, traversal);
        return traversal;
    }

    private static void dfsHelper(List<List<Integer>> graph, int node, boolean[] visited, List<Integer> traversal) {
        visited[node] = true;
        traversal.add(node);

        for (int neighbour : graph.get(node)) {
            if (!visited[neighbour]) {
                dfsHelper(graph, neighbour, visited, traversal);
            }
        }
    }

    public static void main(String[] args) {
        int vertices = 5;
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        addEdge(graph, 0, 1);
        addEdge(graph, 0, 2);
        addEdge(graph, 1, 3);
        addEdge(graph, 2, 4);

        System.out.println(dfs(vertices, graph, 0));
    }

    private static void addEdge(List<List<Integer>> graph, int source, int destination) {
        graph.get(source).add(destination);
        graph.get(destination).add(source);
    }
}

