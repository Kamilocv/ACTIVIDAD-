
import java.util.*;

public class DijkstraCamino {
    static final int INF = Integer.MAX_VALUE;

    public static void dijkstra(int[][] grafo, int origen) {
        int n = grafo.length;
        int[] dist = new int[n];
        boolean[] visitado = new boolean[n];
        int[] parent = new int[n];
        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);
        dist[origen] = 0;

        for (int i = 0; i < n - 1; i++) {
            int u = minDistancia(dist, visitado);
            if (u == -1)
                break;
            visitado[u] = true;

            for (int v = 0; v < n; v++) {
                if (!visitado[v] && grafo[u][v] != INF &&
                        dist[u] + grafo[u][v] < dist[v]) {
                    dist[v] = dist[u] + grafo[u][v];
                    parent[v] = u;
                }
            }
        }

        for (int v = 0; v < n; v++) {
            if (v != origen) {
                if (dist[v] == INF) {
                    System.out.println(nombreVertice(origen) + " → " + nombreVertice(v) +
                            ": No hay ruta posible.");
                } else {
                    System.out.print(nombreVertice(origen) + " → " + nombreVertice(v) +
                            " (costo " + dist[v] + "): ");
                    imprimirCamino(parent, v);
                    System.out.println();
                }
            }
        }
    }

    private static int minDistancia(int[] dist, boolean[] visitado) {
        int min = INF, minIndex = -1;
        for (int v = 0; v < dist.length; v++) {
            if (!visitado[v] && dist[v] <= min) {
                min = dist[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    private static void imprimirCamino(int[] parent, int v) {
        if (parent[v] == -1) {
            System.out.print(nombreVertice(v));
            return;
        }
        imprimirCamino(parent, parent[v]);
        System.out.print(" → " + nombreVertice(v));
    }

    private static String nombreVertice(int i) {
        return String.valueOf((char) ('A' + i));
    }

    public static void main(String[] args) {

        int INF = Integer.MAX_VALUE;
        int[][] grafo = {
                { 0, 4, 2, INF, INF, INF },
                { 4, 0, 5, 10, INF, INF },
                { 2, 5, 0, INF, 3, INF },
                { INF, 10, INF, 0, 4, 11 },
                { INF, INF, 3, 4, 0, INF },
                { INF, INF, INF, 11, INF, 0 }
        };

        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese vértice de origen (0=A, 1=B, ...): ");
        int origen = sc.nextInt();
        dijkstra(grafo, origen);
        sc.close();
    }
}