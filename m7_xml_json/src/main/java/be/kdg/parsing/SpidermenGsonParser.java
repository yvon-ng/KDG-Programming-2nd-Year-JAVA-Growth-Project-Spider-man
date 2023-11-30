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
    static GsonBuilder gsonBuilder = new GsonBuilder();

    public static void writeJson(Spidermen spidermen, String fileName) {
        Gson gson = setupGson(gsonBuilder);
        String jsonString = gson.toJson(spidermen); //TODO vraag meneer of spider.getspidermen() Zie groeiproject
        try {
            Formatter formatter = new Formatter(fileName);
            formatter.format(jsonString);
            formatter.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static Spidermen readJson(String fileName){
        Gson gson = setupGson(gsonBuilder);
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))) {
            return gson.fromJson(bufferedReader, Spidermen.class);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    private static Gson setupGson(GsonBuilder gsonBuilder){
        gsonBuilder.setPrettyPrinting();
        gsonBuilder.registerTypeAdapter(LocalDate.class, new LocalDateGsonAdapter().nullSafe());
        return gsonBuilder.create();
    }
}
