package JustWain.Task1;


public final class IntStack {

    private int[] data = new int[16];
    private int size;

    public boolean isEmpty() {
        return size == 0;
    }

    public void push(int value) {
        if (size == data.length) {
            grow();
        }
        data[size] = value;
        size++;
    }

    public int pop() {
        if (size == 0) {
            throw new IllegalStateException("stack is empty");
        }
        size--;
        return data[size];
    }

    private void grow() {
        int[] bigger = new int[data.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = data[i];
        }
        data = bigger;
    }
}
