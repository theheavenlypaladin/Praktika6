package PraktikalWork28;
import java.util.Map;
import java.util.TreeMap;
public final class Task3 {
    private Task3() {
    }
    public static DoubleHashTable<String> createTable() {
        DoubleHashTable<String> table = new DoubleHashTable<String>();
        table.put(1.25, "Первое значение");
        table.put(2.5, "Второе значение");
        table.put(-3.75, "Отрицательный ключ");
        table.put(0.0, "Положительный ноль");
        table.put(-0.0, "Отрицательный ноль");
        table.put(10.01, "Дробный ключ");
        table.put(42.125, "Ещё одна запись");
        table.put(0.1, "Одна десятая");
        table.put(100.5, "Большой ключ");
        table.put(-0.5, "Минус половина");
        return table;
    }
    public static void main(String[] args) {
        DoubleHashTable<String> table = createTable();
        Map<Double, String> sorted = new TreeMap<Double, String>(table.entries());
        for (Map.Entry<Double, String> entry : sorted.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        System.out.println("Поиск 2.5: " + table.get(2.5));
        System.out.println("Удалено: " + table.remove(2.5));
        System.out.println("После удаления: " + table.get(2.5));
        System.out.println("Осталось записей: " + table.size());
    }
}