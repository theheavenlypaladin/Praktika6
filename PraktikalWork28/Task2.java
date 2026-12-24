package PraktikalWork28;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
public final class Task2 {
    private Task2() {
    }
    public static HashMap<String, String> createMap() {
        HashMap<String, String> people = new HashMap<String, String>();
        people.put("Иванов", "Иван");
        people.put("Петров", "Пётр");
        people.put("Сидоров", "Иван");
        people.put("Смирнов", "Алексей");
        people.put("Кузнецов", "Пётр");
        people.put("Попов", "Максим");
        people.put("Васильев", "Иван");
        people.put("Соколов", "Алексей");
        people.put("Михайлов", "Андрей");
        people.put("Новиков", "Дмитрий");
        return people;
    }
    public static int getSameFirstNameCount(Map<String, String> people, String firstName) {
        Objects.requireNonNull(people, "Словарь не должен быть null.");
        int count = 0;
        for (String value : people.values()) {
            if (Objects.equals(value, firstName)) {
                count++;
            }
        }
        return count;
    }
    public static int getSameLastNameCount(Map<String, String> people, String lastName) {
        Objects.requireNonNull(people, "Словарь не должен быть null.");
        int count = 0;
        for (String key : people.keySet()) {
            if (Objects.equals(key, lastName)) {
                count++;
            }
        }
        return count;
    }
    public static int getSameFirstNameCount() {
        Map<String, String> people = createMap();
        Map<String, Integer> frequencies = new HashMap<String, Integer>();
        for (String name : people.values()) {
            Integer count = frequencies.get(name);
            frequencies.put(name, count == null ? 1 : count + 1);
        }
        int result = 0;
        for (int count : frequencies.values()) {
            if (count > 1) {
                result += count;
            }
        }
        return result;
    }
    public static int getSameLastNameCount() {
        return 0;
    }
    public static void main(String[] args) {
        HashMap<String, String> people = createMap();
        if (people.size() != 10
                || getSameFirstNameCount(people, "Иван") != 3
                || getSameLastNameCount(people, "Иванов") != 1
                || getSameFirstNameCount() != 7
                || getSameLastNameCount() != 0) {
            throw new IllegalStateException("Неверный результат задания 28.2.");
        }
    }
}