import java.util.*;

class Grafo {
    private final int V;
    private final int[][] mat;

    public Grafo(int v) {
        V = v;
        mat = new int[v][v];
        for (int i = 0; i < v; i++)
            Arrays.fill(mat[i], Integer.MAX_VALUE);
    }

    public void agregarArista(int o, int d, int p) {
        mat[o][d] = mat[d][o] = p;
    }

    public Integer prim() {
        boolean[] vis = new boolean[V];
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;
        int total = 0;

        for (int i = 0; i < V; i++) {
            int u = -1;
            for (int j = 0; j < V; j++)
                if (!vis[j] && (u == -1 || dist[j] < dist[u]))
                    u = j;

            if (u == -1 || dist[u] == Integer.MAX_VALUE) {

                return null;
            }

            vis[u] = true;
            total += dist[u];

            for (int v = 0; v < V; v++)
                if (!vis[v] && mat[u][v] < dist[v])
                    dist[v] = mat[u][v];
        }
        return total;
    }

    public static void main(String[] args) {
        Grafo g = new Grafo(6);
        g.agregarArista(0, 1, 4);
        g.agregarArista(0, 2, 3);
        g.agregarArista(1, 2, 1);
        g.agregarArista(1, 3, 2);
        g.agregarArista(2, 3, 4);
        g.agregarArista(3, 4, 2);

        System.out.println("Matrizde adyacencia:");
        for (int[] fila : g.mat) {
            for (int v : fila)
                System.out.printf("%4s", v == Integer.MAX_VALUE ? "INF" : v);
            System.out.println();
        }

        Integer costo = g.prim();
        if (costo == null)
            System.out.println("\nEl grafo no tiene árbol de expansión mínima");
        else
            System.out.println("\nCosto del MST con Prim: " + costo);
    }
}
