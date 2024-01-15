package be.kdg.model;

import java.util.*;
import java.util.function.Function;

//check m1_herhaling for more code comments
public class Spidermen {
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

    public boolean remove(String realName, int earth) {
        return spidermen.removeIf(s -> s.getEarth() == earth && s.getRealName().equals(realName));
    }

    public Spiderman search(String realName, int earth){
        return spidermen.stream().filter(s -> s.getRealName().equals(realName) && s.getEarth() == earth).findFirst().orElse(null);
    }

    //in Module m1_herhaling schreef je verschillende sorteermethoden. Vervang die nu in één
    // algemene sorteermethode met de naam sortedBy, die als parameter een Function heeft,
    // die het sorteercriterium uit je basisklasse bepaalt.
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
