package JustWain.Task2;

public record PathCosts(long first, long second) {

    public boolean hasSecond() {
        return second >= 0;
    }
}
