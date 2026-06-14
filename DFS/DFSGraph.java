import java.util.*;

public class DFSGraph {

    static int[][] edges = {
        {0,1},{0,2},{1,3},{1,4},{2,5},{2,6},{3,7},{4,7},{4,8},{5,9},{6,9}
    };

    static String[] name = {"a0","a1","a2","a3","a4","a5","a6","a7","a8","a9"};
    static List<List<Integer>> graph = new ArrayList<>();
    static boolean[] visited = new boolean[10];
    static int step = 0;

    public static void main(String[] args) {
        // Buat graf
        for (int i = 0; i < 10; i++) graph.add(new ArrayList<>());
        for (int[] e : edges) {
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }

        System.out.println("=== DFS Graf 10 Node ===\n");
        System.out.println("Adjacency List:");
        for (int i = 0; i < 10; i++) {
            System.out.print(name[i] + " -> ");
            for (int j = 0; j < graph.get(i).size(); j++) {
                System.out.print(name[graph.get(i).get(j)]);
                if (j < graph.get(i).size() - 1) System.out.print(", ");
            }
            System.out.println();
        }

        System.out.println("\n=== Proses DFS dari a0 ===\n");
        dfs(0);
    }

    static void dfs(int node) {
        visited[node] = true;
        System.out.println("Langkah " + (++step) + ": Kunjungi " + name[node]);

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor);
            }
        }
    }
}