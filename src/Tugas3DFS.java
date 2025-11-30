import java.util.*;

public class Tugas3DFS {

    private Map<Integer, List<Integer>> graph = new HashMap<>();
    private Set<Integer> visited = new HashSet<>();

    public void addEdge(int node, int neighbor) {
        graph.putIfAbsent(node, new ArrayList<>());
        graph.get(node).add(neighbor);
    }

    public void dfs(int start) {
        System.out.print(start + " ");
        visited.add(start);

        if (!graph.containsKey(start)) return;

        for (int next : graph.get(start)) {
            if (!visited.contains(next)) {
                dfs(next);
            }
        }
    }

    public static void main(String[] args) {

        Tugas3DFS dfsGraph = new Tugas3DFS();

        dfsGraph.addEdge(1, 2);
        dfsGraph.addEdge(1, 3);
        dfsGraph.addEdge(2, 4);
        dfsGraph.addEdge(2, 5);
        dfsGraph.addEdge(3, 6);
        dfsGraph.addEdge(3, 7);
        dfsGraph.addEdge(4, 8);

        System.out.println("Hasil DFS mulai dari node 1:");
        dfsGraph.dfs(1);
    }
}
