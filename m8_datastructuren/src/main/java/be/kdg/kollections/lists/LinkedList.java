package be.kdg.kollections.lists;

import be.kdg.kollections.Kollections;

public class LinkedList<E> implements List<E> {

    static class Node<V> {
        V value;
        Node<V> next;

        public Node(V value) {
            this.value = value;
        }
    }

    private Node<E> root;
    private int size;

    public LinkedList() {
    }

    @Override
    public void add(int index, E element) {
        //check if index is valid
        if (index > this.size || index < 0) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }

        // Create a new node with the specified element
        Node<E> newNode = new Node<>(element);

        if (index == 0) { //check ofdat index de start/root is
            newNode.next = root;
            root = newNode;
        } else {
            //iterate in the list and adds the element by searching for the node before the index, adding the element and then copying the next node to the preview node
            Node<E> beforeNode = root;
            for (int i = 1; i < index; i++) {
                beforeNode = beforeNode.next;
            }

            // Update references to insert the new node at the specified index
            newNode.next = beforeNode.next;
            beforeNode.next = newNode;
        }
        // Not to forget to increment the size of the list
        size++;
    }

    @Override
    public void add(E element) {
        add(size, element);
    }

    @Override
    public boolean remove(E element) {
        return false;
    }

    @Override
    public boolean contains(E element) {
        return false;
    }

    @Override
    public void set(int index, E element) {
        if (index > this.size || index < 0) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }
        Node<E> node = root;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        node.value = element;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public E remove(int index) {
        if (index >= this.size || index < 0) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }
        if (index == 0) {
            E oldElement = root.value;
            root = root.next;
            size--;
            return oldElement;
        } else {
            Node<E> beforeNode = root;
            for (int i = 1; i < index; i++) {
                beforeNode = beforeNode.next;
            }
            E oldElement = beforeNode.next.value;
            beforeNode.next = beforeNode.next.next;
            size--;
            return oldElement;
        }
    }

    @Override
    public E get(int index) {
        //check if index is valid
        if (index >= this.size || index < 0) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }

        //iterate in the list to find the node at the index
        Node<E> node = root;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node.value;
    }

    @Override
    public int indexOf(E element) {
//        Node<E> cuurentNode = root;
//        for (int i = 0; i < size; i++) {
//            if (cuurentNode.value.equals(element)) {
//                return i;
//            }
//            cuurentNode = cuurentNode.next;
//        }
//    return -1; //element is niet in de lijst
        //Maak in de indexOf-methode gebruik van Kollections.linearSearch
        return Kollections.lineairSearch(this, element);
    }
}
