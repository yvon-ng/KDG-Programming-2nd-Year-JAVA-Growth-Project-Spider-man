package be.kdg.model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.logging.Logger;

//check m1_herhaling for more code comments
public class Spiderman implements Comparable<Spiderman>{

    //attributen
    private String realName, alias;
    private double height;
    private int earth;
    private Gender gender;
    private LocalDate releaseDate;
    private Logger logger = Logger.getLogger(Spiderman.class.getName());

    //constructors
    public Spiderman(){
        this("Unknown", "Unknown", 0, 0, Gender.UNKNOWN, LocalDate.now());
    }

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
        if(realName == null || realName.isEmpty()) {
            //In alle setters waar je een IllegalArgumentException gooit als de meegegeven
            //parameter foutief is, VERVANG je de throw door een logging te doen met niveau SEVERE
            logger.severe(String.format("Naam: \"%s\" mag niet null zijn voor Spiderman: \"%s\"", realName, this.getRealName()));
//            throw new IllegalArgumentException("realName must not be empty");
        }else{
            this.realName = realName;
        }
    }

    public void setAlias(String alias) {
        if(alias == null || alias.isEmpty()) {
            alias = "SpiderMan";
        }
        this.alias = alias;
    }

    public void setHeight(double height) {
        if(height < 0){
            logger.severe(String.format("Hoogte: \"%f\" mag niet negatief zijn voor Spiderman: \"%s\"", height, this.getRealName()));
//            throw new IllegalArgumentException("Height cannot be negative");
        }else if(height > 100){
            logger.severe(String.format("Hoogte: \"%f\" moet uitgedrukt zijn in m (max waarde 100) voor Spiderman: \"%s\"", height, this.getRealName()));
//            throw new IllegalArgumentException("Make sure the height is meters");
        }else{
            this.height = height;
        }
    }

    public void setEarth(int earth) {
        if(earth < 0){
            logger.severe(String.format("Earth: \"%d\" mag niet negatief zijn voor Spiderman: \"%s\"", earth, this.getRealName()));
//            throw new IllegalArgumentException("Earth number cannot be negative");
        }else{
        this.earth = earth;
        }
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        if(releaseDate.isAfter(LocalDate.now())){
            logger.severe(String.format("Release date: \"%s\" mag niet in de toekomst zijn voor Spiderman: \"%s\"", releaseDate, this.getRealName()));
//            throw new IllegalArgumentException("Release date cannot be in the future");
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
