    package be.kdg.generics;

    import java.util.*;

    public class PriorityQueue <T> implements FIFOQueue<T>{

        //attributes
        private TreeMap<Integer , LinkedList<T>> listTreeMap = new TreeMap<>(Comparator.reverseOrder());

        @Override
        public boolean enqueue(T element, int priority) {
            //Onderzoek eerst of het element nog niet voorkomt in de map (ongeacht de prioriteit).
            for (LinkedList<T> val : listTreeMap.values()) {
                if (val.equals(element)) return false;
            }

            //kijk of er al een entry bestaat van deze prioriteit.
            LinkedList<T> priorityList = listTreeMap.get(priority);
            if (priorityList == null) {
                //maak een nieuwe List als het nog niet bestaat
                priorityList = new LinkedList<>();
                listTreeMap.put(priority, priorityList);
            }
            //voeg het nieuwe element achteraan toe in deze prioriteitsreeks
            priorityList.add(element);
            return true;
        }

        //Retourneer het element dat zich vooraan bevindt in de hoogste prioriteitsreeks en verwijder het uit de queue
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

        //Zoek het element op in de map. Indien gevonden, dan retourneer je de positie in de volledige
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
            return -1; // Indien niet gevonden: -1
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
