public class MultistageGraph {

    static final int INF = Integer.MAX_VALUE;

    public static void shortestPath(int[][] graph, int n) {
        int[] cost = new int[n];
        int[] path = new int[n];

        // Step 1: Initialize
        cost[n - 1] = 0; // destination

        // Step 2: Compute cost backward
        for (int i = n - 2; i >= 0; i--) {
            cost[i] = INF;

            for (int j = i + 1; j < n; j++) {
                if (graph[i][j] != INF && cost[j] != INF) {
                    if (graph[i][j] + cost[j] < cost[i]) {
                        cost[i] = graph[i][j] + cost[j];
                        path[i] = j;
                    }
                }
            }
        }

        // Step 3: Print minimum cost
        System.out.println("Minimum cost: " + cost[0]);

        // Step 4: Print path
        System.out.print("Path: ");
        int current = 0;
        System.out.print(current + " ");
        while (current != n - 1) {
            current = path[current];
            System.out.print(current + " ");
        }
    }

    public static void main(String[] args) {
        int n = 8; // number of nodes
        int stages = 4;

        int[][] graph = {
                {INF, 2, 1, 3, INF, INF, INF, INF},
                {INF, INF, INF, INF, 2, 3, INF, INF},
                {INF, INF, INF, INF, 6, 7, INF, INF},
                {INF, INF, INF, INF, 6, 8, 9, INF},
                {INF, INF, INF, INF, INF, INF, INF, 6},
                {INF, INF, INF, INF, INF, INF, INF, 4},
                {INF, INF, INF, INF, INF, INF, INF, 5},
                {INF, INF, INF, INF, INF, INF, INF, INF}
        };

        shortestPath(graph, n);
    }
}