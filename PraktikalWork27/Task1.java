package PraktikalWork27;
public final class Task1 {
    private Task1() {
    }
    public static void main(String[] args) {
        hashtab<String> dictionary = new hashtab<String>();
        dictionary.hashtabInit();
        dictionary.hashtabAdd("Java", "Язык программирования");
        System.out.println("Индекс ключа Java: " + dictionary.hashtabHash("Java"));
        System.out.println("Поиск Java: " + dictionary.hashtabLookup("Java"));
        System.out.println("Удалено: " + dictionary.hashtabDelete("Java"));
        System.out.println("После удаления: " + dictionary.hashtabLookup("Java"));
    }
}