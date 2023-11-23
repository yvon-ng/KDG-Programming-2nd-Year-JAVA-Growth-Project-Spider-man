package be.kdg.model;

import java.util.*;
import java.util.function.Function;

public class Spidermen {

//    //inner classes
//    public static class comparatorEarth implements Comparator<Spiderman>{
//
//        @Override
//        public int compare(Spiderman o1, Spiderman o2) {
//            return o1.getEarth() - o2.getEarth();
//        }
//    }
//    public static class comparatorHeight implements Comparator<Spiderman>{
//
//        @Override
//        public int compare(Spiderman o1, Spiderman o2) {
//            return Double.compare(o1.getHeight(), o2.getHeight());
//        }
//    }
//    public static class comparatorRelaseDate implements Comparator<Spiderman>{
//
//        @Override
//        public int compare(Spiderman o1, Spiderman o2) {
//            return o1.getReleaseDate().compareTo(o2.getReleaseDate());
//        }
//    }


    //attributen
    private final TreeSet<Spiderman> spidermen;

    public Spidermen(List<Spiderman> spidermanList) {
        spidermen = new TreeSet<>(spidermanList);
    }

    //methodes
    public boolean add(Spiderman spiderman){
        return spidermen.add(spiderman); // maybe return op appart lijn
    }

    public boolean remove(String realName, int earth) {
//        Iterator<Spiderman> iterator = spidermen.iterator();
//        while (iterator.hasNext()) {
//            Spiderman s = iterator.next();
//            if (s.getEarth() == earth && s.getRealName().equals(realName)) {
//                iterator.remove();
//                return true;
//            }
//        }
//        return false;
        return spidermen.removeIf(s -> s.getEarth() == earth && s.getRealName().equals(realName));
    }

    public Spiderman search(String realName, int earth){
//        for (Spiderman s : spidermen) {
//            if(s.getRealName().equals(realName) && s.getEarth() == earth){
//                return s;
//            }
//        }
//        return null;
        return spidermen.stream().filter(s -> s.getRealName().equals(realName) && s.getEarth() == earth).findFirst().orElse(null);
    }

//    public List<Spiderman> sortedOnHeight(){
//        List<Spiderman> sortedList = new ArrayList<>(spidermen);
//        sortedList.sort(new comparatorHeight());
//        return sortedList;
//    }
//
//    public List<Spiderman> sortedOnEarth(){
//        List<Spiderman> sortedList = new ArrayList<>(spidermen);
//        sortedList.sort(new comparatorEarth());
//        return sortedList;
//    }
//
//    public List<Spiderman> sortedOnReleaseDate(){
//        List<Spiderman> sortedList = new ArrayList<>(spidermen);
//        sortedList.sort(new comparatorRelaseDate());
//        return sortedList;
//    }
    public List<Spiderman> sortedBy(Function<Spiderman, Comparable> function) {
        List<Spiderman> sortedItems = new ArrayList<>(spidermen);
        sortedItems.sort(Comparator.comparing(function));
        return sortedItems;
    }
    public int getSize(){
        return spidermen.size();
    }

    public TreeSet<Spiderman> getSpidermen() {
        return spidermen;
    }
}
