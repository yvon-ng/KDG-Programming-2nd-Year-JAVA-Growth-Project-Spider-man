package be.kdg.kollections;

public interface Collection<T> {
    void add(T element);
    boolean remove(T element);
    boolean contains(T element);
    int size();
}
