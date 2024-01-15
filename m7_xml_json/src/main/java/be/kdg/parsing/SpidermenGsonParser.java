package be.kdg.parsing;

import be.kdg.model.Spidermen;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Formatter;

public class SpidermenGsonParser {
    //static attributes
    static GsonBuilder gsonBuilder = new GsonBuilder();

    //static methode om de data in JSON-formaat weg te schrijven via Gson-technologie
    public static void writeJson(Spidermen spidermen, String fileName) {
        Gson gson = setupGson(gsonBuilder);
        String jsonString = gson.toJson(spidermen); //kan zijn spider.getspidermen() Zie groeiproject (meneer zei maakt niet uit)
        try {
            Formatter formatter = new Formatter(fileName);
            formatter.format(jsonString);
            formatter.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    //methode om de data in JSON-formaat in te lezen via Gson-technologie.
    public static Spidermen readJson(String fileName){
        Gson gson = setupGson(gsonBuilder);
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))) {
            return gson.fromJson(bufferedReader, Spidermen.class);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    // Setup Gson with pretty printing and custom LocalDate adapter
    private static Gson setupGson(GsonBuilder gsonBuilder){
        gsonBuilder.setPrettyPrinting();
        gsonBuilder.registerTypeAdapter(LocalDate.class, new LocalDateGsonAdapter().nullSafe());
        return gsonBuilder.create();
    }
}
