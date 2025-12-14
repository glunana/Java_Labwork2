import java.util.stream.Collector;

/**
 * Клас-утиліта, що надає кастомний {@link Collector} для збору статистичних даних.
 * Дозволяє за один прохід по стріму обчислити мінімум, максимум, середнє та стандартне відхилення.
 */
public class StatsCollector {

    /**
     * Внутрішній клас-акумулятор, що зберігає проміжні результати обчислень.
     */
    private static class Accumulator {
        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;
        double sum = 0;
        double sumSq = 0; // Сума квадратів значень (для розрахунку дисперсії)
        long count = 0;

        /**
         * Додає нове значення до акумулятора.
         * @param value Числове значення (наприклад, сила атаки).
         */
        void add(double value) {
            if (value < min) min = value;
            if (value > max) max = value;
            sum += value;
            sumSq += value * value;
            count++;
        }

        /**
         * Об'єднує поточний акумулятор з іншим (для підтримки паралельних стрімів).
         * @param other Інший акумулятор.
         * @return Об'єднаний акумулятор.
         */
        Accumulator merge(Accumulator other) {
            if (other.min < min) min = other.min;
            if (other.max > max) max = other.max;
            sum += other.sum;
            sumSq += other.sumSq;
            count += other.count;
            return this;
        }

        /**
         * Фіналізує обчислення та створює об'єкт статистики.
         * @return Об'єкт {@link CreatureStats} з результатами.
         */
        CreatureStats finish() {
            if (count == 0) return new CreatureStats(0, 0, 0, 0);

            double mean = sum / count;
            // Формула дисперсії: E[X^2] - (E[X])^2
            double variance = (sumSq / count) - (mean * mean);
            // Math.max(0, ...) використовується для уникнення NaN через похибки float при variance ~ 0
            double stdDev = Math.sqrt(Math.max(0, variance));

            return new CreatureStats(min, max, mean, stdDev);
        }
    }

    /**
     * Створює колектор, який збирає статистику по полю `attackPower` об'єктів {@link ChthonicCreature}.
     *
     * @return Collector, що перетворює потік істот у об'єкт {@link CreatureStats}.
     */
    public static Collector<ChthonicCreature, ?, CreatureStats> toStats() {
        return Collector.of(
                Accumulator::new,
                (acc, cr) -> acc.add(cr.attackPower()),
                Accumulator::merge,
                Accumulator::finish
        );
    }
}