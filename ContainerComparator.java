import java.util.Arrays;
import java.util.Comparator;

// Компаратор для об'єктів абстрактного класу Container (Bubble і Choice разом).
// Порядок: норма -> назва типу (Bubble раніше Choice) -> вміст масиву.
public class ContainerComparator implements Comparator<Container> {
    @Override
    public int compare(Container a, Container b) {
        int c = Double.compare(a.norma(), b.norma());
        if (c != 0) return c;
        c = a.getClass().getSimpleName().compareTo(b.getClass().getSimpleName());
        if (c != 0) return c;
        return Arrays.compare(a.getData(), b.getData());
    }
}