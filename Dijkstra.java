import java.util.*;

class Dijkstra {
    static void main(String[] args) {

        int[][] graph = {
                {0, 4, 0, 0, 8},
                {4, 0, 8, 0, 0},
                {0, 8, 0, 7, 2},
                {0, 0, 7, 0, 9},
                {8, 0, 2, 9, 0}
        };

        int n = 5;
        int[] dist = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;

        for (int count = 0; count < n - 1; count++) {

            int u = -1;
            int min = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (!visited[i] && dist[i] < min) {
                    min = dist[i];
                    u = i;
                }
            }

            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (!visited[v] && graph[u][v] != 0
                        && dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        System.out.println("Shortest Distances:");
        for (int i = 0; i < n; i++) {
            System.out.println(i + " -> " + dist[i]);
        }
    }
}