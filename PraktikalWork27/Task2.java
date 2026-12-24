package PraktikalWork27;
import java.util.Map;
import java.util.TreeMap;
public final class Task2 {
    private Task2() {
    }
    public static hashtab<String> createDictionary() {
        hashtab<String> dictionary = new hashtab<String>();
        dictionary.hashtabAdd("Java", "Язык программирования");
        dictionary.hashtabAdd("Class", "Описание объектов");
        dictionary.hashtabAdd("Object", "Экземпляр класса");
        dictionary.hashtabAdd("Method", "Действие объекта или класса");
        dictionary.hashtabAdd("Field", "Данные объекта или класса");
        dictionary.hashtabAdd("Interface", "Контракт поведения");
        dictionary.hashtabAdd("List", "Упорядоченная коллекция");
        dictionary.hashtabAdd("Set", "Коллекция уникальных элементов");
        dictionary.hashtabAdd("Map", "Пары ключ-значение");
        dictionary.hashtabAdd("Queue", "Очередь элементов");
        return dictionary;
    }
    public static void main(String[] args) {
        hashtab<String> dictionary = createDictionary();
        System.out.println("Количество записей: " + dictionary.size());
        Map<String, String> sorted = new TreeMap<String, String>(dictionary.entries());
        for (Map.Entry<String, String> entry : sorted.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}