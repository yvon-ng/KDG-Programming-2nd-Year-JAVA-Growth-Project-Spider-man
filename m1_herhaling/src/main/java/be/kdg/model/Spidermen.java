package be.kdg.model;

import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public class Spidermen {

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
        for (Spiderman s : spidermen) {
            if(s.getRealName().equals(realName) && s.getEarth() == earth){
                return s;
            }
        }
        return null;
    }

    public List<Spiderman> sortedOnHeight(){

    }

    public List<Spiderman> sortedOnEarth(){

    }

    public List<Spiderman> sortedOnReleaseDate(){

    }
}
