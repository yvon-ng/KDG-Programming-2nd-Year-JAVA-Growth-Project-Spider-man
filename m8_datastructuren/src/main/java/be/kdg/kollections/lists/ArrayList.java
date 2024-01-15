package be.kdg.kollections.lists;

import be.kdg.kollections.Kollections;

public class ArrayList<E> implements List<E> {
    private static final int INITIAL_CAPACITY = 10;
    private Object[] elements;
    private int size;

    public ArrayList() {
        elements = new Object[INITIAL_CAPACITY];
        size = 0;
    }

    public ArrayList(int capacity) {
        elements = new Object[capacity];
        size = 0;
    }

    @Override
    public boolean remove(E element) {
        int index = indexOf(element);
        if(index != -1){
            remove(index);
            return true;
        }
        return false; //element is niet in de lijst
    }

    @Override
    public boolean contains(E element) {
        for (int i = 0; i < size; i++) {
            if(element.equals(elements[i])){
                return true;
            }
        }
    return false; //element is niet in de lijst
    }

    @Override
    public int indexOf(E element) {
        /*for(int i = 0; i < size; i++) {
            if(element.equals(elements[i])) {
                return i;
            }
        }
        return -1; // element is niet in de lijst*/
        //Maak in de indexOf-methode gebruik van Kollections.linearSearch
        return Kollections.lineairSearch(this, element);
    }

    private void expand() {
        //Optimaliseer de methode expand Gebruik daar geen lus, maar wel System.arrayCopy
        int newCapacity = elements.length * 2;
        Object[] newElements = new Object[newCapacity];
        System.arraycopy(elements, 0, newElements, 0, size);
        elements = newElements;
    }

    @Override
    public void add(int index, E element) {
        if (index > this.size || index < 0) { //check for valid index)
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }

        if (size == elements.length) { //wanneer arraylist vol dan vergroot size
            expand();
        }

        System.arraycopy(elements, index, elements, index + 1, size - index); //shift elementen naar rechts om plaats te maken
        elements[index] = element; //voeg element toe
        size++; // +1 omdat je een element heb toegevoegd aan de lijst
    }

    @Override
    public void add(E element) {
        add(size, element);
    }

    @Override
    public void set(int index, E element) {
        if (index > this.size || index < 0) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }
        elements[index] = element;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    @SuppressWarnings("unchecked")
    public E remove(int index) {
        if (index >= this.size || index < 0) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }
        E oldValue = (E) elements[index];
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[size - 1] = null;
        size--;
        return oldValue;
    }

    @Override
    @SuppressWarnings("unchecked")
    public E get(int index) {
        if (index >= this.size || index < 0) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }
        return (E) elements[index];
    }
}
