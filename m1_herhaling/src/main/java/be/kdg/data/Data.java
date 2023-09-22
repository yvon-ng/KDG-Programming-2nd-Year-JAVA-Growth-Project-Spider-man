package be.kdg.data;

import be.kdg.model.Gender;
import be.kdg.model.Spiderman;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Data {
    static List<Spiderman> list = new ArrayList<>();

//    static Spiderman spiderman1 = new Spiderman("Peter Parker", "Spider-Man", 1.77d, 1610, Gender.MAN, LocalDate.of(1962,Month.AUGUST,31));
//    static Spiderman spiderman2 = new Spiderman("Peter B. Parker", "Spider-Man", 1.78d, 616, Gender.MAN, LocalDate.of(2018,Month.DECEMBER,14));
//    static Spiderman spiderman3 = new Spiderman("Peter Parker", "The Amazing Spider-Man", 1.78d, 120703, Gender.MAN, LocalDate.of(2012,Month.JULY,4));
//    static Spiderman spiderman4 = new Spiderman("Peter Parker", "Friendly Neighborhood Spider-Man", 1.75d, 96283, Gender.MAN, LocalDate.of(2002,Month.APRIL,26));
//    static Spiderman spiderman5 = new Spiderman("Peter Benjamin Parker", "MCU Spider-man", 1.70d, 199999, Gender.MAN, LocalDate.of(2016,Month.APRIL,12));
//    static Spiderman spiderman6 = new Spiderman("Jessica Miriam Drew", "Spider-Woman", 1.78d, 616, Gender.WOMAN, LocalDate.of(1976,Month.NOVEMBER,9));
//    static Spiderman spiderman7 = new Spiderman("Gwendolyn Maxine Stacy", "Spider-Gwen", 1.64d,  65, Gender.WOMAN, LocalDate.of(2014,Month.SEPTEMBER,17));
//    static Spiderman spiderman8 = new Spiderman("Miles Morales", "Spider-Man", 1.70d, 1610, Gender.MAN, LocalDate.of(2011,Month.JULY,6));
//    static Spiderman spiderman9 = new Spiderman("Miguel O'Hara", "Spider-Man 2099", 2.10d, 928, Gender.MAN, LocalDate.of(1992,Month.JUNE,9));
//    static Spiderman spiderman10 = new Spiderman("Ben Reilly", "Scarlet Spider", 1.78d, 94, Gender.MAN, LocalDate.of(149,Month.OCTOBER,1));
//    static Spiderman spiderman11 = new Spiderman("Peni Parker", "SP//dr", 1.49d, 14512, Gender.WOMAN, LocalDate.of(2014,Month.OCTOBER,31));
//    static Spiderman spiderman12 = new Spiderman("Hobie Brown", "Spider-Punk", 1.80d, 138, Gender.MAN, LocalDate.of(2015,Month.JANUARY,15));
//    static Spiderman spiderman13 = new Spiderman("Cindy Moon", "Silk", 1.70d, 616, Gender.WOMAN, LocalDate.of(2014,Month.APRIL,18));
//    static Spiderman spiderman14 = new Spiderman("Peter Porker", "Spider-Ham", 1.57d, 8311, Gender.UNKNOWN, LocalDate.of(1983,Month.NOVEMBER,21));
//    static Spiderman spiderman15 = new Spiderman("Peter Parker", "Spider-Noir", 1.78d, 90214, Gender.MAN, LocalDate.of(2008,Month.DECEMBER,17));

    static Spiderman[] spidermen = {
            new Spiderman("Peter Parker", "Spider-Man", 1.77d, 1610, Gender.MAN, LocalDate.of(1962, Month.AUGUST, 31)),
            new Spiderman("Peter B. Parker", "Spider-Man", 1.78d, 616, Gender.MAN, LocalDate.of(2018, Month.DECEMBER, 14)),
            new Spiderman("Peter Parker", "The Amazing Spider-Man", 1.78d, 120703, Gender.MAN, LocalDate.of(2012, Month.JULY, 4)),
            new Spiderman("Peter Parker", "Friendly Neighborhood Spider-Man", 1.75d, 96283, Gender.MAN, LocalDate.of(2002, Month.APRIL, 26)),
            new Spiderman("Peter Benjamin Parker", "MCU Spider-man", 1.70d, 199999, Gender.MAN, LocalDate.of(2016, Month.APRIL, 12)),
            new Spiderman("Jessica Miriam Drew", "Spider-Woman", 1.78d, 616, Gender.WOMAN, LocalDate.of(1976, Month.NOVEMBER, 9)),
            new Spiderman("Gwendolyn Maxine Stacy", "Spider-Gwen", 1.64d, 65, Gender.WOMAN, LocalDate.of(2014, Month.SEPTEMBER, 17)),
            new Spiderman("Miles Morales", "Spider-Man", 1.70d, 1610, Gender.MAN, LocalDate.of(2011, Month.JULY, 6)),
            new Spiderman("Miguel O'Hara", "Spider-Man 2099", 2.10d, 928, Gender.MAN, LocalDate.of(1992, Month.JUNE, 9)),
            new Spiderman("Ben Reilly", "Scarlet Spider", 1.78d, 94, Gender.MAN, LocalDate.of(1975, Month.OCTOBER, 1)),
            new Spiderman("Peni Parker", "SP\\\\dr", 1.49d, 14512, Gender.WOMAN, LocalDate.of(2014, Month.OCTOBER, 31)),
            new Spiderman("Hobie Brown", "Spider-Punk", 1.80d, 138, Gender.MAN, LocalDate.of(2015, Month.JANUARY, 15)),
            new Spiderman("Cindy Moon", "Silk", 1.70d, 616, Gender.WOMAN, LocalDate.of(2014, Month.APRIL, 18)),
            new Spiderman("Peter Porker", "Spider-Ham", 1.57d, 8311, Gender.UNKNOWN, LocalDate.of(1983, Month.NOVEMBER, 21)),
            new Spiderman("Peter Parker", "Spider-Noir", 1.78d, 90214, Gender.MAN, LocalDate.of(2008, Month.DECEMBER, 17))
    };

    public static void fillData(){
        list.addAll(Arrays.asList(spidermen));
    }

    public static List<Spiderman> getData(){
        return list;
    }
}
