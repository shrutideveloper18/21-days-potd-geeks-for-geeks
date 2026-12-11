import java.util.*;

class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        if (V <= 1) return 0;
        int[] first = bfs(0, adj, V);
        int farthestNode = first[0];
        int[] second = bfs(farthestNode, adj, V);
        return second[1];
    }
    private int[] bfs(int start, ArrayList<ArrayList<Integer>> adj, int V) {
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        visited[start] = true;
        int farthestNode = start;
        int distance = -1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            distance++;
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();
                farthestNode = curr;
                for (int neighbor : adj.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.add(neighbor);
                    }
                }
            }
        }
        return new int[]{farthestNode, distance};
    }
}
