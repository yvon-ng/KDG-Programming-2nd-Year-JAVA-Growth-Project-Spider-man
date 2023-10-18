package be.kdg;

import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.Spidermen;
import be.kdg.model.SuperHero;
import be.kdg.reflection.ReflectionTools;

import javax.management.ReflectionException;
import java.lang.reflect.InvocationTargetException;
import java.time.LocalDate;

public class Demo_3 {
    public static void main(String[] args) {
//        ReflectionTools.ClassAnalysis(SuperHero.class, Spiderman.class, Spidermen.class);
        try {
            ReflectionTools.runAnnotated(Spiderman.class);
        }catch (InvocationTargetException | NoSuchMethodException | InstantiationException | IllegalAccessException e){
            System.out.println(e.getMessage());
        }
    }
}
