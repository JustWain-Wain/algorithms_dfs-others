package JustWain.Task3;

public record ForestResult(long[] componentCosts, long totalCost) {

    public ForestResult {
        componentCosts = componentCosts.clone();
    }

    @Override
    public long[] componentCosts() {
        return componentCosts.clone();
    }

    public int treeCount() {
        return componentCosts.length;
    }
}
