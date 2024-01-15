package be.kdg.database;

import be.kdg.model.Spiderman;

import java.util.List;

public interface SpidermanDao {
    boolean insert(Spiderman spiderman);
    boolean delete(String realName, int earth);
    boolean update(Spiderman spiderman);
    Spiderman retrieve(String realName, int earth);
    List<Spiderman> sortedOn(String query);

    //De interface DictatorDao vul je aan met de methode getAllSpidermen
    List<Spiderman> getAllSpidermen();
}
