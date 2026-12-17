package w9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Thuật toán Kruskal tìm Cây khung nhỏ nhất (Minimum Spanning Tree - MST)
// Độ phức tạp: O(E log E)
public class Kruskal {

    public static class Edge implements Comparable<Edge> {
        public final int u;
        public final int v;
        public final int weight;

        public Edge(int u, int v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge other) {
            return Integer.compare(this.weight, other.weight);
        }

        @Override
        public String toString() {
            return "(" + u + " - " + v + ", w=" + weight + ")";
        }
    }

    // Cấu trúc Disjoint Set Union (Union-Find) tối ưu bằng Path Compression & Union by Rank
    private static class DSU {
        private final int[] parent;
        private final int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        boolean union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) {
                return false; // Đã cùng tập hợp -> thêm cạnh này sẽ tạo chu trình
            }
            if (rank[ra] < rank[rb]) {
                parent[ra] = rb;
            } else if (rank[ra] > rank[rb]) {
                parent[rb] = ra;
            } else {
                parent[rb] = ra;
                rank[ra]++;
            }
            return true;
        }
    }

    public static List<Edge> kruskalMST(int V, List<Edge> edges) {
        List<Edge> sortedEdges = new ArrayList<>(edges);
        Collections.sort(sortedEdges);

        DSU dsu = new DSU(V);
        List<Edge> mst = new ArrayList<>();

        for (Edge e : sortedEdges) {
            if (dsu.union(e.u, e.v)) {
                mst.add(e);
                if (mst.size() == V - 1) {
                    break;
                }
            }
        }
        return mst;
    }

    public static void main(String[] args) {
        int V = 6;
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1, 4));
        edges.add(new Edge(0, 2, 4));
        edges.add(new Edge(1, 2, 2));
        edges.add(new Edge(1, 0, 4));
        edges.add(new Edge(2, 3, 3));
        edges.add(new Edge(2, 5, 2));
        edges.add(new Edge(2, 4, 4));
        edges.add(new Edge(3, 4, 3));
        edges.add(new Edge(5, 4, 3));

        List<Edge> mst = kruskalMST(V, edges);
        System.out.println("=== Kruskal MST ===");
        if (mst.size() < V - 1) {
            System.out.println("Do thi khong lien thong, khong co cay khung day du.");
        }
        int totalWeight = 0;
        for (Edge e : mst) {
            System.out.println(e);
            totalWeight += e.weight;
        }
        System.out.println("Tong trong so MST: " + totalWeight);
    }
}
