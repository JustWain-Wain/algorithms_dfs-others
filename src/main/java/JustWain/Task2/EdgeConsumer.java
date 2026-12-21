package JustWain.Task2;

@FunctionalInterface
public interface EdgeConsumer {

    void accept(int to, long weight);

}
