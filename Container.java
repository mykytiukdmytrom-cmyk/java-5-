import java.util.Arrays;

// Абстрактний базовий клас Container
public abstract class Container {
    protected double[] data;   // елементи контейнера (спільне поле для всіх похідних класів)

    public Container(double[] data) {
        this.data = Arrays.copyOf(data, data.length);
    }

    // Сортування елементів контейнера
    public abstract void sort();

    // Обробка елементів контейнера
    public abstract double norma();

    public double[] getData() {
        return data;
    }

    // Запис для збереження у файл: "<Тип>: 1 2 3"
    public String toRecord() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName()).append(":");
        for (double x : data) {
            sb.append(' ').append(fmt(x));
        }
        return sb.toString();
    }

    private static String fmt(double x) {
        if (x == Math.rint(x) && !Double.isInfinite(x)) {
            return String.valueOf((long) x);   // 5.0 -> 5
        }
        return String.valueOf(x);
    }
}