package edu.diu.F43.alif;

import java.util.Hashtable;

public class SafeHashtable<K, V> {
    private Hashtable<K, V> table;

    public SafeHashtable() {
        table = new Hashtable<>();
    }

    public void put(K key, V value) {
        table.put(key, value);
    }

    public V get(K key) {
        return table.get(key);
    }

    public V remove(K key) {
        return table.remove(key);
    }

    public boolean containsKey(K key) {
        return table.containsKey(key);
    }

    public int size() {
        return table.size();
    }

    public boolean isEmpty() {
        return table.isEmpty();
    }

    public void clear() {
        table.clear();
    }
}
