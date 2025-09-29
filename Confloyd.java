import java.util.*;

public class Confloyd {
    static final int INF = 100000;

    public static void floydWarshall(int[][] grafo) {
        int n = grafo.length;
        int[][] dist = new int[n][n];
        int[][] next = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = grafo[i][j];
                if (grafo[i][j] != INF && i != j) {
                    next[i][j] = i;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = k;
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j)
                    continue;
                if (dist[i][j] >= INF) {
                    System.out.println("Distancia mínima " + nombreVertice(i) + "→" + nombreVertice(j)
                            + " = INF, Camino: No hay ruta posible.");
                } else {
                    System.out.print("Distancia mínima " + nombreVertice(i) + "→" + nombreVertice(j) + " = "
                            + dist[i][j] + ", Camino: ");
                    List<Integer> path = reconstructPath(i, j, next, n);
                    if (path == null || path.size() == 0) {
                        System.out.println("No hay ruta posible.");
                    } else {
                        for (int idx = 0; idx < path.size(); idx++) {
                            System.out.print(nombreVertice(path.get(idx)));
                            if (idx + 1 < path.size())
                                System.out.print(" → ");
                        }
                        System.out.println(".");
                    }
                }
            }
        }
    }

    private static List<Integer> reconstructPath(int u, int v, int[][] next, int n) {
        if (next[u][v] == -1)
            return null;
        List<Integer> path = new ArrayList<>();
        path.add(u);
        int steps = 0;
        while (u != v && steps < n * 2) {
            u = next[u][v];
            path.add(u);
            steps++;
        }
        return path;
    }

    private static String nombreVertice(int i) {
        return String.valueOf((char) ('A' + i));
    }

    public static void main(String[] args) {
        int INF = 100000;
        int[][] grafo = {
                { 0, 3, INF, 7 },
                { 8, 0, 2, INF },
                { 5, INF, 0, 1 },
                { 2, INF, INF, 0 }
        };

        floydWarshall(grafo);
    }
}
