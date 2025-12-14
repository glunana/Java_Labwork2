/**
 * Record-клас для зберігання результатів статистичного аналізу.
 *
 * @param min    Мінімальне значення.
 * @param max    Максимальне значення.
 * @param mean   Середнє арифметичне значення.
 * @param stdDev Стандартне відхилення (середньоквадратичне відхилення).
 */
public record CreatureStats(
        double min,
        double max,
        double mean,
        double stdDev
) {
    /**
     * Повертає відформатований рядок зі статистичними даними.
     *
     * @return Рядок у форматі "Stats[min=..., max=..., ...]" з округленням до 2 знаків.
     */
    @Override
    public String toString() {
        return String.format(
                "Stats[min=%.2f, max=%.2f, mean=%.2f, stdDev=%.2f]",
                min, max, mean, stdDev
        );
    }
}