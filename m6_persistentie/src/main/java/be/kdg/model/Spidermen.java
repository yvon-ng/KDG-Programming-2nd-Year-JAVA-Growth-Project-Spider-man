package be.kdg.model;

import java.io.Serial;
import java.io.Serializable;
import java.util.*;

//check m1_herhaling for more code comments
public class Spidermen implements Serializable {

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

    //static attribuut
    @Serial
    private static final long serialVersionUID = 1L;

    //attributen
    private final TreeSet<Spiderman> spidermen;

    //constructors
    public Spidermen(List<Spiderman> spidermanList) {
        spidermen = new TreeSet<>(spidermanList);
    }

    //getters
    public int getSize(){
        return spidermen.size();
    }

    public TreeSet<Spiderman> getSpidermen() {
        return spidermen;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Spidermen spidermen1 = (Spidermen) o;
        return Objects.equals(spidermen, spidermen1.spidermen);
    }

    @Override
    public int hashCode() {
        return Objects.hash(spidermen);
    }
}
