package be.kdg.model;

import java.security.PublicKey;
import java.time.LocalDate;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class SpidermanFactory {
    //static attributes
    private static final String VOWELS = "aeiou";
    private static final String CONSONANTS = "bcdfghjklmnpqrstvwxyz";
    private static final Random r = new Random();

    //Blokkeer de constructor
    private SpidermanFactory() {
    }

    //Voorzie een static factory-methode die de default-constructor van de basisklasse oproept en dus een "leeg" basisobject retourneert
    public static Spiderman newEmptySpiderman() {
        return new Spiderman();
    }

    //Voorzie een static factory-methode die de andere constructor van de basisklasse oproept.
    public static Spiderman newFilledSpiderman(String realName, String alias, double height, int earth, Gender gender, LocalDate releaseDate) {
        return new Spiderman(realName, alias, height, earth, gender, releaseDate);
    }

    //Voorzie ook een static factory-methode die alle gegevens at random genereert en vervolgens via parameters
    //doorgeeft aan de constructor van de basisklasse.
    public static Spiderman newRandomSpiderman() {
        String realName = generateString(5, 3, true);
        String alias = generateString(8, 2, false);
        double height = r.nextDouble(1.0d, 3.0d); //een 3 meter of langer spiderman kan niet
        int earth = r.nextInt(1, 10000); //earth number heeft niet echt een maxlimiet, maar voor de toepassing max 9999
        Gender gender = Gender.values()[r.nextInt(0, 3)];
        LocalDate releaseDate = generateDate();
        return new Spiderman(realName, alias, height, earth, gender, releaseDate);
    }

    //Probeer deze random waarden zo realistisch mogelijk te genereren
    private static String generateString(int maxWordLength, int wordCount, boolean camelCase) {
        StringBuilder buffer = new StringBuilder(maxWordLength);
        //Om een realistische string samen te stellen met alfabetische karakters, hanteer je volgende
        //simplistische regel: 1 kans op 3 voor een klinker, 2 kansen op 3 voor een medeklinker.
        for (int i = 0; i < wordCount; i++) { //een bepaald aantal woorden genereren
            char randomChar;
            for (int j = 0; j < r.nextInt(2, maxWordLength + 1); j++) { //generates characters adhv een variable lengte (realistischer) dan steeds hetzelfde aantal characters
                if (r.nextInt(3) == 0) { // 1/3 kans op klinker
                    randomChar = generateVowel();
                } else {
                    randomChar = generateConsonant();
                }
                buffer.append(randomChar);
            }
            buffer.append(" "); //add space in between woords (needed for camel case implementaion on the next line!!)
        }
        // convert to camel case
        String result = buffer.toString().trim(); //2nd trim just to be sure all uneeded spaces are gone
        if (camelCase) {
            result = toCamelCase(result);
        }
        return result;
    }

    private static String toCamelCase(String input) {
        StringBuilder result = new StringBuilder();

        // Split the nig input string into words using the space as delimiter
        String[] words = input.split("\\s+");

        // Capitalize the first letter of each word
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (i > 0) { //check if the iteration is not the first word (camelcase rules first word must stay lowercase
                word = word.substring(0, 1).toUpperCase() + word.substring(1); //convert the first letter to uppercase withoug changing the rest
            }
            result.append(word).append(" "); //adds the word in a string (comment out '.append(" ")') if spaces in between words aren't necessary
        }
        return result.toString().trim(); //delete spaces at the end of the string
    }

    private static char generateConsonant() {
        //takes a random character from the consonants string
        return CONSONANTS.charAt(r.nextInt(CONSONANTS.length()));
    }

    private static char generateVowel() {
        //takes a random character from the vowels string
        return VOWELS.charAt(r.nextInt(VOWELS.length()));
    }

    //Datumvelden realistisch binnen een bepaald tijdsinterval
    private static LocalDate generateDate() {
        long minDay = LocalDate.of(1962, 8, 1).toEpochDay(); //release date van de allereerste/originele spiderman
        long maxDay = LocalDate.now().toEpochDay(); //kan geen release date hebben in de toekomst
        long randomDay = minDay + r.nextLong(maxDay - minDay);
        return LocalDate.ofEpochDay(randomDay);
    }
}
