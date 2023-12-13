package be.kdg.model;

import java.security.PublicKey;
import java.time.LocalDate;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class SpidermanFactory {

    private static final String VOWELS = "aeiou";
    private static final String CONSONANTS = "bcdfghjklmnpqrstvwxyz";

    private static final Random r = new Random();

    private SpidermanFactory() {

    }

    public static Spiderman newEmptySpiderman() {
        return new Spiderman();
    }

    public static Spiderman newFilledSpiderman(String realName, String alias, double height, int earth, Gender gender, LocalDate releaseDate) {
        return new Spiderman(realName, alias, height, earth, gender, releaseDate);
    }

    public static Spiderman newRandomSpiderman() {
        String realName = generateString(5, 3, true);
        String alias = generateString(8, 2, false);
        double height = r.nextDouble(1.0d, 3.0d);
        int earth = r.nextInt(0, 10000);
        Gender gender = Gender.values()[r.nextInt(0, 3)];
        LocalDate releaseDate = generateDate();
        return new Spiderman(realName, alias, height, earth, gender, releaseDate);
    }

    private static String generateString(int maxWordLength, int wordCount, boolean camelCase) {
        StringBuilder buffer = new StringBuilder(maxWordLength);
        for (int i = 0; i < wordCount; i++) {
            char randomChar;
            for (int j = 0; j < r.nextInt(2, maxWordLength + 1); j++) {
                if (r.nextInt(3) == 0) { // 1/3 kans op klinker
                    randomChar = generateVowel();
                } else {
                    randomChar = generateConsonant();
                }
                buffer.append(randomChar);
            }
            buffer.append(" ");
        }
        // convert to camel case
        String result = buffer.toString().trim();
        if (camelCase) {
            result = toCamelCase(result);
        }
        return result;
    }

    private static String toCamelCase(String input) {
        StringBuilder result = new StringBuilder();

        // Split the input string into words
        String[] words = input.split("\\s+");

        // Capitalize the first letter of each word
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (i > 0) {
                word = word.substring(0, 1).toUpperCase() + word.substring(1);
            }
            result.append(word).append(" ");
        }
        return result.toString().trim();
    }

    private static char generateConsonant() {
        return CONSONANTS.charAt(r.nextInt(CONSONANTS.length()));
    }

    private static char generateVowel() {
        return VOWELS.charAt(r.nextInt(VOWELS.length()));
    }

    private static LocalDate generateDate() {
        long minDay = LocalDate.of(1962, 8, 1).toEpochDay(); //release date van de allereerste originele spiderman
        long maxDay = LocalDate.now().toEpochDay(); //kan geen release date hebben in de toekomst
        long randomDay = minDay + r.nextLong(maxDay - minDay);
        return LocalDate.ofEpochDay(randomDay);
    }
}
