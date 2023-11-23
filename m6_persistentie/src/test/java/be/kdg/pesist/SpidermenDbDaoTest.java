package be.kdg.pesist;

import be.kdg.data.Data;
import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.persist.SpidermanDbDao;
import be.kdg.model.Spidermen;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;


public class SpidermenDbDaoTest {
    private static SpidermanDbDao spidermanDbDao;
    private static Spidermen spidermen;

    @BeforeAll
    public static void setup() {
        spidermanDbDao = new SpidermanDbDao();
        spidermen = new Spidermen(Data.getData());
    }

    @AfterAll
    public static void closeDown() {
        spidermanDbDao.close();
    }

    @BeforeEach
    public void fillDb() {
        for (Spiderman s : spidermen.getSpidermen()) {
            spidermanDbDao.insert(s);
        }
    }

    @AfterEach
    public void emptyDb() {
        spidermanDbDao.delete("*", 0);
    }

    @Test
    public void testInsert() {
        assertEquals(spidermanDbDao.sortedOnEarth().size(), spidermen.getSpidermen().size(), "ERROR: Aantal records komen niet overeen");
    }

    @Test
    public void testRetrieveUpdate() {
        Spiderman spiderman = spidermanDbDao.retrieve("Miles Morales", 1610);
        spiderman.setGender(Gender.WOMAN);
        spidermanDbDao.update(spiderman);
        Spiderman spidermanTweedeRetrieve = spidermanDbDao.retrieve("Miles Morales", 1610);
        assertEquals(spiderman, spidermanTweedeRetrieve, "ERROR: Eerste retrieve en tweede retrieve zou gelijk moeten zijn");
    }

    @Test
    public void testDelete() {
        int sizebefore = spidermanDbDao.sortedOnEarth().size();
        assertTrue(spidermanDbDao.delete("Miles Morales",1610),"ERROR: Miles Morales zou verwijderd moeten worden");
        int sizeafter = spidermanDbDao.sortedOnEarth().size();
        assertEquals(sizebefore - 1 , sizeafter, "ERROR: 'sizeafter' zou gelijk moeten zijn aan 'sizeBefore - 1'");
        assertFalse(spidermanDbDao.delete("Miles Morales",1610),"ERROR: Miles Morales zou al uit de lijst moeten verwijderd zijn geweest");
    }

    @Test
    public void testSort(){
        assertEquals(spidermen.sortedOnHeight(),spidermanDbDao.sortedOnHeight(),"ERROR: Lijsten zouden gelijk moeten zijn");
        assertEquals(spidermen.sortedOnEarth(), spidermanDbDao.sortedOnEarth(),"ERROR: Lijsten zouden gelijk moeten zijn");
        assertEquals(spidermen.sortedOnReleaseDate(), spidermanDbDao.sortedOnReleaseDate(),"ERROR: Lijsten zouden gelijk moeten zijn");
    }
}
