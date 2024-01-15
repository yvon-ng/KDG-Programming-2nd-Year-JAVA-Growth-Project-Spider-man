import be.kdg.data.Data;
import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.Spidermen;

import java.time.LocalDate;

public class Demo_1 {
    public static void main(String[] args) {
        Spidermen spidermen = new Spidermen(Data.getData());

        //Voeg ook eens een dubbel object toe (dat zou niet mogen lukken; zie 2.3)
        Spiderman spidermanDubbel = new Spiderman("Ben Reilly","Scarlet Spider",45.24d,94, Gender.UNKNOWN, LocalDate.now());
        Spiderman spidermanUnkown = new Spiderman(); //Test beide constructors uit

        //illegal arguments testing / exceptions testing
        Spiderman spidermanIllegalExceptionTesting = new Spiderman("Von","9",100,4045,Gender.UNKNOWN,LocalDate.now());

        spidermen.add(spidermanDubbel);
        spidermen.add(spidermanUnkown);
        spidermen.add(spidermanIllegalExceptionTesting);

        //print list
        System.out.println("Spidermen DataList:");
        for (Spiderman s: spidermen.getSpidermen()) {
            System.out.println(s);
        }

        System.out.println();
        System.out.println(spidermen.search("Peter B. Parker", 616)); //testing search function

        //Test de methoden search, remove en getSize uit (zie 3.2)
        System.out.println();
        spidermen.remove("Miles Morales", 1610);
        System.out.println("Zoals je (niet)ziet is Miles Morales verwijdered in de tabel");
        for (Spiderman s: spidermen.getSpidermen()) {
            System.out.println(s); //print list
        }

        System.out.println();
        System.out.println("Totaal number of spiderman in the list " + spidermen.getSize());

        //Druk de 3 gesorteerde listen af (zie 3.2/d)
        System.out.println();
        System.out.println("Spidermen sorted on Earth");
        for (Spiderman s: spidermen.sortedOnEarth()) {
            System.out.println(s); //print list
        }

        System.out.println();
        System.out.println("Spidermen sorted on Height");
        for (Spiderman s: spidermen.sortedOnHeight()) {
            System.out.println(s); //print list
        }

        System.out.println();
        System.out.println("Spidermen sorted on Release Date");
        for (Spiderman s: spidermen.sortedOnReleaseDate()) {
            System.out.println(s); //print list
        }
    }
}
