package JustWain.Task3;

import java.util.function.Consumer;

public interface EdgeGraph extends Graph {

    void forEachEdge(Consumer<WeightedEdge> consumer);

}
