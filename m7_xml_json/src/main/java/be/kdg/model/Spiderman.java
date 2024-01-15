package be.kdg.model;

import be.kdg.parsing.LocalDateXmlAdapter;
import com.google.gson.annotations.SerializedName;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import java.time.LocalDate;
import java.util.Objects;

//check m1_herhaling for more code comments
@XmlType(propOrder = {"realName", "alias", "height", "earth", "gender"}) //Gebruik een annotatie om de volgorde van de tags vast te leggen
public class Spiderman implements Comparable<Spiderman>{
    //attributen
    private String realName, alias;
    private double height;
    private int earth;
    private Gender gender;
    private LocalDate releaseDate;

    //constructors
    //een default constructor moet aanwezig zijn (wordt opgroepen door JAXB)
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
    @XmlElement(name = "real-name") //Attributen met hoofdletters in het midden, annoteer de methoden om ze weg te schrijven volgens de XML conventie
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

    @XmlAttribute(name = "release-date") //Gebruik een annotatie boven een van de setters waar je naar een XML-attribute moet mappe
    @XmlJavaTypeAdapter(LocalDateXmlAdapter.class) //Gebruik @XmlJavaTypeAdapter boven elke setter van het type LocalDate. Verwijs daar naar een apart te schrijven klasse LocalDateXmlAdapter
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
