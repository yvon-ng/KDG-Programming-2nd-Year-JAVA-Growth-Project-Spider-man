package be.kdg.model;

import java.time.LocalDate;

//check m1_herhaling for more code comments
public class Spiderman extends SuperHero {

    //constructors
    public Spiderman(){
        this("Unknown", "Unknown", 0, 0, Gender.UNKNOWN, LocalDate.now());
    }

    public Spiderman(String realName, String alias, double height, int earth, Gender gender, LocalDate releaseDate) {
        super(realName, alias, height, earth, gender, releaseDate);
    }

    @Override
    public String toString() {
        return String.format("Spider-man %s", super.toString());
    }
}
