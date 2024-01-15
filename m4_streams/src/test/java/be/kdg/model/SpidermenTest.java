package be.kdg.model;

import be.kdg.data.Data;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

//test class for multi class
class SpidermenTest {
    //Voorzie vijf testobjecten van de basisklasse en één multiobject als private attributen
    private Spiderman spiderman1;
    private Spiderman spiderman2;
    private Spiderman spiderman3;
    private Spiderman spiderman4;
    private Spiderman spiderman5;
    private Spidermen spidermen;

    @BeforeEach
    void setUp() {
        //De 5 basisobjecten te vullen met testgegevens en vervolgens aan het multiobject toevoegen
        spiderman1 = new Spiderman("Shaden Ng", "Pinoy-spider", 1.73,
                91518, Gender.MAN, LocalDate.of(2004,9,9));
        spiderman2 = new Spiderman("Trishalyn Panis", "Spider-maramba", 1.58954,
                1808, Gender.WOMAN, LocalDate.of(2004,9,18));
        spiderman3 = new Spiderman("Syron Paloma", "Spiderboy", 1.54,
                5448, Gender.MAN, LocalDate.of(2011,4,9));
        spiderman4 = new Spiderman("Yshean Lauren", "Man-Spider", 1.32,
                1, Gender.MAN, LocalDate.of(2018,9,18));
        spiderman5 = new Spiderman();
        spidermen = new Spidermen(new ArrayList<>());
        spidermen.add(spiderman1);
        spidermen.add(spiderman2);
        spidermen.add(spiderman3);
        spidermen.add(spiderman4);
        spidermen.add(spiderman5);
    }

    @Test
    public void testAdd(){
        //Voorzie een methode om het toevoegen uit te testen. Check zeker ook op dubbels!
        Spiderman spidermanToAdd = new Spiderman("Vonak", "Gagamboy", 1.80,
                80085, Gender.UNKNOWN, LocalDate.of(1144,1,21));

        assertNull(spidermen.search(spidermanToAdd.getRealName(), spidermanToAdd.getEarth()),() -> String.format("%s is al in de lijst (dubbel)", spidermanToAdd.getRealName()));
        assertTrue(spidermen.add(spidermanToAdd), () -> String.format("%s kon niet toegevoegd worden", spidermanToAdd));
    }

    @Test
    public void testRemove(){
        //Voorzie een methode om het verwijderen uit te proberen. Doe dat door voor en na de size te
        //checken. Test zeker ook het verwijderen van een niet-bestaand object!
        int spidermanToRemoveEarth = 0;
        String spidermanToRemoveName = "Unknown";
        int sizeBeforeRemove = spidermen.getSize();
        assertNotNull(spidermen.search(spidermanToRemoveName, spidermanToRemoveEarth), () -> String.format("Spiderman met RealName: %s en van Earth-%s is NIET in de list", spidermanToRemoveName, spidermanToRemoveEarth));
        spidermen.remove(spidermanToRemoveName,spidermanToRemoveEarth);
        int sizeAfterRemove = spidermen.getSize();
        assertNotEquals(sizeBeforeRemove, sizeAfterRemove, ()-> String.format("Het verwijderen van de Spiderman met RealName: %s en van Earth-%s is niet gelukt", spidermanToRemoveName, spidermanToRemoveEarth));
    }

    @Test
    public void testSortedByEarth(){
        //Voorzie een methode om het sorteren te testen. Gebruik assertAll om een 3-tal posities te
        //controleren.
        List<Spiderman> spidermanList = spidermen.sortedBy(Spiderman::getEarth);
        assertAll(
                () -> assertEquals(spidermanList.get(0), spiderman5, () -> String.format("%s zou eerste moeten zijn met earth nummer: %d", spiderman5.getRealName(), spiderman5.getEarth())),
                () -> assertEquals(spidermanList.get(1), spiderman4, () -> String.format("%s zou tweede moeten zijn met earth nummer: %d", spiderman4.getRealName(), spiderman4.getEarth())),
                () -> assertEquals(spidermanList.get(spidermanList.size() - 1), spiderman1, () -> String.format("%s zou laatste moeten zijn met earth nummer: %d", spiderman1.getRealName(), spiderman1.getEarth()))
        );
    }

    @Test
    public void testSortedByHeight() {
        //Voorzie nog een methode om het sorteren op een ander criterium te testen. Maak een array met
        //daarin de 5 basisobjecten in de juiste volgorde.
        Spiderman[] spidermanList = {spiderman5, spiderman4, spiderman3, spiderman2, spiderman1};
        assertArrayEquals(spidermanList, spidermen.sortedBy(Spiderman::getHeight).toArray(),"Er is een fout bij het sorteren van de heights");
    }
}