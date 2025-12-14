import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Record-клас, що представляє сутність доменної області "Хтонічні істоти".
 * Використовується для зберігання незмінних даних про істоту.
 *
 * @param name             Ім'я істоти.
 * @param type             Вид істоти.
 * @param firstMentionDate Дата першої згадки в літературі.
 * @param attackPower      Сила атаки.
 */
public record ChthonicCreature(
        String name,
        String type,
        LocalDate firstMentionDate,
        int attackPower
) {

    /**
     * Обчислює кількість повних років, що пройшли з моменту першої згадки до сьогодення.
     * Використовується як Параметр Б для фільтрації.
     *
     * @return Кількість років (long).
     */
    public long getYearsSinceFirstMention() {
        return ChronoUnit.YEARS.between(firstMentionDate, LocalDate.now());
    }

    /**
     * Повертає рядкове представлення об'єкта.
     *
     * @return Рядок з інформацією про ім'я, тип, вік та силу.
     */
    @Override
    public String toString() {
        return "Creature{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", years=" + getYearsSinceFirstMention() +
                ", power=" + attackPower +
                '}';
    }
}