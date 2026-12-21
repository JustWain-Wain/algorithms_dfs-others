package JustWain.Task4;

import java.util.Comparator;

/**
 * Топологическая сортировка алгоритмом Кана.
 *
 * <p>Вершины с нулевой входящей степенью хранятся в BinaryMinHeap, поэтому
 * среди всех доступных версий всегда публикуется версия с наименьшим номером.
 * Это даёт детерминированный (лексикографически наименьший) топологический
 * порядок. После публикации версии входящие степени её потомков уменьшаются;
 * как только степень становится нулём, потомок готов к публикации.</p>
 *
 * <p>Если обработано меньше n вершин, в графе есть цикл — топологического
 * порядка не существует.</p>
 */
public final class TopologicalSort {

    private TopologicalSort() {
    }

    public static OrderResult sort(Graph graph, int x) {
        if (graph == null) {
            throw new IllegalArgumentException("graph must not be null");
        }
        if (!graph.isDirected()) {
            throw new IllegalArgumentException("топологическая сортировка требует ориентированный граф");
        }
        int n = graph.vertexCount();
        if (x < 0 || x >= n) {
            throw new IndexOutOfBoundsException("версия вне диапазона: " + x);
        }

        int[] indegree = new int[n];
        for (int vertex = 0; vertex < n; vertex++) {
            graph.forEachOutgoing(vertex, (to, weight) -> indegree[to]++);
        }

        BinaryMinHeap<Integer> ready = new BinaryMinHeap<>(Comparator.naturalOrder());
        for (int vertex = 0; vertex < n; vertex++) {
            if (indegree[vertex] == 0) {
                ready.add(vertex);
            }
        }

        int[] order = new int[n];
        int size = 0;
        while (!ready.isEmpty()) {
            int vertex = ready.removeMin();
            order[size] = vertex;
            size++;

            graph.forEachOutgoing(vertex, (to, weight) -> {
                indegree[to]--;
                if (indegree[to] == 0) {
                    ready.add(to);
                }
            });
        }

        if (size != n) {
            throw new IllegalArgumentException("граф содержит цикл: топологический порядок не существует");
        }

        int positionOfX = -1;
        for (int i = 0; i < size; i++) {
            if (order[i] == x) {
                positionOfX = i;
                break;
            }
        }
        int afterX = size - 1 - positionOfX;
        return new OrderResult(order, afterX);
    }
}
