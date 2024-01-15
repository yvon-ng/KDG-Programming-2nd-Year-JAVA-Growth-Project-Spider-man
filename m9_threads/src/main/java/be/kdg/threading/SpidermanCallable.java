package be.kdg.threading;

import be.kdg.model.Spiderman;
import be.kdg.model.SpidermanFactory;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class SpidermanCallable implements Callable<List<Spiderman>>{
    private Predicate<Spiderman> predicate;

    public SpidermanCallable(Predicate<Spiderman> predicate) {
        this.predicate = predicate;
    }

    @Override
    public List<Spiderman> call() {
        return Stream.generate(SpidermanFactory::newRandomSpiderman).filter(predicate).limit(1000).toList();
    }
}
