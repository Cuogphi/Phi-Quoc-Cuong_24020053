package w9;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

// Thuật toán Prim tìm Cây khung nhỏ nhất (Minimum Spanning Tree - MST)
// Độ phức tạp: O((V + E) log V) với Min-Heap (PriorityQueue)
public class Prim {

    public static class Edge {
        public final int to;
        public final int weight;

        public Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public static class MSTEdge {
        public final int u;
        public final int v;
        public final int weight;

        public MSTEdge(int u, int v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }

        @Override
        public String toString() {
            return "(" + u + " - " + v + ", w=" + weight + ")";
        }
    }

    private static class Node {
        final int vertex;
        final int parent;
        final int weight;

        Node(int vertex, int parent, int weight) {
            this.vertex = vertex;
            this.parent = parent;
            this.weight = weight;
        }
    }

    public static List<MSTEdge> primMST(int V, List<List<Edge>> adj, int start) {
        boolean[] inMST = new boolean[V];
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.weight));
        List<MSTEdge> mst = new ArrayList<>();

        pq.offer(new Node(start, -1, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;

            if (inMST[u]) {
                continue;
            }
            inMST[u] = true;

            if (current.parent != -1) {
                mst.add(new MSTEdge(current.parent, u, current.weight));
            }

            for (Edge e : adj.get(u)) {
                if (!inMST[e.to]) {
                    pq.offer(new Node(e.to, u, e.weight));
                }
            }
        }
        return mst;
    }

    private static void addUndirectedEdge(List<List<Edge>> adj, int u, int v, int w) {
        adj.get(u).add(new Edge(v, w));
        adj.get(v).add(new Edge(u, w));
    }

    public static void main(String[] args) {
        int V = 6;
        List<List<Edge>> adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        addUndirectedEdge(adj, 0, 1, 4);
        addUndirectedEdge(adj, 0, 2, 4);
        addUndirectedEdge(adj, 1, 2, 2);
        addUndirectedEdge(adj, 2, 3, 3);
        addUndirectedEdge(adj, 2, 5, 2);
        addUndirectedEdge(adj, 2, 4, 4);
        addUndirectedEdge(adj, 3, 4, 3);
        addUndirectedEdge(adj, 5, 4, 3);

        List<MSTEdge> mst = primMST(V, adj, 0);
        System.out.println("=== Prim MST (bat dau tu dinh 0) ===");
        if (mst.size() < V - 1) {
            System.out.println("Do thi khong lien thong, khong co cay khung day du.");
        }
        int totalWeight = 0;
        for (MSTEdge e : mst) {
            System.out.println(e);
            totalWeight += e.weight;
        }
        System.out.println("Tong trong so MST: " + totalWeight);
    }
}
