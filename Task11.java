import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

// Варіант 11: ввести рядки з файлу в ArrayList і відсортувати їх методом Collections.sort()
public class Task11 {

    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "strings.txt";

        ArrayList<String> list = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Paths.get(fileName), StandardCharsets.UTF_8)) {
                if (!line.trim().isEmpty()) {
                    list.add(line.trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
            return;
        }

        System.out.println("Рядки з файлу " + fileName + " ");
        print(list);

        // Основне сортування: Collections.sort() - природний порядок String (за кодами символів)
        Collections.sort(list);
        System.out.println("\nCollections.sort(list) ");
        print(list);

        // Додатково: сортування за українським алфавітом (є, і, ї, ґ стають на свої місця)
        Collections.sort(list, Collator.getInstance(Locale.forLanguageTag("uk-UA")));
        System.out.println("\nCollections.sort(list, Collator uk_UA) ");
        print(list);
    }

    private static void print(List<String> list) {
        for (String s : list) {
            System.out.println("  " + s);
        }
    }
}