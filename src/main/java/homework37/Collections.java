package homework37;

import java.util.*;

public class Collections {

    /**
     * Метод повертає новий список, у якому залишено лише перше входження кожного елемента.
     * Порядок елементів зберігається.
     * Приклад:
     * [3, 2, 4, 2, 3, 4, 5, 6] -> [3, 2, 4, 5, 6]
     */
    public static List<Integer> keepFirstOccurrences(List<Integer> numbers) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> seen = new HashSet<>(); // тут запам'ятовуємо, що вже зустрічали

        for (Integer n : numbers) {
            if (!seen.contains(n)) {
                seen.add(n);      // позначаємо, що число вже було
                result.add(n);    // додаємо тільки перше входження
            }
        }
        return result;
    }

    /**
     * Метод об'єднує дві мапи.
     * Якщо ключ є в обох — значення додаються.
     * Якщо ключ є лише в одній — переноситься значення.
     * Приклад:
     * {"a"->3, "c"->4} + {"b"->2, "c"->3} = {"a"->3, "b"->2, "c"->7}
     */
    public static Map<String, Integer> mergeMaps(Map<String, Integer> map1, Map<String, Integer> map2) {
        Map<String, Integer> result = new HashMap<>();

        // Спочатку додаємо всі пари з map1
        for (Map.Entry<String, Integer> entry : map1.entrySet()) {
            result.put(entry.getKey(), entry.getValue());
        }

        // Тепер додаємо пари з map2
        for (Map.Entry<String, Integer> entry : map2.entrySet()) {
            String key = entry.getKey();
            Integer value = entry.getValue();

            // Якщо ключ уже є — додаємо значення
            result.put(key, result.getOrDefault(key, 0) + value);
        }

        return result;
    }

    // Пример тестування:
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 2, 4, 2, 3, 4, 5, 6);
        System.out.println(keepFirstOccurrences(numbers));

        Map<String, Integer> m1 = Map.of("a", 3, "c", 4);
        Map<String, Integer> m2 = Map.of("b", 2, "c", 3);
        System.out.println(mergeMaps(m1, m2));
    }
}
