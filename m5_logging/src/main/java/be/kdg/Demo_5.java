package be.kdg;

import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.Spidermen;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;

import java.util.logging.LogManager;

public class Demo_5 {
    public static void main(String[] args) {
        System.out.println("Current Working Directory: " + System.getProperty("user.dir"));
        //Vanuit de main in Demo_5 zorg je ervoor dat het configuratiebestand logging.properties geladen wordt.
        try {
            InputStream inputStream = Demo_5.class.getResourceAsStream("/mylogging.properties");
            LogManager.getLogManager().readConfiguration(inputStream);
        }catch (IOException e) {
            System.out.println("Couldn't find Directory or File" + e);
        }

        //Maak een aantal foutieve basisobjecten aan om de logging te testen.
        Spiderman spiderman = new Spiderman();

        spiderman.setRealName(null);
        spiderman.setAlias(null);
        spiderman.setHeight(154);
        spiderman.setEarth(-789);
        spiderman.setReleaseDate(LocalDate.of(7777,1,1));
        System.out.println(spiderman);

        Spidermen spidermen = new Spidermen(new ArrayList<>());//check

        //Test nu in de main het toevoegen en verwijderen in de multiklasse uit.
        spidermen.add(spiderman);
        spidermen.add(new Spiderman("Test", "Man Spider", 12.0, 547, Gender.UNKNOWN, LocalDate.now()));
        spidermen.remove("Unknown", 0);
    }
}
