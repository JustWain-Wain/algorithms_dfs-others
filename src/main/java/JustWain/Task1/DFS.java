package JustWain.Task1;


public final class DFS {

    private DFS() {}

    public static boolean[] reachableFrom(Graph graph, int start) {
        if (graph == null) {
            throw new IllegalArgumentException("graph must not be null");
        }
        if (start < 0 || start >= graph.vertexCount()) {
            throw new IndexOutOfBoundsException("вершина вне диапазона: " + start);
        }

        boolean[] visited = new boolean[graph.vertexCount()];
        IntStack stack = new IntStack();

        visited[start] = true;
        stack.push(start);

        while (!stack.isEmpty()) {
            int current = stack.pop();

            EdgeConsumer visitNeighbour = (to, weight) -> {
                if (!visited[to]) {
                    visited[to] = true;
                    stack.push(to);
                }
            };
            graph.forEachOutgoing(current, visitNeighbour);
        }

        return visited;
    }
}
