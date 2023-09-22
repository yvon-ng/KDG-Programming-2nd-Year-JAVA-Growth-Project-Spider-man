import be.kdg.data.Data;
import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.Spidermen;

import java.time.LocalDate;

public class Demo_1 {
    public static void main(String[] args) {
        Spidermen spidermen = new Spidermen();
        Data.fillData();
        Spiderman spidermanDubbel = new Spiderman("Ben Reilly","Scarlet Spider",45.24d,94, Gender.UNKNOWN, LocalDate.now());
        Spiderman spidermanUnkown = new Spiderman();

        //illegal arguments testing / exceptions testing
        Spiderman spidermanIllegalExceptionTesting = new Spiderman("Von","",100,4045,Gender.UNKNOWN,LocalDate.now());

        //add all spidermen(Data) to the list
        for (int i = 0; i < Data.getData().size(); i++) {
            spidermen.add(Data.getData().get(i));
        }
        spidermen.add(spidermanDubbel);
        spidermen.add(spidermanUnkown);
        spidermen.add(spidermanIllegalExceptionTesting);

        //print list
        System.out.println("Spidermen DataList:");
        for (Spiderman s: spidermen.getSpidermen()) {
            System.out.println(s);
        }

        System.out.println();
        System.out.println(spidermen.search("Peter B. Parker", 616)); //search function testing

        //TODO: remove function testing
        System.out.println();
//        spidermen.remove("Miles Morales", 1610);
        for (Spiderman s: spidermen.getSpidermen()) {
            System.out.println(s); //print list
        }

        System.out.println();
        System.out.println("Totaal number of spiderman in the list " + spidermen.getSize());

        //de 3 sorterings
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
//        System.out.println(Data.getData().size());
//        System.out.println(Data.getData());
    }
}
