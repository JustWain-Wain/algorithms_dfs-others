package JustWain.Task1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public final class Main {

    private Main() {}

    public static void main(String[] args) {
        try {
            run();
        } catch (IOException | RuntimeException error) {
            System.err.println("Ошибка входных данных: " + error.getMessage());
        }
    }

    private static void run() throws IOException {
        int[] values = readAllIntegers();
        int position = 0;

        require(values.length - position >= 2, "ожидалось: n m");
        int n = values[position++];
        int m = values[position++];
        require(n >= 0, "n не может быть отрицательным");
        require(m >= 0, "m не может быть отрицательным");

        Graph graph = new AdjacencyListGraph(n, false);
        for (int edge = 1; edge <= m; edge++) {
            require(values.length - position >= 2, "ожидалось ребро #" + edge);
            int from = values[position++];
            int to = values[position++];
            graph.addEdge(from, to, 1);
        }

        require(values.length - position >= 1, "ожидалось k");
        int k = values[position++];
        require(k >= 0, "k не может быть отрицательным");
        require(values.length - position >= k, "ожидалось " + k + " стартовых вершин");

        int[] starts = new int[k];
        for (int i = 0; i < k; i++) {
            starts[i] = values[position++];
        }

        StringBuilder output = new StringBuilder();
        for (int start : starts) {
            boolean[] reachable = DFS.reachableFrom(graph, start);
            appendSortedByNumber(output, reachable);
        }
        System.out.print(output);
    }


    private static void appendSortedByNumber(StringBuilder output, boolean[] reachable) {
        boolean first = true;
        for (int vertex = 0; vertex < reachable.length; vertex++) {
            if (!reachable[vertex]) {
                continue;
            }
            if (!first) {
                output.append(' ');
            }
            output.append(vertex);
            first = false;
        }
        output.append('\n');
    }


    private static int[] readAllIntegers() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder text = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            text.append(line).append(' ');
        }

        String trimmed = text.toString().trim();
        if (trimmed.isEmpty()) {
            return new int[0];
        }

        String[] tokens = trimmed.split("\\s+");
        int[] values = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            values[i] = Integer.parseInt(tokens[i]);
        }
        return values;
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message);
        }
    }
}
