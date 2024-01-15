package be.kdg.threading;

import be.kdg.model.Spiderman;

import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class SpidermanAttacker implements Runnable{
    //attributes
    private final List<Spiderman> spidermanList;
    private final Predicate<Spiderman> predicate;

    //Via de constructor komen 2 parameters binnen: de geviseerde List, en een Predicate dat zal gebruikt worden bij de aanval
    public SpidermanAttacker(List<Spiderman> spidermanList, Predicate<Spiderman> predicate) {
        this.spidermanList = spidermanList;
        this.predicate = predicate;
    }

    //In de methode run doorloop je de List van basisobjecten en verwijder je degene die voldoen aan het Predicate.
    @Override
    public void run() {
        synchronized (spidermanList){
            spidermanList.removeIf(predicate);
        }
    }
}
