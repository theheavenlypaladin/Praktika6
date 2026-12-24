package PraktikalWork28;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
public final class Task1 {
    private Task1() {
    }
    public static TreeSet<String> convert(HashSet<String> source) {
        return new TreeSet<String>(source);
    }
    public static HashSet<String> createSet() {
        return new HashSet<String>(Arrays.asList("geeks", "practice", "contribute", "ide"));
    }
    public static void main(String[] args) {
        HashSet<String> original = createSet();
        Set<String> sorted = convert(original);
        System.out.println("Исходный HashSet: " + original);
        System.out.println("TreeSet по возрастанию: " + sorted);
        System.out.println("Исходное множество сохранено: " + original);
    }
}