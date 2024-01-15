package be.kdg;

import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.Spidermen;
import be.kdg.model.SuperHero;
import be.kdg.reflection.ReflectionTools;

import java.lang.reflect.InvocationTargetException;

public class Demo_3 {
    public static void main(String[] args) {
        ReflectionTools.ClassAnalysis(SuperHero.class, Spiderman.class, Spidermen.class);

        try {
            System.out.println("\n\n------------------------------------------------");
            System.out.println("Aangemaakt object door runAnnotated:");
            System.out.println(ReflectionTools.runAnnotated(Spiderman.class)); //mijn can run methodes zitten in the superhero
            System.out.println("------------------------------------------------");
        }catch (InvocationTargetException | NoSuchMethodException | InstantiationException | IllegalAccessException e){
            System.out.println("ERROR " + e.getMessage());
        }
        //niet volledig finished bij script van mnr (komt wss doordat er geen attributes meer zijn in base class (Spiderman)
    }
}
