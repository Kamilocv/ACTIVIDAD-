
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

    public int prim() {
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

            vis[u] = true;
            total += dist[u];
            for (int v = 0; v < V; v++)
                if (!vis[v] && mat[u][v] < dist[v])
                    dist[v] = mat[u][v];
        }
        return total;
    }

    public int kruskal() {
        List<int[]> aristas = new ArrayList<>();
        for (int i = 0; i < V; i++)
            for (int j = i + 1; j < V; j++)
                if (mat[i][j] != Integer.MAX_VALUE)
                    aristas.add(new int[] { i, j, mat[i][j] });

        aristas.sort(Comparator.comparingInt(a -> a[2]));
        int[] padre = new int[V], rango = new int[V];
        for (int i = 0; i < V; i++)
            padre[i] = i;

        return aristas.stream().filter(a -> {
            int x = find(a[0], padre), y = find(a[1], padre);
            if (x == y)
                return false;
            if (rango[x] < rango[y])
                padre[x] = y;
            else if (rango[x] > rango[y])
                padre[y] = x;
            else {
                padre[y] = x;
                rango[x]++;
            }
            return true;
        }).mapToInt(a -> a[2]).sum();
    }

    private int find(int i, int[] p) {
        return p[i] == i ? i : (p[i] = find(p[i], p));
    }

    public static void main(String[] args) {
        Grafo g = new Grafo(10);
        Random r = new Random();

        while (true) {
            int o = r.nextInt(10), d = r.nextInt(10);
            if (o != d && g.mat[o][d] == Integer.MAX_VALUE)
                g.agregarArista(o, d, r.nextInt(10) + 1);

            int edges = 0;
            for (int i = 0; i < 10; i++)
                for (int j = i + 1; j < 10; j++)
                    if (g.mat[i][j] != Integer.MAX_VALUE)
                        edges++;
            if (edges >= 15)
                break;
        }

        System.out.println("Matriz de adyacencia:");
        for (int[] fila : g.mat) {
            for (int v : fila)
                System.out.printf("%4s", v == Integer.MAX_VALUE ? "INF" : v);
            System.out.println();
        }

        int p = g.prim(), k = g.kruskal();
        System.out.println("\nPrim: " + p + " | Kruskal: " + k +
                (p == k ? " → Coinciden" : " → No coinciden"));
    }
}
