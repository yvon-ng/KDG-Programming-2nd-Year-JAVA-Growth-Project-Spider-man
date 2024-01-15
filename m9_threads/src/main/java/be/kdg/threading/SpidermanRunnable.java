package be.kdg.threading;

import be.kdg.model.Spiderman;
import be.kdg.model.SpidermanFactory;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class SpidermanRunnable implements Runnable {
    private Predicate<Spiderman> predicate;
    private List<Spiderman> spidermanList;

    public SpidermanRunnable(Predicate<Spiderman> filter) {
        this.predicate = filter;
    }

    public void run(){
        spidermanList = Stream.generate(SpidermanFactory::newRandomSpiderman).filter(predicate).limit(1000).toList();
    }

    public List<Spiderman> getSpidermanList() {
        return spidermanList;
    }
}
