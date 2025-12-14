import java.util.stream.Gatherer;

/**
 * Утилітний клас, що містить фабричні методи для створення кастомних {@link Gatherer}.
 * Використовується для маніпуляцій з потоком даних, які важко реалізувати стандартними методами.
 */
public class CreatureGatherers {

    /**
     * Внутрішній клас для зберігання стану Gatherer-а (кількості пропущених елементів).
     */
    static class SkipState {
        int skippedCount = 0;
    }

    /**
     * Створює Gatherer, який пропускає перші `count` елементів зазначеного типу `typeToSkip`.
     * Усі інші елементи (іншого типу або після вичерпання ліміту пропуску) передаються далі.
     *
     * @param typeToSkip Тип істоти, яку потрібно ігнорувати.
     * @param count      Кількість елементів цього типу для пропуску.
     * @return Екземпляр {@link Gatherer} для використання у stream.gather().
     */
    public static Gatherer<ChthonicCreature, ?, ChthonicCreature> skipFirstByType(String typeToSkip, int count) {
        return Gatherer.ofSequential(
                // Ініціалізатор стану
                SkipState::new,

                // Інтегратор (логіка обробки кожного елемента)
                (state, element, downstream) -> {
                    if (element.type().equals(typeToSkip) && state.skippedCount < count) {
                        state.skippedCount++;
                        // true означає "продовжити обробку", але ми не викликаємо downstream.push,
                        // тому елемент відкидається.
                        return true;
                    }

                    // Передаємо елемент далі по ланцюжку
                    return downstream.push(element);
                }
        );
    }
}