package JustWain.Task4;

@FunctionalInterface
public interface EdgeConsumer {

    void accept(int to, long weight);

}
