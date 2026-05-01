import java.util.ArrayList;
import java.util.List;

public class DetectCycleDirected {
    public static boolean hasCycle(int vertices, List<List<Integer>> graph) {
        boolean[] visited = new boolean[vertices];
        boolean[] recursionStack = new boolean[vertices];

        for (int node = 0; node < vertices; node++) {
            if (!visited[node] && hasCycleDfs(graph, node, visited, recursionStack)) {
                return true;
            }
        }

        return false;
    }

    private static boolean hasCycleDfs(
            List<List<Integer>> graph,
            int node,
            boolean[] visited,
            boolean[] recursionStack
    ) {
        visited[node] = true;
        recursionStack[node] = true;

        for (int neighbour : graph.get(node)) {
            if (!visited[neighbour]) {
                if (hasCycleDfs(graph, neighbour, visited, recursionStack)) {
                    return true;
                }
            } else if (recursionStack[neighbour]) {
                return true;
            }
        }

        recursionStack[node] = false;
        return false;
    }

    public static void main(String[] args) {
        int vertices = 4;
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        graph.get(0).add(1);
        graph.get(1).add(2);
        graph.get(2).add(0);
        graph.get(2).add(3);

        System.out.println(hasCycle(vertices, graph));
    }
}

