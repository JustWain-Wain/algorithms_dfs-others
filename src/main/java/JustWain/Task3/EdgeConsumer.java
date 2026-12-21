package JustWain.Task3;

@FunctionalInterface
public interface EdgeConsumer {

    void accept(int to, long weight);

}
