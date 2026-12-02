import java.util.Arrays;

// Похідний клас Choice: сортування вибором максимального, норма = середнє арифметичне
public class Choice extends Container implements Comparable<Choice> {
    private int comparisonsCount;   // власне поле: кількість порівнянь

    public Choice(double[] data) {
        super(data);
        this.comparisonsCount = 0;
    }

    // Сортування за зростанням: максимальний елемент ставимо в кінець невідсортованої частини
    @Override
    public void sort() {
        comparisonsCount = 0;
        for (int end = data.length - 1; end > 0; end--) {
            int maxIdx = 0;
            for (int j = 1; j <= end; j++) {
                comparisonsCount++;
                if (data[j] > data[maxIdx]) {
                    maxIdx = j;
                }
            }
            double tmp = data[maxIdx];
            data[maxIdx] = data[end];
            data[end] = tmp;
        }
    }

    // Середнє арифметичне всіх елементів
    @Override
    public double norma() {
        if (data.length == 0) return 0;
        double sum = 0;
        for (double x : data) {
            sum += x;
        }
        return sum / data.length;
    }

    // Порівняння записів Choice: за середнім арифметичним,
    // далі за кількістю елементів, далі за вмістом масиву
    @Override
    public int compareTo(Choice other) {
        int c = Double.compare(this.norma(), other.norma());
        if (c != 0) return c;
        c = Integer.compare(this.data.length, other.data.length);
        if (c != 0) return c;
        return Arrays.compare(this.data, other.data);
    }

    @Override
    public String toString() {
        return "Choice " + Arrays.toString(data) + ", норма = " + norma()
                + ", кількість порівнянь: " + comparisonsCount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Choice other = (Choice) obj;
        return Arrays.equals(this.data, other.data);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(data);
    }
}