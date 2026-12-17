package w8;

import java.util.ArrayList;
import java.util.List;

// Biểu diễn đồ thị bằng danh sách kề (Adjacency List)
public class Graph {
    private final int V;
    private final boolean directed;
    private final List<List<Integer>> adj;

    public Graph(int V, boolean directed) {
        this.V = V;
        this.directed = directed;
        this.adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v) {
        adj.get(u).add(v);
        if (!directed) {
            adj.get(v).add(u);
        }
    }

    public int getV() {
        return V;
    }

    public List<List<Integer>> getAdj() {
        return adj;
    }
}
