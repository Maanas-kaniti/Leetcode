class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[n+1];
        stack.push(source);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (node == destination)
                return true;
            if (visited[node])
                continue;
            visited[node] = true;
            for (int nei : adj.get(node)) {
                if (!visited[nei])
                    stack.push(nei);
            }
        }
        return false;
    }
}