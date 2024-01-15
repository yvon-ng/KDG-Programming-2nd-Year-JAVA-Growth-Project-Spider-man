package be.kdg.model;

import java.util.*;

//Multi class
public class Spidermen {

    //inner classes for comparators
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

    //attributes
    private final TreeSet<Spiderman> spidermen;

    //constructors
    public Spidermen(List<Spiderman> spidermanList) {
        spidermen = new TreeSet<>(spidermanList);
    }

    //methodes
    public boolean add(Spiderman spiderman){
        return spidermen.add(spiderman);
    }

    //remove 1 spiderman in list (uniqueness is decided by earth AND realname)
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

    //search for 1 spiderman in list
    public Spiderman search(String realName, int earth){
        for (Spiderman s : spidermen) {
            if(s.getRealName().equals(realName) && s.getEarth() == earth){
                return s;
            }
        }
        return null;
    }

    //sort list based on height attribute
    public List<Spiderman> sortedOnHeight(){
        List<Spiderman> sortedList = new ArrayList<>(spidermen);
        sortedList.sort(new comparatorHeight());
        return sortedList;
    }

    //idem as above for earth attribute
    public List<Spiderman> sortedOnEarth(){
        List<Spiderman> sortedList = new ArrayList<>(spidermen);
        sortedList.sort(new comparatorEarth());
        return sortedList;
    }

    //idem as above for releaseDate attribute
    public List<Spiderman> sortedOnReleaseDate(){
        List<Spiderman> sortedList = new ArrayList<>(spidermen);
        sortedList.sort(new comparatorRelaseDate());
        return sortedList;
    }

    //getters
    public int getSize(){
        return spidermen.size();
    }

    public TreeSet<Spiderman> getSpidermen() {
        return spidermen;
    }
}
