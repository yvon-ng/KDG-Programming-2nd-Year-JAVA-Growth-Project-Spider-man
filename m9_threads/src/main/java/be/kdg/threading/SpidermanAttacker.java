package be.kdg.threading;

import be.kdg.model.Spiderman;

import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class SpidermanAttacker implements Runnable{
    private final List<Spiderman> spidermanList;
    private final Predicate<Spiderman> predicate;

    public SpidermanAttacker(List<Spiderman> spidermanList, Predicate<Spiderman> predicate) {
        this.spidermanList = spidermanList;
        this.predicate = predicate;
    }

    @Override
    public void run() {
        synchronized (spidermanList){
            spidermanList.removeIf(predicate);
        }
    }
}
