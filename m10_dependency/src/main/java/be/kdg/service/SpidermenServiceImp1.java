package be.kdg.service;

import be.kdg.database.SpidermanDao;
import be.kdg.exceptions.SpidermanException;
import be.kdg.model.Spiderman;

import java.time.LocalDate;
import java.util.List;

public class SpidermenServiceImp1 implements SpidermanService{
    //attributes
    private SpidermanDao spidermanDao;

    // Dependency injection
    public SpidermenServiceImp1(SpidermanDao spidermanDao) {
        this.spidermanDao = spidermanDao;
    }

    //methods
    @Override
    public List<Spiderman> getAllSpidermen() {
        return spidermanDao.getAllSpidermen();
    }

    @Override
    public void addSpiderman(String realName, String earthString, LocalDate releaseDate) {
        if(realName == null || realName.isBlank()){ //validation
            throw new SpidermanException("Real Name is required");
        }
        int earthNumber;
        try {
            earthNumber = Integer.parseInt(earthString); //validation
        }catch (NumberFormatException e){
            throw new SpidermanException("Earth must be a number and is required");
        }
        if(earthNumber <= 0){ //validation enkel positieve getallen
            throw new SpidermanException("Earth cannot be negative or 0");
        }
        if(releaseDate == null){ //validation
            throw new SpidermanException("Realease Date is required");
        }else if(releaseDate.isAfter(LocalDate.now())){ //validation release date kan niet in de toekomst
            throw new SpidermanException("Realease Date cannot be in the future");
        }
        //als alle validations lukt dan insert spiderman als record in de db
        Spiderman spiderman = new Spiderman(realName, earthNumber, releaseDate);
        spidermanDao.insert(spiderman);
    }
}
