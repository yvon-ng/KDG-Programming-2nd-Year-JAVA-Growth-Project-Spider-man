package be.kdg.model;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

//check m1_herhaling for more code comments
public class Spiderman implements Comparable<Spiderman>, Serializable {

    //static attribuut
    @Serial
    private static final long serialVersionUID = 1L;

    //attributes
    private int id; //Maak een extra attribuut id van het type int. Dit wordt de PK.
    private String realName, alias;
    private transient double height; //Kies drie minder belangrijke attributen en markeer die als transient.
    private int earth;
    private transient Gender gender;
    private transient LocalDate releaseDate;

    //constructors
    public Spiderman(){
        this("Unknown", "Unknown", 0, 0, Gender.UNKNOWN, LocalDate.now());
    }

    //In de oude constructor, roep je de nieuwe constructor aan met de id by default op -1
    public Spiderman(String realName, String alias, double height, int earth, Gender gender, LocalDate releaseDate) {
        this(-1, realName, alias, height, earth, gender, releaseDate);
    }

    //Maak een kopie van de bestaande constructor en voeg een extra id parameter toe
    public Spiderman(int id, String realName, String alias, double height, int earth, Gender gender, LocalDate releaseDate) {
        setId(id);
        setRealName(realName);
        setAlias(alias);
        setHeight(height);
        setEarth(earth);
        setGender(gender);
        setReleaseDate(releaseDate);
    }

    //getters
    public int getId() {
        return id;
    }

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
    public void setId(int id) {
        this.id = id;
    }

    public void setRealName(String realName) {
        if(realName == null || realName.isEmpty()) {
            throw new IllegalArgumentException("realName must not be empty");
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
