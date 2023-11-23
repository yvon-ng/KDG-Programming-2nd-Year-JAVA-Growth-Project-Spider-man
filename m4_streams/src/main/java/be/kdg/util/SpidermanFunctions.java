package be.kdg.util;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;

public class SpidermanFunctions {

    public static <T> List<T> filteredList(List<T> spidermanList, Predicate<T> predicate){
        //        List<T> gefilterdeList = new ArrayList<>();
//        for(T s : spidermanList){
//            if(predicate.test(s)){
//                gefilterdeList.add(s);
//            }
//        }
        return spidermanList.stream().filter(predicate).collect(Collectors.toList());
    }

    public static <T> Double average (TreeSet<T> spidermanList, ToDoubleFunction<T> mapper){
        //        double sum = 0.0;
//        for (T dictator : spidermanList) {
//            sum += mapper.applyAsDouble(dictator);
//        }
        return spidermanList.stream().mapToDouble(mapper).average().orElse(0.0);
    }

    public static <T> long countIf(TreeSet<T> spidermanList, Predicate<T> predicate){
//        long teller = 0;
//        for(T s : spidermanList){
//            if(predicate.test(s)){
//                teller++;
//            }
//        }
        return spidermanList.stream().filter(predicate).count();
    }
}
