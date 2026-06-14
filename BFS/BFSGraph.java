import java.util.*;

public class BFSGraph {

    static final int N = 10;
    static List<List<Integer>> graph = new ArrayList<>();

    static void addEdge(int u, int v) {
        graph.get(u).add(v);
        graph.get(v).add(u);
    }

    static void bfs(int start, int target) {
        boolean[] visited = new boolean[N];
        int[] parent = new int[N];
        Arrays.fill(parent, -1);

        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.add(start);

        System.out.println("BFS dari a" + start + " mencari a" + target);

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            System.out.println("Kunjungi: a" + curr);

            if (curr == target) {
                System.out.print("Ditemukan! Jalur: ");
                printPath(parent, start, target);
                return;
            }

            for (int next : graph.get(curr)) {
                if (!visited[next]) {
                    visited[next] = true;
                    parent[next] = curr;
                    queue.add(next);
                }
            }
        }
        System.out.println("Tidak ditemukan.");
    }

    static void printPath(int[] parent, int start, int target) {
        List<Integer> path = new ArrayList<>();
        for (int at = target; at != -1; at = parent[at]) path.add(at);
        Collections.reverse(path);
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) System.out.print(" -> ");
            System.out.print("a" + path.get(i));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        for (int i = 0; i < N; i++) graph.add(new ArrayList<>());

        addEdge(0, 1); addEdge(0, 2);
        addEdge(1, 3); addEdge(1, 4);
        addEdge(2, 5); addEdge(2, 6);
        addEdge(3, 7); addEdge(4, 7);
        addEdge(4, 8); addEdge(5, 8);
        addEdge(6, 9); addEdge(8, 9);

        bfs(0, 9);
    }
}