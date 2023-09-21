package be.kdg.data;

import be.kdg.model.Gender;
import be.kdg.model.Spiderman;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

public class Data {

    public static List<Spiderman> getData(){
        List<Spiderman> list = new ArrayList<>();
        Spiderman spiderman1 = new Spiderman("Peter Parker", "Spider-man", 1.77d, 616, Gender.MAN, LocalDate.of(1962,Month.AUGUST,31));
        Spiderman spiderman2 = new Spiderman();

        list.add(spiderman1);
        list.add(spiderman2);
        return list;
    }
}
