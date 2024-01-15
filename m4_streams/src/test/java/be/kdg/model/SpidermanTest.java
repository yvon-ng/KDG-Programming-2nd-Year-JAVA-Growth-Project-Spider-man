package be.kdg.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

//test class for base class
class SpidermanTest {
    //attributes
    private Spiderman spiderman1;
    private Spiderman spiderman2;

    //initializing attributes
    @BeforeEach
    void setUp() {
        spiderman1 = new Spiderman("Shaden Ng", "Pinoy-spider", 1.73,
                91518, Gender.MAN, LocalDate.of(2004,9,9));
        spiderman2 = new Spiderman("Trishalyn Panis", "Spider-maramba", 1.58954,
                1808, Gender.WOMAN, LocalDate.of(2004,9,18));
    }

    @Test
    public void testEquals(){
        //Controleer of beide testobjecten verschillen van elkaar. Voeg een foutboodschap toe aan je test.
        assertNotEquals(spiderman1, spiderman2, ()->String.format("%s zou niet gelijk mogen zijn aan %s", spiderman1.getRealName(), spiderman2.getRealName()));

        //Maak een lokaal object van de basisklasse aan waarvan de bepalende eigenschappen gelijk
        //zijn aan die van het eerste testobject (spiderman1 (realName en earth)), maar andere eigenschappen verschillen (alias, height, gender, releaseDate).
        // Controleer nu of equals true geeft. Vermeld in je foutboodschap welke eigenschappen gelijk zouden moeten
        // zijn en de effectieve waarden in beide objecten.
        Spiderman spidermanGelijkAan1 = new Spiderman("Shaden Ng", "Belgian-Spider", 1.43,
                91518, Gender.UNKNOWN, LocalDate.of(1445,7,12));

        assertEquals(spiderman1, spidermanGelijkAan1, () -> String.format("De volgende Eigenschappen zijn niet gelijk:\nRealName: %s - %s\nEarth %s - %s\n"
                ,spiderman1.getRealName(), spidermanGelijkAan1.getRealName(), spiderman1.getEarth(), spidermanGelijkAan1.getEarth()));
    }

    @Test
    public void testIllegalRealName(){
        assertThrows(IllegalArgumentException.class, () -> spiderman1.setRealName(null), "SetRealName zou illegalArgumentException throwen als de naam 'null' is!");
    }

    @Test
    public void testLegalName(){
        assertDoesNotThrow(() -> spiderman1.setRealName("Vonak"),"RealName zou veranderd moeten zijn naar 'Vonak' zonder probleem");
    }

    @Test
    public void testCompareTo(){
        //Maak een nieuw lokaal object van de basisklasse dat gelijk is aan één van de testobjecten (spiderman1) en test of compareTo effectief 0 teruggeeft
        Spiderman spidermanGelijkAan1 = new Spiderman("Shaden Ng", "Belgian-Spider", 1.43,
                91518, Gender.UNKNOWN, LocalDate.of(1445,7,12));

        int returnWaarde = spiderman1.compareTo(spidermanGelijkAan1);
        assertEquals(0, returnWaarde, "De twee objecten zou gelijk moeten zijn aan elkaar");
    }

    @Test
    public void testHeight(){
        //Schrijf een testmethode waarin je de waarde van een double-attribuut test.
        double hetzelfdeHeight = 1.581211;
        assertEquals(spiderman2.getHeight(), hetzelfdeHeight,0.01,() -> String.format("%f niet gelijk aan %f / het moet gelijk zijn tot aan de 2de cijfer na de komma", hetzelfdeHeight, spiderman2.getHeight()));
    }
}