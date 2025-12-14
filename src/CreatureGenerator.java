import java.time.LocalDate;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;

/**
 * Генератор об'єктів {@link ChthonicCreature}.
 * Реалізує інтерфейс {@link Supplier} для використання у {@link java.util.stream.Stream#generate}.
 * Генерує випадкові, але реалістичні дані для полів істоти.
 */
public class CreatureGenerator implements Supplier<ChthonicCreature> {

    private static final String[] NAMES = {
            "Cthulhu", "Azathoth", "Dagon", "Yig", "Nyarlathotep",
            "Dracula", "Nosferatu", "Baba Yaga", "Viy", "Wendigo"
    };

    private static final String[] TYPES = {
            "Ancient One", "Vampire", "Spirit", "Demon", "Ghoul", "Witch"
    };

    private final Random random = new Random();

    /**
     * Створює новий екземпляр {@link ChthonicCreature} з випадковими параметрами.
     *
     * @return Новий об'єкт ChthonicCreature.
     */
    @Override
    public ChthonicCreature get() {
        String name = NAMES[random.nextInt(NAMES.length)];
        String type = TYPES[random.nextInt(TYPES.length)];

        // Генерація випадкової дати між 1000 та 2000 роками
        long minDay = LocalDate.of(1000, 1, 1).toEpochDay();
        long maxDay = LocalDate.of(2000, 1, 1).toEpochDay();
        long randomDay = ThreadLocalRandom.current().nextLong(minDay, maxDay);
        LocalDate date = LocalDate.ofEpochDay(randomDay);

        // Сила атаки від 1 до 1000
        int power = random.nextInt(1000) + 1;

        return new ChthonicCreature(name, type, date, power);
    }
}