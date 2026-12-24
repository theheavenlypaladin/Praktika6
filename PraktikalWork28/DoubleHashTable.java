package PraktikalWork28;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
public final class DoubleHashTable<V> {
    private static final double LOAD_FACTOR = 0.75;
    private final int initialCapacity;
    private Node<V>[] buckets;
    private int size;
    private static final class Node<V> {
        private final double key;
        private V value;
        private Node<V> next;
        private Node(double key, V value, Node<V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
    public DoubleHashTable() {
        this(16);
    }
    public DoubleHashTable(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Размер таблицы должен быть положительным.");
        }
        initialCapacity = capacity;
        clear();
    }
    private static boolean sameKey(double a, double b) {
        return Double.doubleToLongBits(a) == Double.doubleToLongBits(b);
    }
    public int hash(double key) {
        long bits = Double.doubleToLongBits(key);
        int hash = (int) (bits ^ (bits >>> 32));
        hash ^= hash >>> 16;
        return Math.floorMod(hash, buckets.length);
    }
    public V put(double key, V value) {
        Objects.requireNonNull(value, "Значение не должно быть null.");
        int index = hash(key);
        for (Node<V> node = buckets[index]; node != null; node = node.next) {
            if (sameKey(node.key, key)) {
                V previous = node.value;
                node.value = value;
                return previous;
            }
        }
        if (size + 1 > buckets.length * LOAD_FACTOR) {
            resize();
            index = hash(key);
        }
        buckets[index] = new Node<V>(key, value, buckets[index]);
        size++;
        return null;
    }
    public V get(double key) {
        int index = hash(key);
        for (Node<V> node = buckets[index]; node != null; node = node.next) {
            if (sameKey(node.key, key)) {
                return node.value;
            }
        }
        return null;
    }
    public boolean containsKey(double key) {
        return get(key) != null;
    }
    public V remove(double key) {
        int index = hash(key);
        Node<V> previous = null;
        Node<V> node = buckets[index];
        while (node != null) {
            if (sameKey(node.key, key)) {
                if (previous == null) {
                    buckets[index] = node.next;
                } else {
                    previous.next = node.next;
                }
                size--;
                return node.value;
            }
            previous = node;
            node = node.next;
        }
        return null;
    }
    @SuppressWarnings("unchecked")
    public void clear() {
        buckets = (Node<V>[]) new Node<?>[initialCapacity];
        size = 0;
    }
    public int size() {
        return size;
    }
    public int getBucketCount() {
        return buckets.length;
    }
    public Map<Double, V> entries() {
        Map<Double, V> result = new LinkedHashMap<Double, V>();
        for (Node<V> bucket : buckets) {
            for (Node<V> node = bucket; node != null; node = node.next) {
                result.put(node.key, node.value);
            }
        }
        return Collections.unmodifiableMap(result);
    }
    @SuppressWarnings("unchecked")
    private void resize() {
        Node<V>[] old = buckets;
        buckets = (Node<V>[]) new Node<?>[Math.multiplyExact(old.length, 2)];
        for (Node<V> bucket : old) {
            Node<V> node = bucket;
            while (node != null) {
                Node<V> next = node.next;
                int index = hash(node.key);
                node.next = buckets[index];
                buckets[index] = node;
                node = next;
            }
        }
    }
}