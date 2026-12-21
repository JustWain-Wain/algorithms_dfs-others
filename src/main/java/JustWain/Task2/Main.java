package JustWain.Task2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Задача: найти стоимость кратчайшего маршрута от s до t и стоимость второго
 * по возрастанию различного маршрута (маршруты различаются последовательностью
 * рёбер; веса неотрицательны).
 *
 * Формат входа:
 *   n m s t
 *   m строк "u v w"  (ориентированные рёбра)
 *
 * Формат выхода:
 *   first=<стоимость> second=<стоимость или -1>
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        try {
            run();
        } catch (IOException | RuntimeException error) {
            System.err.println("Ошибка входных данных: " + error.getMessage());
        }
    }

    private static void run() throws IOException {
        long[] values = readAllNumbers();
        int position = 0;

        require(values.length - position >= 4, "ожидалось: n m s t");
        int n = asInt(values[position++], "n");
        int m = asInt(values[position++], "m");
        int source = asInt(values[position++], "s");
        int target = asInt(values[position++], "t");

        require(n >= 0, "n не может быть отрицательным");
        require(m >= 0, "m не может быть отрицательным");
        require(source >= 0 && source < n, "s вне диапазона вершин: " + source);
        require(target >= 0 && target < n, "t вне диапазона вершин: " + target);

        Graph graph = new AdjacencyListGraph(n, true);
        for (int edge = 1; edge <= m; edge++) {
            require(values.length - position >= 3, "ожидалось ребро #" + edge);
            int from = asInt(values[position++], "u");
            int to = asInt(values[position++], "v");
            long weight = values[position++];
            require(weight >= 0, "вес ребра #" + edge + " не может быть отрицательным");
            graph.addEdge(from, to, weight);
        }

        PathCosts costs = SecondShortestPaths.search(graph, source, target);
        System.out.println("first=" + costs.first() + " second=" + costs.second());
    }

    private static int asInt(long value, String name) {
        if (value < Integer.MIN_VALUE || value > Integer.MAX_VALUE) {
            throw new IllegalArgumentException(name + " вне диапазона int: " + value);
        }
        return (int) value;
    }

    private static long[] readAllNumbers() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder text = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            text.append(line).append(' ');
        }

        String trimmed = text.toString().trim();
        if (trimmed.isEmpty()) {
            return new long[0];
        }

        String[] tokens = trimmed.split("\\s+");
        long[] values = new long[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            values[i] = Long.parseLong(tokens[i]);
        }
        return values;
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message);
        }
    }
}
