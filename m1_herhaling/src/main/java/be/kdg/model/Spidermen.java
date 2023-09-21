package be.kdg.model;

import java.awt.geom.Arc2D;
import java.util.*;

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
            //        Date date1 = spiderman1.getReleaseDate();
            //        Date date2 = spiderman2.getReleaseDate();
            //        return date1.compareTo(date2);
        }
    }
    //attributen
    private TreeSet<Spiderman> spidermen = new TreeSet<>();
    //methodes
    public boolean add(Spiderman spiderman){
        return spidermen.add(spiderman); // maybe return op appart lijn
    }

    public boolean remove(String realName, int earth){
        Iterator<Spiderman> iterator = spidermen.iterator();
        for (Spiderman s : spidermen){
            if(s.getRealName().equals(realName) && s.getEarth() == earth){
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public Spiderman search(String realName, int earth){
        for (Spiderman s : spidermen) { //moet misschien met een while loop Iterator.hasnext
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

    public TreeSet<Spiderman> getSpidermen() {
        return spidermen;
    }
}
