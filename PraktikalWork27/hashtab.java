package PraktikalWork27;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
public final class hashtab<V> {
    private static final double LOAD_FACTOR = 0.75;
    private final int initialCapacity;
    private Node<V>[] buckets;
    private int size;
    private static final class Node<V> {
        private final String key;
        private V value;
        private Node<V> next;
        private Node(String key, V value, Node<V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
    public hashtab() {
        this(16);
    }
    public hashtab(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Размер таблицы должен быть положительным.");
        }
        initialCapacity = capacity;
        hashtabInit();
    }
    @SuppressWarnings("unchecked")
    public void hashtabInit() {
        buckets = (Node<V>[]) new Node<?>[initialCapacity];
        size = 0;
    }
    public int hashtabHash(String key) {
        Objects.requireNonNull(key, "Ключ не должен быть null.");
        int hash = 0;
        for (int i = 0; i < key.length(); i++) {
            hash = 31 * hash + key.charAt(i);
        }
        return Math.floorMod(hash, buckets.length);
    }
    public V hashtabAdd(String key, V value) {
        Objects.requireNonNull(value, "Значение не должно быть null.");
        int index = hashtabHash(key);
        for (Node<V> node = buckets[index]; node != null; node = node.next) {
            if (node.key.equals(key)) {
                V previous = node.value;
                node.value = value;
                return previous;
            }
        }
        if (size + 1 > buckets.length * LOAD_FACTOR) {
            resize();
            index = hashtabHash(key);
        }
        buckets[index] = new Node<V>(key, value, buckets[index]);
        size++;
        return null;
    }
    public V hashtabLookup(String key) {
        int index = hashtabHash(key);
        for (Node<V> node = buckets[index]; node != null; node = node.next) {
            if (node.key.equals(key)) {
                return node.value;
            }
        }
        return null;
    }
    public V hashtabDelete(String key) {
        int index = hashtabHash(key);
        Node<V> previous = null;
        Node<V> node = buckets[index];
        while (node != null) {
            if (node.key.equals(key)) {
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
    public int size() {
        return size;
    }
    public int getBucketCount() {
        return buckets.length;
    }
    public Map<String, V> entries() {
        Map<String, V> result = new LinkedHashMap<String, V>();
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
                int index = hashtabHash(node.key);
                node.next = buckets[index];
                buckets[index] = node;
                node = next;
            }
        }
    }
}