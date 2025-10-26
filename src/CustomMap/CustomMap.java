package CustomMap;

import java.util.Arrays;
import java.util.Objects;

public class CustomMap<K, V> {

    final static int DEFAULT_SIZE = 8;

    static class Entry<K, V> {
        final K key;
        V value;
        final int hash;
        Entry<K, V> next;

        Entry(K key, V value, int hash, Entry<K,V> next) {
            this.key = key;
            this.value = value;
            this.hash = hash;
            this.next = next;
        }

        public final String toString() { return key + "=" + value; }
    }

    //Now making a bucket of Entry
    private final Entry<K, V>[] buckets;

    //Constructor to initialize the CustomMap with given or default size
    CustomMap(int size) {
        if(size > 0){
            buckets = new Entry[size];
        }
        else {
            buckets  = new Entry[DEFAULT_SIZE];
        }
    }

    private void putForNullKey(V value) {
        Entry<K,V> node = buckets[0];
        while (node != null) {
            if (node.key == null) {
                node.value = value;
                return;
            }
            node = node.next;
        }
        buckets[0] = new Entry<>(null, value, 0, null);
    }

    public void put(K key, V value) {
        if (key == null) {
            putForNullKey(value);
            return;
        }

        int hash = key.hashCode();
        //This is a bitwise AND with the integer constant 0x7fffffff, which equals
        //01111111111111111111111111111111 in binary.
        int index = (hash & 0x7fffffff) % buckets.length;

        //Now create a new node to save
        Entry<K,V> newNode = new Entry<>(key, value, hash, null);
        Entry<K,V> node = buckets[index];

        if (node == null) {
            buckets[index] = newNode;
            return;
        }

        while(true) {
            if(node.key.equals(key)) {
                node.value = value;
                return;
            }
            if(node.next == null) {
                node.next = newNode;
                return;
            }
            node = node.next;
        }
    }

    public V get(Object key) {
        int hash = key.hashCode();
        int index = hash % buckets.length;
        Entry<K,V> node = buckets[index];
        while(node != null) {
            if(node.key.equals(key)) {
                return node.value;
            }
            node = node.next;
        }
        return null;
    }

    @Override
    public String toString() {
        Arrays.stream(buckets)
                .filter(Objects::nonNull)
                .forEach((entry) -> System.out.println(entry));
        return "";
    }
}
