package w9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

// Thuật toán Dijkstra tìm đường đi ngắn nhất từ 1 đỉnh nguồn (trọng số không âm)
// Độ phức tạp: O((V + E) log V)
public class Dijkstra {
    public static final int INF = Integer.MAX_VALUE;

    public static class Edge {
        public final int to;
        public final int weight;

        public Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    private static class State {
        final int vertex;
        final int dist;

        State(int vertex, int dist) {
            this.vertex = vertex;
            this.dist = dist;
        }
    }

    private final int V;
    private final int[] dist;
    private final int[] parent;

    public Dijkstra(int V) {
        this.V = V;
        this.dist = new int[V];
        this.parent = new int[V];
    }

    public void run(List<List<Edge>> adj, int start) {
        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);

        PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingInt(s -> s.dist));
        dist[start] = 0;
        pq.offer(new State(start, 0));

        while (!pq.isEmpty()) {
            State cur = pq.poll();
            int u = cur.vertex;

            // Bỏ qua trạng thái cũ đã có đường đi tốt hơn
            if (cur.dist > dist[u]) {
                continue;
            }

            for (Edge e : adj.get(u)) {
                int v = e.to;
                if (dist[u] != INF && dist[u] + e.weight < dist[v]) {
                    dist[v] = dist[u] + e.weight;
                    parent[v] = u;
                    pq.offer(new State(v, dist[v]));
                }
            }
        }
    }

    public int getDistance(int target) {
        return dist[target];
    }

    public List<Integer> getPath(int target) {
        if (dist[target] == INF) {
            return Collections.emptyList();
        }
        List<Integer> path = new ArrayList<>();
        for (int cur = target; cur != -1; cur = parent[cur]) {
            path.add(cur);
        }
        Collections.reverse(path);
        return path;
    }

    public static void main(String[] args) {
        int V = 6;
        List<List<Edge>> adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Đồ thị có hướng có trọng số không âm
        adj.get(0).add(new Edge(1, 4));
        adj.get(0).add(new Edge(2, 2));
        adj.get(1).add(new Edge(2, 5));
        adj.get(1).add(new Edge(3, 10));
        adj.get(2).add(new Edge(4, 3));
        adj.get(4).add(new Edge(3, 4));
        adj.get(3).add(new Edge(5, 11));
        adj.get(4).add(new Edge(5, 8));

        Dijkstra solver = new Dijkstra(V);
        solver.run(adj, 0);

        System.out.println("=== Dijkstra tu dinh 0 ===");
        for (int i = 0; i < V; i++) {
            int d = solver.getDistance(i);
            if (d == INF) {
                System.out.println("0 -> " + i + ": Khong co duong di");
            } else {
                System.out.println("0 -> " + i + ": dist = " + d + ", path = " + solver.getPath(i));
            }
        }
    }
}
