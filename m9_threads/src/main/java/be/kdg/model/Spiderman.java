package be.kdg.model;

import java.time.LocalDate;
import java.util.Objects;

//check m1_herhaling for more code comments
//Maak de basisklasse immutable
public final class  Spiderman implements Comparable<Spiderman>{ //Verhinder overerving.
    //attributen
    //Zorg ervoor dat alle attributen ingekapseld zijn en maak ze onwijzigbaar nadat ze geïnitialiseerd worden via de constructor
    private final String realName;
    private final String alias;
    private final double height;
    private final int earth;
    private final Gender gender;
    private final LocalDate releaseDate;

    //constructors
    public Spiderman(){
        this("Unknown", "Unknown", 0, 0, Gender.UNKNOWN, LocalDate.now());
    }

    public Spiderman(String realName, String alias, double height, int earth, Gender gender, LocalDate releaseDate) {
        this.realName = realName;
        this.alias = alias;
        this.height = height;
        this.earth = earth;
        this.gender = gender;
        this.releaseDate = releaseDate;
    }

    //getters
    public String getRealName() {
        return realName;
    }

    public String getAlias() {
        return alias;
    }

    public double getHeight() {
        return height;
    }

    public int getEarth() {
        return earth;
    }

    public Gender getGender() {
        return gender;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    //setters
    //Verwijder ook alle setters.

    //methodes
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Spiderman spiderman = (Spiderman) o;
        return earth == spiderman.earth && spiderman.realName.equals(realName)  ;
    }

    @Override
    public int hashCode() {
        return Objects.hash(earth, realName);
    }

    @Override
    public int compareTo(Spiderman o) {
        int earthComparison = o.earth - this.earth;
        if(earthComparison == 0){
            return o.realName.compareTo(realName);
        }
        return earthComparison;
    }

    @Override
    public String toString() {
        return String.format("Name: %-30s Alias: %-40s height: %-10.2f Earth-%-10d gender: %-10s Release Date: %-10tF", realName, alias, height, earth, gender, releaseDate);
    }
}
