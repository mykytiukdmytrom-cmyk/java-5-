import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

// Завдання 1: керування записами (Bubble, Choice) з файлів і колекцій ArrayList
public class Task1 {

    public static void main(String[] args) {
        String bubbleFile = args.length > 0 ? args[0] : "bubble.txt";
        String choiceFile = args.length > 1 ? args[1] : "choice.txt";
        String outFile = args.length > 2 ? args[2] : "sorted.txt";

        // 1. Читання з файлів у колекції відповідного типу
        ArrayList<Bubble> bubbles = new ArrayList<>();
        ArrayList<Choice> choices = new ArrayList<>();
        try {
            for (double[] rec : readRecords(bubbleFile)) {
                bubbles.add(new Bubble(rec));
            }
            for (double[] rec : readRecords(choiceFile)) {
                choices.add(new Choice(rec));
            }
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
            return;
        }

        System.out.println("Прочитані дані ");
        print("Bubble (" + bubbleFile + ")", bubbles);
        print("Choice (" + choiceFile + ")", choices);

        // 2. Сортування через Collections.sort() (за Comparable)
        Collections.sort(bubbles);
        Collections.sort(choices);
        System.out.println("\n Після Collections.sort() ");
        print("Bubble", bubbles);
        print("Choice", choices);

        // 3. Додавання по одному запису з клавіатури
        Scanner sc = new Scanner(System.in);
        System.out.println("\nДодавання записів з клавіатури ");
        double[] b = readFromKeyboard(sc, "Bubble");
        if (b != null) bubbles.add(new Bubble(b));
        double[] c = readFromKeyboard(sc, "Choice");
        if (c != null) choices.add(new Choice(c));

        Collections.sort(bubbles);
        Collections.sort(choices);
        System.out.println("\nПісля додавання та повторного сортування ");
        print("Bubble", bubbles);
        print("Choice", choices);

        // 4. Спільний ArrayList на основі абстрактного класу Container
        ArrayList<Container> all = new ArrayList<>();
        all.addAll(bubbles);
        all.addAll(choices);
        System.out.println("\n Спільний ArrayList<Container> (до сортування)");
        print("Container", all);

        // 5. Сортування за допомогою Comparator
        Collections.sort(all, new ContainerComparator());
        System.out.println("\nПісля Collections.sort(all, new ContainerComparator()) ");
        print("Container", all);

        // 6. Запис відсортованого ArrayList у файл
        try {
            List<String> lines = new ArrayList<>();
            for (Container item : all) {
                lines.add(item.toRecord());
            }
            Files.write(Paths.get(outFile), lines, StandardCharsets.UTF_8);
            System.out.println("\nВідсортований список записано у файл: " + outFile);
        } catch (IOException e) {
            System.out.println("Помилка запису файлу: " + e.getMessage());
        }
    }

    // Один рядок файлу = один запис: числа через пробіл. Порожні рядки та # ігноруються.
    private static List<double[]> readRecords(String fileName) throws IOException {
        List<double[]> result = new ArrayList<>();
        List<String> lines = Files.readAllLines(Paths.get(fileName), StandardCharsets.UTF_8);
        int lineNo = 0;
        for (String line : lines) {
            lineNo++;
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            try {
                result.add(parseNumbers(line));
            } catch (NumberFormatException e) {
                throw new IOException(fileName + ", рядок " + lineNo + ": некоректне число");
            }
        }
        return result;
    }

    private static double[] parseNumbers(String line) {
        String[] parts = line.trim().split("\\s+");
        double[] arr = new double[parts.length];
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Double.parseDouble(parts[i]);
        }
        return arr;
    }

    // Читання запису з клавіатури (повторює запит при помилці, null - кінець вводу)
    private static double[] readFromKeyboard(Scanner sc, String type) {
        while (true) {
            System.out.print("Введіть запис для " + type + " (числа через пробіл): ");
            if (!sc.hasNextLine()) return null;
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Порожній рядок, спробуйте ще раз.");
                continue;
            }
            try {
                return parseNumbers(line);
            } catch (NumberFormatException e) {
                System.out.println("Некоректне число, спробуйте ще раз.");
            }
        }
    }

    private static void print(String title, List<? extends Container> list) {
        System.out.println("-- " + title + " --");
        int i = 1;
        for (Container item : list) {
            System.out.println("  " + (i++) + ". " + item);
        }
    }
}