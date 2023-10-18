package be.kdg.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Deze klasse definieert een spiderman uit de vele universums in de multiverse
 *
 * @author Mark Ng (Shaden)
 * @version 1.0
 * @see <a href="https://intothespiderverse.fandom.com/wiki/Spider-Verse_Wiki"
 */
public class Spiderman implements Comparable<Spiderman>{

    //attributen
    private String realName, alias;
    private double height;
    private int earth;
    private Gender gender;
    private LocalDate releaseDate;

    //constructors

    /**
     * Default Constructor van de klasse met onbekende waardes, en als releasedate de LocalDate.now()
     */
    public Spiderman(){
        this("Unknown", "Unknown", 0, 0, Gender.UNKNOWN, LocalDate.now());
    }

    /**
     * Deze constructor maakt een spiderman aan a.d.h.v
     *
     * @param realName
     * @param alias
     * @param height
     * @param earth
     * @param gender
     * @param releaseDate
     */
    public Spiderman(String realName, String alias, double height, int earth, Gender gender, LocalDate releaseDate) {
        setRealName(realName);
        setAlias(alias);
        setHeight(height);
        setEarth(earth);
        setGender(gender);
        setReleaseDate(releaseDate);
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
    public void setRealName(String realName) {
        if(realName.isEmpty()) {
            throw new IllegalArgumentException("realName must not be empty");
        }else{
            this.realName = realName;
        }
    }

    public void setAlias(String alias) {
        if(alias.isEmpty()) {
            alias = "SpiderMan";
        }
        this.alias = alias;
    }

    public void setHeight(double height) {
        if(height < 0){
            throw new IllegalArgumentException("Height cannot be negative");
        }else if(height > 100){
            throw new IllegalArgumentException("Make sure the height is meters");
        }else{
            this.height = height;

        }
    }

    public void setEarth(int earth) {
        if(earth < 0){
            throw new IllegalArgumentException("Earth number cannot be negative");
        }else{
        this.earth = earth;
        }
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        if(releaseDate.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("Release date cannot be in the future");
        }else{
            this.releaseDate = releaseDate;
        }

    }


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
