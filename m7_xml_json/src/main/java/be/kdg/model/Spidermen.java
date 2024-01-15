package be.kdg.model;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.*;

//check m1_herhaling for more code comments
@XmlRootElement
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
    //Verander de ingekapselde TreeSet naar ArrayList, pas de code hieraan aan en voorzie een setter en getter naar deze list
    private ArrayList<Spiderman> spidermen;

    //constructors
    //een default constructor moet aanwezig zijn (wordt opgroepen door JAXB)
    public Spidermen() {
    }

    public Spidermen(List<Spiderman> spidermanList) {
        spidermen = new ArrayList<>(spidermanList);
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

    //Setters
    @XmlElement(name = "spiderman") //Gebruik @XmlElement boven de methode setSpidermen
    public void setSpidermen(ArrayList<Spiderman> spidermen) {
        this.spidermen = spidermen;
    }

    //getters
    public int getSize(){
        return spidermen.size();
    }

    public ArrayList<Spiderman> getSpidermen() {
        return spidermen;
    }
}
