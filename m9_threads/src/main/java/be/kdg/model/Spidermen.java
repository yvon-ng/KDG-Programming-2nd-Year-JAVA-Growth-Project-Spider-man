package be.kdg.model;

import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;

//check m1_herhaling for more code comments
public class Spidermen {
    //inner classes
    public static class comparatorEarth implements Comparator<Spiderman>{

        @Override
        public int compare(Spiderman o1, Spiderman o2) {
            return o1.getEarth() - o2.getEarth();
        }
    }
    public static class comparatorHeight implements Comparator<Spiderman>{

        @Override
        public int compare(Spiderman o1, Spiderman o2) {
            return Double.compare(o1.getHeight(), o2.getHeight());
        }
    }
    public static class comparatorRelaseDate implements Comparator<Spiderman>{

        @Override
        public int compare(Spiderman o1, Spiderman o2) {
            return o1.getReleaseDate().compareTo(o2.getReleaseDate());
        }
    }

    //attributen
    private final ArrayBlockingQueue<Spiderman> spidermen; //In plaats van TreeSet gebruik je een threadsafe collection: ArrayBlockingQueue

    //constructors
    //Zorg voor een constructor waarbij de capacity van de ArrayBlockingQueue als parameter binnenkomt.
    public Spidermen(int capacity) {
        spidermen = new ArrayBlockingQueue<>(capacity);
    }

    //methodes
    public boolean add(Spiderman spiderman){
        return spidermen.add(spiderman); // maybe return op appart lijn
    }

    public boolean remove(String realName, int earth) {
        Iterator<Spiderman> iterator = spidermen.iterator();
        while (iterator.hasNext()) {
            Spiderman s = iterator.next();
            if (s.getEarth() == earth && s.getRealName().equals(realName)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public Spiderman search(String realName, int earth){
        for (Spiderman s : spidermen) {
            if(s.getRealName().equals(realName) && s.getEarth() == earth){
                return s;
            }
        }
        return null;
    }

    public List<Spiderman> sortedOnHeight(){
        List<Spiderman> sortedList = new ArrayList<>(spidermen);
        sortedList.sort(new comparatorHeight());
        return sortedList;
    }

    public List<Spiderman> sortedOnEarth(){
        List<Spiderman> sortedList = new ArrayList<>(spidermen);
        sortedList.sort(new comparatorEarth());
        return sortedList;
    }

    public List<Spiderman> sortedOnReleaseDate(){
        List<Spiderman> sortedList = new ArrayList<>(spidermen);
        sortedList.sort(new comparatorRelaseDate());
        return sortedList;
    }

    public int getSize(){
        return spidermen.size();
    }

    public ArrayBlockingQueue<Spiderman> getSpidermen() {
        return spidermen;
    }
}
