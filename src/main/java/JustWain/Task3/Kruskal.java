package JustWain.Task3;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Алгоритм Краскала для минимального остовного леса несвязного графа.
 *
 * <p>Рёбра перебираются в порядке неубывания веса (через BinaryMinHeap).
 * Ребро добавляется в лес, если его концы лежат в разных компонентах
 * (проверка и объединение — через DisjointSetUnion). Для каждой компоненты
 * независимо накапливается стоимость её остовного дерева; в конце стоимости
 * сортируются по возрастанию.</p>
 */
public final class Kruskal {

    private Kruskal() {
    }

    public static ForestResult minimumSpanningForest(EdgeGraph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("graph must not be null");
        }
        if (graph.isDirected()) {
            throw new IllegalArgumentException("алгоритм Краскала требует неориентированный граф");
        }

        int n = graph.vertexCount();
        BinaryMinHeap<WeightedEdge> edges = new BinaryMinHeap<>(
                Comparator.comparingLong(WeightedEdge::weight)
                        .thenComparingInt(WeightedEdge::from)
                        .thenComparingInt(WeightedEdge::to));
        graph.forEachEdge(edges::add);

        DisjointSetUnion dsu = new DisjointSetUnion(n);

        // componentCost[root] — стоимость остова компоненты с корнем root.
        // Читаем и пишем только по актуальным корням DSU.
        long[] componentCost = new long[n];
        long totalCost = 0;

        while (!edges.isEmpty()) {
            WeightedEdge edge = edges.removeMin();
            int rootFrom = dsu.find(edge.from());
            int rootTo = dsu.find(edge.to());
            if (rootFrom == rootTo) {
                continue; // ребро замыкает цикл внутри компоненты — в лес не берём
            }

            long merged;
            try {
                merged = Math.addExact(
                        Math.addExact(componentCost[rootFrom], componentCost[rootTo]),
                        edge.weight());
                totalCost = Math.addExact(totalCost, edge.weight());
            } catch (ArithmeticException overflow) {
                throw new ArithmeticException("стоимость леса выходит за пределы long");
            }
            dsu.union(rootFrom, rootTo);
            componentCost[dsu.find(rootFrom)] = merged;
        }

        long[] costs = new long[dsu.componentCount()];
        int index = 0;
        for (int vertex = 0; vertex < n; vertex++) {
            if (dsu.find(vertex) == vertex) {
                costs[index++] = componentCost[vertex];
            }
        }
        Arrays.sort(costs);
        return new ForestResult(costs, totalCost);
    }
}
