    package be.kdg.generics;

    import java.util.*;

    public class PriorityQueue <T> implements FIFOQueue<T>{

        private TreeMap<Integer , LinkedList<T>> listTreeMap = new TreeMap<>(Comparator.reverseOrder());

        @Override
        public boolean enqueue(T element, int priority) {
            for (LinkedList<T> val : listTreeMap.values()) {
                if (val.equals(element)) return false;
            }

            LinkedList<T> priorityList = listTreeMap.get(priority);
            if (priorityList == null) {
                priorityList = new LinkedList<>();
                listTreeMap.put(priority, priorityList);
            }
            priorityList.add(element);

            return true;
        }

        @Override
        public T dequeue() {
            Map.Entry<Integer, LinkedList<T>> entry = listTreeMap.firstEntry();
            LinkedList<T> priorityList = entry.getValue();

            if (priorityList.isEmpty()) {
                listTreeMap.pollFirstEntry(); // Verwijder lege prioriteitslijst
                return dequeue();
            } else {
                T element = priorityList.poll();
                if (priorityList.isEmpty()) {
                    listTreeMap.pollFirstEntry(); // Verwijder de prioriteit als deze leeg is
                }
                return element;
            }
        }

        @Override
        public int search(T element) {
            int totalPosition = 0;

            for (Map.Entry<Integer, LinkedList<T>> entry : listTreeMap.entrySet()) {
                for (int i = 0; i < entry.getValue().size(); i++) {
                    totalPosition++;
                    if (entry.getValue().get(i).equals(element)) {
                        return totalPosition;
                    }
                }
            }
            return -1; // Element not found in the TreeMap
        }

        @Override
        public int getSize() {
            int totalSize = 0;
            for (LinkedList<T> list : listTreeMap.values()) {
                totalSize += list.size();
            }
            return totalSize;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();

            for (Map.Entry<Integer, LinkedList<T>> entry : listTreeMap.entrySet()) {
                int priority = entry.getKey();
                LinkedList<T> elements = entry.getValue();

                for (T element : elements) {
                    sb.append(priority).append(": ").append(element).append("\n");
                }
            }
            return sb.toString();
        }
    }
