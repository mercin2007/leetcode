class Solution {
    public boolean isBipartite(int[][] graph) {
        int[] color = new int[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (color[i] == 0 && !paint(graph, color, i, 1)) {
                return false;
            }
        }
        return true;
    }

    private boolean paint(int[][] graph, int[] color, int node, int c) {
        color[node] = c;
        for (int next : graph[node]) {
            if (color[next] == c) {
                return false;
            }
            if (color[next] == 0 && !paint(graph, color, next, -c)) {
                return false;
            }
        }
        return true;
    }
}