package be.kdg.pesist;

import be.kdg.data.Data;
import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.persist.SpidermanDbDao;
import be.kdg.model.Spidermen;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

//Test class for SpidermanDbDao class
public class SpidermenDbDaoTest {
    //attributes
    private static SpidermanDbDao spidermanDbDao;
    private static Spidermen spidermen;

    //In een @BeforeAll methode instantieer je éénmalig de Dao-klasse.
    @BeforeAll
    public static void setup() {
        spidermanDbDao = new SpidermanDbDao();
        spidermen = new Spidermen(Data.getData());
    }

    //In een @AfterAll methode roep je de close methode op.
    @AfterAll
    public static void closeDown() {
        spidermanDbDao.close();
    }

    //In een @BeforeEach methode vul je de databank vanuit je dataklasse
    @BeforeEach
    public void fillDb() {
        for (Spiderman s : spidermen.getSpidermen()) { //zezlfde inhoud als dataklasse
            spidermanDbDao.insert(s);
        }
    }

    //In een @AfterEach methode verwijder je alle records uit de databank (dus delete(“*”))
    @AfterEach
    public void emptyDb() {
        spidermanDbDao.delete("*", 0); //earth number 0 is not possible but uniqueness is decided by both attributes
    }

    //Controleer of er evenveel records in de databank zitten als elementen in de Dataklasse
    @Test
    public void testInsert() {
        assertEquals(spidermanDbDao.sortedOnEarth().size(), spidermen.getSpidermen().size(), "ERROR: Aantal records komen niet overeen");
    }

    //Doe een retrieve van een bepaald record en verander vervolgens de naam. Doe update en retrieve opnieuw. Vergelijk met assertEquals
    @Test
    public void testRetrieveUpdate() {
        Spiderman spiderman = spidermanDbDao.retrieve("Miles Morales", 1610);
        spiderman.setGender(Gender.WOMAN);
        spidermanDbDao.update(spiderman);
        Spiderman spidermanTweedeRetrieve = spidermanDbDao.retrieve("Miles Morales", 1610);
        assertEquals(spiderman, spidermanTweedeRetrieve, "ERROR: Eerste retrieve en tweede retrieve zou gelijk moeten zijn");
    }

    //Verwijder een bepaald record; controleer op het aantal elementen in de databank
    @Test
    public void testDelete() {
        int sizebefore = spidermanDbDao.sortedOnEarth().size();
        assertTrue(spidermanDbDao.delete("Miles Morales",1610),"ERROR: Miles Morales zou verwijderd moeten worden");
        int sizeafter = spidermanDbDao.sortedOnEarth().size();
        assertEquals(sizebefore - 1 , sizeafter, "ERROR: 'sizeafter' zou gelijk moeten zijn aan 'sizeBefore - 1'");
        //probeer het nogmaals te verwijderen (dat zou moeten mislukken)
        assertFalse(spidermanDbDao.delete("Miles Morales",1610),"ERROR: Miles Morales zou al uit de lijst moeten verwijderd zijn geweest");
    }

    // Vergelijk een gesorteerde List uit de Data-klasse met het resultaat van de sortedOnXxx methode van je Dao-klasse.
    @Test
    public void testSort(){
        assertEquals(spidermen.sortedOnHeight(),spidermanDbDao.sortedOnHeight(),"ERROR: Lijsten zouden gelijk moeten zijn");
        assertEquals(spidermen.sortedOnEarth(), spidermanDbDao.sortedOnEarth(),"ERROR: Lijsten zouden gelijk moeten zijn");
        assertEquals(spidermen.sortedOnReleaseDate(), spidermanDbDao.sortedOnReleaseDate(),"ERROR: Lijsten zouden gelijk moeten zijn");
    }
}
