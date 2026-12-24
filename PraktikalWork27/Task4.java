package PraktikalWork27;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.NavigableSet;
import java.util.PriorityQueue;
import java.util.TreeSet;
public final class Task4 {
    private Task4() {
    }
    public static final class SetPriorityQueue {
        private final NavigableSet<Integer> elements = new TreeSet<Integer>();
        public boolean add(int value) {
            return elements.add(value);
        }
        public Integer poll() {
            return elements.pollFirst();
        }
        public Integer peek() {
            return elements.isEmpty() ? null : elements.first();
        }
        public int remove() {
            Integer value = poll();
            if (value == null) {
                throw new NoSuchElementException("Очередь пуста.");
            }
            return value;
        }
        public int size() {
            return elements.size();
        }
        public NavigableSet<Integer> snapshot() {
            return new TreeSet<Integer>(elements);
        }
    }
    public static Integer[] initialValues() {
        return new Integer[]{42, 7, 19, 3, 25, 11, 1, 30, 16, 5};
    }
    public static SetPriorityQueue createQueue() {
        SetPriorityQueue queue = new SetPriorityQueue();
        for (int value : initialValues()) {
            queue.add(value);
        }
        return queue;
    }
    public static void main(String[] args) {
        SetPriorityQueue queue = createQueue();
        System.out.println("Очередь на TreeSet: " + queue.snapshot());
        for (int i = 0; i < 3; i++) {
            System.out.println("Извлечено: " + queue.poll());
        }
        System.out.println("Осталось: " + queue.snapshot());
        PriorityQueue<Integer> standard = new PriorityQueue<Integer>(Arrays.asList(initialValues()));
        System.out.println("PriorityQueue: " + standard.poll() + ", " + standard.poll() + ", " + standard.poll());
    }
}