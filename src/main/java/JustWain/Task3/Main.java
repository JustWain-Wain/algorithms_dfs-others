package JustWain.Task3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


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

        require(values.length - position >= 2, "ожидалось: n m");
        int n = asInt(values[position++], "n");
        int m = asInt(values[position++], "m");
        require(n >= 0, "n не может быть отрицательным");
        require(m >= 0, "m не может быть отрицательным");

        EdgeGraph graph = new EdgeListGraph(n, false);
        for (int edge = 1; edge <= m; edge++) {
            require(values.length - position >= 3, "ожидалось ребро #" + edge);
            int from = asInt(values[position++], "u");
            int to = asInt(values[position++], "v");
            long weight = values[position++];
            graph.addEdge(from, to, weight);
        }

        ForestResult result = Kruskal.minimumSpanningForest(graph);
        long[] costs = result.componentCosts();

        StringBuilder output = new StringBuilder("componentCosts=");
        for (int i = 0; i < costs.length; i++) {
            if (i > 0) {
                output.append(' ');
            }
            output.append(costs[i]);
        }
        output.append(" total=").append(result.totalCost());
        System.out.println(output);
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
