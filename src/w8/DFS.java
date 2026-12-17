package w8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

// Tìm kiếm theo chiều sâu (Depth-First Search - DFS)
public class DFS {
    private final int V;
    private final List<List<Integer>> adj;
    private boolean[] visited;
    private int[] parent;

    public DFS(int V, List<List<Integer>> adj) {
        this.V = V;
        this.adj = adj;
        this.visited = new boolean[V];
        this.parent = new int[V];
    }

    // DFS đệ quy từ đỉnh start
    public List<Integer> dfsRecursive(int start) {
        Arrays.fill(visited, false);
        Arrays.fill(parent, -1);

        List<Integer> order = new ArrayList<>();
        dfsHelper(start, order);
        return order;
    }

    private void dfsHelper(int u, List<Integer> order) {
        visited[u] = true;
        order.add(u);

        for (int v : adj.get(u)) {
            if (!visited[v]) {
                parent[v] = u;
                dfsHelper(v, order);
            }
        }
    }

    // DFS không đệ quy (dùng Stack) từ đỉnh start
    public List<Integer> dfsIterative(int start) {
        Arrays.fill(visited, false);
        Arrays.fill(parent, -1);

        List<Integer> order = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int u = stack.pop();
            if (visited[u]) {
                continue;
            }
            visited[u] = true;
            order.add(u);

            // Duyệt ngược danh sách kề để thứ tự giống đệ quy
            List<Integer> neighbors = adj.get(u);
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                int v = neighbors.get(i);
                if (!visited[v]) {
                    parent[v] = u;
                    stack.push(v);
                }
            }
        }
        return order;
    }

    // Duyệt DFS toàn bộ đồ thị (kể cả khi đồ thị không liên thông)
    public List<Integer> dfsAll() {
        Arrays.fill(visited, false);
        Arrays.fill(parent, -1);

        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfsHelper(i, order);
            }
        }
        return order;
    }

    // Truy vết đường đi từ đỉnh nguồn đến target (sau khi chạy DFS)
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

        DFS dfsSolver = new DFS(V, g.getAdj());

        System.out.println("=== DFS (De quy) tu dinh 0 ===");
        System.out.println("Thu tu duyet: " + dfsSolver.dfsRecursive(0));
        System.out.println("Duong di 0 -> 5: " + dfsSolver.getPath(5));

        System.out.println("=== DFS (Stack) tu dinh 0 ===");
        System.out.println("Thu tu duyet: " + dfsSolver.dfsIterative(0));
    }
}
