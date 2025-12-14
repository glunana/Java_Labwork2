import java.util.List;
import java.util.stream.Stream;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Головний клас програми, що демонструє роботу з Stream API.
 * Виконує генерацію, фільтрацію, статистичний аналіз та пошук викидів.
 */
public class Main {

    /**
     * Точка входу в програму.
     *
     * @param args Аргументи командного рядка (не використовуються).
     */
    public static void main(String[] args) {
        CreatureGenerator generator = new CreatureGenerator();

        // Параметри згідно з варіантом завдання
        String typeToSkip = "Witch";
        int skipCount = 5;
        int totalLimit = 500;

        System.out.println("Генеруємо список...");

        // --- Завдання 3 та 4: Генерація та Custom Gatherer ---
        List<ChthonicCreature> resultList = Stream.generate(generator)
                // Використовуємо кастомний Gatherer для пропуску перших N елементів певного типу
                .gather(CreatureGatherers.skipFirstByType(typeToSkip, skipCount))
                .limit(totalLimit)
                .toList();

        System.out.println("Список згенеровано. Розмір: " + resultList.size());

        // Вивід перших 5 елементів для перевірки
        resultList.stream().limit(5).forEach(System.out::println);

        // --- Завдання 5: Групування за видом (вік > 200 років) ---
        System.out.println("\n=== Завдання 5: Групування за видом (вік > 200 років) ===");

        var groupedMap = resultList.stream()
                .filter(c -> c.getYearsSinceFirstMention() > 200)
                .collect(Collectors.groupingBy(ChthonicCreature::type));

        groupedMap.forEach((type, list) ->
                System.out.println(type + ": " + list.size() + " шт.")
        );

        // --- Завдання 6: Статистика через Custom Collector ---
        System.out.println("\n=== Завдання 6: Статистика по силі атаки (весь список) ===");

        CreatureStats stats = resultList.stream()
                .collect(StatsCollector.toStats());

        System.out.println("Статистика сили атаки: " + stats);

        // --- Завдання 7: Аналіз викидів (Outliers) ---
        System.out.println("\n=== Завдання 7: Аналіз викидів ===");

        // Крок 1: Отримуємо відсортований масив значень сили для розрахунку квартилів
        double[] sortedPowers = resultList.stream()
                .mapToDouble(ChthonicCreature::attackPower)
                .sorted()
                .toArray();

        // Крок 2: Розрахунок IQR (Interquartile Range)
        double q1 = sortedPowers[(int) (sortedPowers.length * 0.25)];
        double q3 = sortedPowers[(int) (sortedPowers.length * 0.75)];
        double iqr = q3 - q1;

        double lowerFence = q1 - 1.5 * iqr;
        double upperFence = q3 + 1.5 * iqr;

        System.out.printf("Q1: %.2f, Q3: %.2f, IQR: %.2f\n", q1, q3, iqr);
        System.out.printf("Межі нормальних значень: [%.2f; %.2f]\n", lowerFence, upperFence);

        // Крок 3: Групування на 'data' та 'outliers'
        Map<String, Long> outliersMap = resultList.stream()
                .collect(Collectors.groupingBy(
                        c -> {
                            double p = c.attackPower();
                            if (p < lowerFence || p > upperFence) {
                                return "outliers";
                            } else {
                                return "data";
                            }
                        },
                        Collectors.counting()
                ));

        System.out.println("Результат: " + outliersMap);
    }
}