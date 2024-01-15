package be.kdg.kollections.maps;

import be.kdg.kollections.lists.ArrayList;
import be.kdg.kollections.lists.List;
import be.kdg.kollections.sets.ArraySet;
import be.kdg.kollections.sets.Set;

public class HashMap<K, V> implements Map<K, V> {
    private static final int DEFAULT_CAPACITY = 100;

    static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node<K, V>[] buckets;
    private int size = 0;

    public HashMap() {
        this(DEFAULT_CAPACITY);
    }

    public HashMap(int capacity) {
        buckets = new Node[capacity];
    }

    private int hash(K key) {
        return Math.abs(key.hashCode() % buckets.length);
    }

    @Override
    public void put(K key, V value) {
        int bucketIndex = hash(key); //calculates the hash value of the key to determine the index
        Node<K, V> currentNode = buckets[bucketIndex]; //initializes a reference to the first node in the list (bucket) corresponding to the hash value.

        //Check ofdat de key al bestaat in de map
        while(currentNode != null){
            if(currentNode.key.equals(key)){
                //key werd gevonden,
                currentNode.value = value; //update de value
                return;
            }
            currentNode = currentNode.next;
        }
        //if key is not found
        Node<K, V> newNode = new Node<>(key, value); //Creates a new node with the given key and value.
        newNode.next = buckets[bucketIndex]; //Links the new node to the beginning of the list in the bucket
        buckets[bucketIndex] = newNode; // Updates the head of the linked list in the specified bucket to be the new node.
        size++;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public V get(K key) {
        int bucketIndex = hash(key); // calculates the hash value of the key to determine the index
        Node<K, V> currentNode = buckets[bucketIndex]; //// initializes a reference to the first node in the list (bucket) corresponding to the hash value.

        // Iterate through the linked list in the specified bucket
        while(currentNode != null){
            if(currentNode.key.equals(key)){
                // Key found, return value
                return currentNode.value;
            }
            currentNode = currentNode.next;
        }
        //key not found
        return null;
    }

    @Override
    public List<V> values() {
        List<V> values = new ArrayList<>(size);
        for (Node<K, V> bucket : buckets) {
            Node<K, V> node = bucket;
            while (node != null) {
                values.add(node.value);
                node = node.next;
            }
        }
        return values;
    }

    @Override
    public Set<K> keySet() {
        Set<K> keySet = new ArraySet<>();
        for (Node<K, V> bucket : buckets) {
            Node<K, V> node = bucket;
            while (node != null) {
                keySet.add(node.key);
                node = node.next;
            }
        }
        return keySet;
    }
}
