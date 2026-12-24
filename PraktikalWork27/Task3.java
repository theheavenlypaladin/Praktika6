package PraktikalWork27;
public final class Task3 {
    private Task3() {
    }
    public static void main(String[] args) {
        hashtab<String> dictionary = Task2.createDictionary();
        System.out.println("Поиск Map: " + dictionary.hashtabLookup("Map"));
        System.out.println("Удаление Map: " + dictionary.hashtabDelete("Map"));
        System.out.println("Повторный поиск Map: " + dictionary.hashtabLookup("Map"));
        System.out.println("Осталось записей: " + dictionary.size());
    }
}