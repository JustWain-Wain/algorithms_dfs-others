package JustWain.Task2;

/**
 * Стоимости двух самых дешёвых различных маршрутов от s до t.
 * Значение -1 означает, что маршрута не существует (веса неотрицательны,
 * поэтому настоящая стоимость всегда >= 0).
 */
public record PathCosts(long first, long second) {

    public boolean hasSecond() {
        return second >= 0;
    }
}
