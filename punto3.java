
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

    public void kruskal() {
        List<int[]> aristas = new ArrayList<>();
        for (int i = 0; i < V; i++)
            for (int j = i + 1; j < V; j++)
                if (mat[i][j] != Integer.MAX_VALUE)
                    aristas.add(new int[] { i, j, mat[i][j] });

        aristas.sort(Comparator.comparingInt(a -> a[2]));

        int[] padre = new int[V], rango = new int[V];
        for (int i = 0; i < V; i++)
            padre[i] = i;

        int costo = 0, ciclosEvitados = 0;
        List<int[]> mst = new ArrayList<>();

        for (int[] a : aristas) {
            int u = a[0], v = a[1], w = a[2];
            if (find(u, padre) != find(v, padre)) {
                union(u, v, padre, rango);
                costo += w;
                mst.add(a);
            } else {
                ciclosEvitados++;
            }
        }
        System.out.println("Aristas del MST (Kruskal):");
        for (int[] e : mst)
            System.out.println(e[0] + " - " + e[1] + " (peso " + e[2] + ")");
        System.out.println("Costo total del MST: " + costo);
        System.out.println("Ciclos evitados: " + ciclosEvitados);
    }

    private int find(int i, int[] padre) {
        return padre[i] == i ? i : (padre[i] = find(padre[i], padre));
    }

    private void union(int i, int j, int[] padre, int[] rango) {
        int ri = find(i, padre), rj = find(j, padre);
        if (ri == rj)
            return;
        if (rango[ri] < rango[rj])
            padre[ri] = rj;
        else if (rango[ri] > rango[rj])
            padre[rj] = ri;
        else {
            padre[rj] = ri;
            rango[ri]++;
        }
    }

    public static void main(String[] args) {
        Grafo g = new Grafo(6);
        g.agregarArista(0, 1, 4);
        g.agregarArista(0, 2, 3);
        g.agregarArista(1, 2, 1);
        g.agregarArista(1, 3, 2);
        g.agregarArista(2, 3, 4);
        g.agregarArista(3, 4, 2);
        g.agregarArista(4, 5, 6);

        g.kruskal();
    }
}
