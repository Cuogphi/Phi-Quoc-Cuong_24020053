package w8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// Tìm kiếm theo chiều rộng (Breadth-First Search - BFS)
public class BFS {
    private final int V;
    private final List<List<Integer>> adj;
    private boolean[] visited;
    private int[] parent;
    private int[] dist;

    public BFS(int V, List<List<Integer>> adj) {
        this.V = V;
        this.adj = adj;
        this.visited = new boolean[V];
        this.parent = new int[V];
        this.dist = new int[V];
    }

    // Chạy BFS từ đỉnh nguồn start
    public List<Integer> bfs(int start) {
        Arrays.fill(visited, false);
        Arrays.fill(parent, -1);
        Arrays.fill(dist, -1);

        List<Integer> order = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        dist[start] = 0;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);

            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    parent[v] = u;
                    dist[v] = dist[u] + 1;
                    queue.offer(v);
                }
            }
        }
        return order;
    }

    // Duyệt BFS toàn bộ đồ thị (kể cả khi đồ thị không liên thông)
    public List<Integer> bfsAll() {
        Arrays.fill(visited, false);
        Arrays.fill(parent, -1);
        Arrays.fill(dist, -1);

        List<Integer> order = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                visited[i] = true;
                dist[i] = 0;
                queue.offer(i);

                while (!queue.isEmpty()) {
                    int u = queue.poll();
                    order.add(u);

                    for (int v : adj.get(u)) {
                        if (!visited[v]) {
                            visited[v] = true;
                            parent[v] = u;
                            dist[v] = dist[u] + 1;
                            queue.offer(v);
                        }
                    }
                }
            }
        }
        return order;
    }

    // Truy vết đường đi ngắn nhất (theo số cạnh) từ start đến target
    public List<Integer> getPath(int target) {
        if (!visited[target]) {
            return Collections.emptyList();
        }
        List<Integer> path = new ArrayList<>();
        for (int cur = target; cur != -1; cur = parent[cur]) {
            path.add(cur);
        }
        Collections.reverse(path);
        return path;
    }

    public int getDistance(int target) {
        return dist[target];
    }

    public static void main(String[] args) {
        int V = 6;
        Graph g = new Graph(V, false);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);
        g.addEdge(2, 4);
        g.addEdge(3, 5);
        g.addEdge(4, 5);

        BFS bfsSolver = new BFS(V, g.getAdj());
        List<Integer> order = bfsSolver.bfs(0);

        System.out.println("=== BFS tu dinh 0 ===");
        System.out.println("Thu tu duyet: " + order);
        System.out.println("Khoang cach tu 0 den 5: " + bfsSolver.getDistance(5));
        System.out.println("Duong di ngan nhat 0 -> 5: " + bfsSolver.getPath(5));
    }
}
