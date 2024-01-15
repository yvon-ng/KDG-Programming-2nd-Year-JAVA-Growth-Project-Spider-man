package be.kdg.threading;

import be.kdg.model.Spiderman;
import be.kdg.model.SpidermanFactory;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class SpidermanCallable implements Callable<List<Spiderman>>{
    //attributes
    private Predicate<Spiderman> predicate;

    //constructors
    public SpidermanCallable(Predicate<Spiderman> predicate) {
        this.predicate = predicate;
    }

    //methods
    @Override
    public List<Spiderman> call() {
        //genereer een random List van exact 1000 basisobjecten die voldoen aan het Predicate, gebruik makend van de SpidermanFactory
        return Stream.generate(SpidermanFactory::newRandomSpiderman).filter(predicate).limit(1000).toList();
    }
}
