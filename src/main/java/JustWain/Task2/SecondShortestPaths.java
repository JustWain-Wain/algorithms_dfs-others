package JustWain.Task2;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Поиск двух самых дешёвых различных маршрутов от source до target.
 *
 * <p>Маршруты различаются последовательностью рёбер, поэтому два маршрута
 * одной стоимости считаются разными. Алгоритм — вариант Дейкстры, в котором
 * каждая вершина «закрывается» не один, а два раза: первое извлечение из кучи
 * даёт лучший маршрут до вершины, второе — второй по стоимости различный
 * маршрут. Веса должны быть неотрицательными.</p>
 */
public final class SecondShortestPaths {

    private static final long INFINITY = Long.MAX_VALUE;

    private SecondShortestPaths() {
    }

    public static PathCosts search(Graph graph, int source, int target) {
        if (graph == null) {
            throw new IllegalArgumentException("graph must not be null");
        }
        if (source < 0 || source >= graph.vertexCount()) {
            throw new IndexOutOfBoundsException("вершина вне диапазона: " + source);
        }
        if (target < 0 || target >= graph.vertexCount()) {
            throw new IndexOutOfBoundsException("вершина вне диапазона: " + target);
        }
        validateNonNegativeWeights(graph);

        int n = graph.vertexCount();
        long[] best = new long[n];
        long[] second = new long[n];
        Arrays.fill(best, INFINITY);
        Arrays.fill(second, INFINITY);

        // Сколько раз вершина уже извлечена из кучи: 0, 1 или 2.
        int[] settled = new int[n];

        BinaryMinHeap<Entry> heap = new BinaryMinHeap<>(
                Comparator.comparingLong(Entry::distance).thenComparingInt(Entry::vertex));
        heap.add(new Entry(source, 0));

        while (!heap.isEmpty()) {
            Entry current = heap.removeMin();
            int vertex = current.vertex();

            // Третье и дальнейшие извлечения уже не нужны: два лучших
            // различных маршрута до вершины известны.
            if (settled[vertex] == 2) {
                continue;
            }
            if (settled[vertex] == 0) {
                best[vertex] = current.distance();
            } else {
                second[vertex] = current.distance();
            }
            settled[vertex]++;

            graph.forEachOutgoing(vertex, (to, weight) -> {
                if (settled[to] == 2) {
                    return;
                }
                long candidate;
                try {
                    candidate = Math.addExact(current.distance(), weight);
                } catch (ArithmeticException overflow) {
                    throw new ArithmeticException("длина маршрута выходит за пределы long");
                }
                heap.add(new Entry(to, candidate));
            });
        }

        long firstCost = best[target] == INFINITY ? -1 : best[target];
        long secondCost = second[target] == INFINITY ? -1 : second[target];
        return new PathCosts(firstCost, secondCost);
    }

    private static void validateNonNegativeWeights(Graph graph) {
        for (int vertex = 0; vertex < graph.vertexCount(); vertex++) {
            graph.forEachOutgoing(vertex, (to, weight) -> {
                if (weight < 0) {
                    throw new IllegalArgumentException("веса рёбер должны быть неотрицательными");
                }
            });
        }
    }

    private record Entry(int vertex, long distance) {
    }
}
