package w9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

// Sắp xếp Topo (Topological Sort) trên đồ thị có hướng không chu trình (DAG)
// Cài đặt theo cả 2 cách: Kahn (BFS + bậc vào) và DFS
// Độ phức tạp: O(V + E)
public class TopologicalSort {

    // Cách 1: Thuật toán Kahn (dùng Queue + mảng bậc vào inDegree)
    // Trả về danh sách rỗng nếu đồ thị có chu trình
    public static List<Integer> kahnSort(int V, List<List<Integer>> adj) {
        int[] inDegree = new int[V];
        for (int u = 0; u < V; u++) {
            for (int v : adj.get(u)) {
                inDegree[v]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);

            for (int v : adj.get(u)) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        if (order.size() != V) {
            return Collections.emptyList(); // Phát hiện chu trình
        }
        return order;
    }

    // Cách 2: DFS Post-order + Stack (dùng 3 trạng thái để phát hiện chu trình)
    // state: 0 = chưa thăm, 1 = đang thăm (trên đường đi hiện tại), 2 = đã thăm xong
    public static List<Integer> dfsSort(int V, List<List<Integer>> adj) {
        int[] state = new int[V];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < V; i++) {
            if (state[i] == 0) {
                if (!dfsHelper(i, adj, state, stack)) {
                    return Collections.emptyList(); // Phát hiện chu trình
                }
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!stack.isEmpty()) {
            order.add(stack.pop());
        }
        return order;
    }

    private static boolean dfsHelper(int u, List<List<Integer>> adj, int[] state, Stack<Integer> stack) {
        state[u] = 1; // Đang thăm

        for (int v : adj.get(u)) {
            if (state[v] == 1) {
                return false; // Gặp đỉnh đang thăm -> có chu trình
            }
            if (state[v] == 0) {
                if (!dfsHelper(v, adj, state, stack)) {
                    return false;
                }
            }
        }

        state[u] = 2; // Đã thăm xong
        stack.push(u);
        return true;
    }

    public static void main(String[] args) {
        int V = 6;
        List<List<Integer>> adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // DAG mẫu: 5 -> 2, 5 -> 0, 4 -> 0, 4 -> 1, 2 -> 3, 3 -> 1
        adj.get(5).add(2);
        adj.get(5).add(0);
        adj.get(4).add(0);
        adj.get(4).add(1);
        adj.get(2).add(3);
        adj.get(3).add(1);

        System.out.println("=== Topological Sort ===");
        System.out.println("Kahn (BFS): " + kahnSort(V, adj));
        System.out.println("DFS:        " + dfsSort(V, adj));
    }
}
