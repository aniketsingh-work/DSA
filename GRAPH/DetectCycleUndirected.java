import java.util.ArrayList;
import java.util.List;

public class DetectCycleUndirected {
    public static boolean hasCycle(int vertices, List<List<Integer>> graph) {
        boolean[] visited = new boolean[vertices];

        for (int node = 0; node < vertices; node++) {
            if (!visited[node] && hasCycleDfs(graph, node, -1, visited)) {
                return true;
            }
        }

        return false;
    }

    private static boolean hasCycleDfs(List<List<Integer>> graph, int node, int parent, boolean[] visited) {
        visited[node] = true;

        for (int neighbour : graph.get(node)) {
            if (!visited[neighbour]) {
                if (hasCycleDfs(graph, neighbour, node, visited)) {
                    return true;
                }
            } else if (neighbour != parent) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int vertices = 4;
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        addEdge(graph, 0, 1);
        addEdge(graph, 1, 2);
        addEdge(graph, 2, 0);
        addEdge(graph, 2, 3);

        System.out.println(hasCycle(vertices, graph));
    }

    private static void addEdge(List<List<Integer>> graph, int source, int destination) {
        graph.get(source).add(destination);
        graph.get(destination).add(source);
    }
}

