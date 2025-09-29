
import java.util.*;

public class CaminoMasCorto {

    static final int INF = Integer.MAX_VALUE;

    public static void dijkstra(int[][] grafo, int origen, int destino) {
        int n = grafo.length;
        int[] dist = new int[n];
        boolean[] visitado = new boolean[n];
        int[] previo = new int[n];

        Arrays.fill(dist, INF);
        Arrays.fill(previo, -1);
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
                    previo[v] = u;
                }
            }
        }

        if (dist[destino] == INF) {
            System.out.println("No hay ruta posible entre los vértices");
        } else {
            System.out.println("Distancia mínima:" + dist[destino]);
            System.out.print("Camino:");
            imprimirCamino(previo, destino);
            System.out.println();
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

    private static void imprimirCamino(int[] previo, int destino) {
        if (destino == -1)
            return;
        imprimirCamino(previo, previo[destino]);
        System.out.print(destino + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int INF = Integer.MAX_VALUE;
        int[][] grafo = {
                { 0, 4, 2, INF, INF, INF },
                { 4, 0, 5, 10, INF, INF },
                { 2, 5, 0, INF, 3, INF },
                { INF, 10, INF, 0, 4, 11 },
                { INF, INF, 3, 4, 0, INF },
                { INF, INF, INF, 11, INF, 0 }
        };

        System.out.print("Ingrese vértice de origen de 0 a 5:");
        int origen = sc.nextInt();
        System.out.print("Ingrese vértice de destino de 0 a 5:");
        int destino = sc.nextInt();

        if (origen < 0 || origen >= grafo.length || destino < 0 || destino >= grafo.length) {
            System.out.println("Uno de los vértices no existe en el grafo");
        } else {
            dijkstra(grafo, origen, destino);
        }

        sc.close();
    }
}