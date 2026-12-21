package JustWain.Task4;

public record OrderResult(int[] order, int afterX) {

    public OrderResult {
        order = order.clone();
    }

    @Override
    public int[] order() {
        return order.clone();
    }

    public int size() {
        return order.length;
    }
}
