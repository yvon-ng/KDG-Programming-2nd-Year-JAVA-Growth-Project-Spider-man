package be.kdg.model;

import java.time.LocalDate;
import java.util.Objects;

public class Spiderman implements Comparable<Spiderman>{

    //attributen
    private String realName, aka;
    private double height;
    private int earth;
    private Gender gender;
    private LocalDate releaseDate;

    //constructors
    public Spiderman(){
        Spiderman spiderman = new Spiderman("Unknown", "Unknown", 0, 0, Gender.UNKNOWN, LocalDate.now());
    }

    public Spiderman(String realName, String aka, double height, int earth, Gender gender, LocalDate releaseDate) {
        setRealName(realName);
        setAka(aka);
        setHeight(height);
        setEarth(earth);
        setGender(gender);
        setReleaseDate(releaseDate);
    }

    //getters
    public String getRealName() {
        return realName;
    }

    public String getAka() {
        return aka;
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

    public void setAka(String aka) {
        if(aka.isEmpty()) {
            this.aka = "spider-man";
        }
        this.aka = aka;
    }

    public void setHeight(double height) {
        if(height < 0){
            throw new IllegalArgumentException("Height cannot be negative");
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
        return Objects.equals(spiderman.realName, realName) && earth == spiderman.earth;
    }

    @Override
    public int hashCode() {
        return Objects.hash(realName, earth);
    }

    @Override
    public int compareTo(Spiderman o) {
        return o.earth - this.earth;
    }

    @Override
    public String toString() {
        // TODO moet nog formatteren op equal starting points
        return String.format("%s %s %f %d %s %tF", realName, aka, height, earth, gender, releaseDate);
    }
}
