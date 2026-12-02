import java.util.Arrays;

// Похідний клас Bubble: бульбашкове сортування, норма = sqrt(сума елементів)
public class Bubble extends Container implements Comparable<Bubble> {
    private int swapsCount;    // власне поле: кількість обмінів під час сортування

    public Bubble(double[] data) {
        super(data);
        this.swapsCount = 0;
    }

    @Override
    public void sort() {
        swapsCount = 0;
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (data[j] > data[j + 1]) {
                    double tmp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = tmp;
                    swapsCount++;
                }
            }
        }
    }

    // Квадратний корінь із суми елементів
    @Override
    public double norma() {
        double sum = 0;
        for (double x : data) {
            sum += x;
        }
        return Math.sqrt(sum);
    }

    // Порівняння записів Bubble: спочатку за нормою (sqrt суми),
    // за рівності норм - за вмістом масиву (лексикографічно)
    @Override
    public int compareTo(Bubble other) {
        int c = Double.compare(this.norma(), other.norma());
        if (c != 0) return c;
        return Arrays.compare(this.data, other.data);
    }

    @Override
    public String toString() {
        return "Bubble " + Arrays.toString(data) + ", норма = " + norma()
                + ", кількість обмінів: " + swapsCount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Bubble other = (Bubble) obj;
        return Arrays.equals(this.data, other.data);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(data);
    }
}