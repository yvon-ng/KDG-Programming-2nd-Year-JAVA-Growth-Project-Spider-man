package be.kdg.model;

import java.util.*;
import java.util.logging.Logger;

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
    private final TreeSet<Spiderman> spidermen;
    private Logger logger = Logger.getLogger(Spidermen.class.getName());

    public Spidermen(List<Spiderman> spidermanList) {
        spidermen = new TreeSet<>(spidermanList);
    }

    //methodes
    public boolean add(Spiderman spiderman){
        //Voeg in de multiklasse logging van niveau FINER toe die registreert welke objecten toegevoegd worden aan de TreeSet.
        logger.finer(String.format("De volgende Spiderman '%s' van 'Earth-%d' werd toegevoegd in de lijst", spiderman.getRealName(), spiderman.getEarth()));
        return spidermen.add(spiderman);
    }

    public boolean remove(String realName, int earth) {
        Iterator<Spiderman> iterator = spidermen.iterator();
        while (iterator.hasNext()) {
            Spiderman s = iterator.next();
            if (s.getEarth() == earth && s.getRealName().equals(realName)) {
                iterator.remove();
                //Voeg in de multiklasse logging van niveau FINER toe die registreert welke objecten verwijderd word uit de TreeSet.
                logger.finer(String.format("Spiderman '%s' van 'Earth-%d' werd verwijderd uit de lijst", realName, earth));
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

    public TreeSet<Spiderman> getSpidermen() {
        return spidermen;
    }
}
