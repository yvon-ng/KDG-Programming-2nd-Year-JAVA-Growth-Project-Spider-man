package be.kdg;

import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.SpidermanFactory;
import be.kdg.threading.SpidermanAttacker;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Demo_10 {
    public static void main(String[] args) {
        //Gebruik de XxxFactory om een List met 1000 random basisobjecten aan te maken.
        List<Spiderman> spidermanList = new ArrayList<>(Stream.generate(SpidermanFactory::newRandomSpiderman).limit(1000).toList());

        //Maak een drietal SpidermanAttackers aan die telkens een andere aanval uitvoeren op deze List.
        List<Thread> attackers = new ArrayList<>();

        SpidermanAttacker spidermanListWithoutWomen = new SpidermanAttacker(spidermanList, s -> s.getGender() == Gender.WOMAN); //remove all women
        SpidermanAttacker spidermanListWithoutShortHeights = new SpidermanAttacker(spidermanList, s -> s.getHeight() < 2 ); //remove all short spidermen (with height smaller than 2 m)
        SpidermanAttacker spidermanListWithoutOddEarth = new SpidermanAttacker(spidermanList, s -> s.getEarth() % 2 > 0); //remove all spidermne with odd number of earths

        attackers.add(new Thread(spidermanListWithoutWomen));
        attackers.add(new Thread(spidermanListWithoutShortHeights));
        attackers.add(new Thread(spidermanListWithoutOddEarth));

        //controleer via telling of de uitzuivering effectief gelukt is
        System.out.println("Size list BEFORE purifying = " + spidermanList.size());

        // Start all attackers
        attackers.forEach(Thread::start);
        for (Thread thread : attackers) {
            try {
                thread.join(); //Wacht tot alle threads hun job hebben gedaan
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        int womenAmount = 0; //counter for women
        int shortHeightAmount = 0; //counter for height
        int oddEarthAmount = 0; // counter for earth
        for (Spiderman spiderman : spidermanList) {
            if(spiderman.getGender() == Gender.WOMAN){
                womenAmount++;
            }
            if(spiderman.getHeight() < 2){
                shortHeightAmount++;
            }
            if(spiderman.getEarth() % 2 > 0){
                oddEarthAmount++;
            }
        }

        System.out.println("Size list AFTER purifying = " + spidermanList.size());

        System.out.println("\nNa uitwerking:");
        System.out.println("Aantal vrouwelijke Spidermen: " + womenAmount);
        System.out.println("Aantal short Spidermen: " + shortHeightAmount);
        System.out.println("Aantal oneven Earth Spidermen: " + oddEarthAmount);
    }
}
