package be.kdg;

import be.kdg.data.Data;
import be.kdg.generics.PriorityQueue;
import be.kdg.model.Gender;
import be.kdg.model.Spiderman;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

public class Demo_2 {
    public static void main(String[] args) {
        var myQueue = new PriorityQueue<String>();
        myQueue.enqueue("Tokio", 2);
        myQueue.enqueue("Denver", 5);
        myQueue.enqueue("Rio", 2);
        myQueue.enqueue("Oslo", 3);
        System.out.println("Overzicht van de PriorityQueue:");
        System.out.println(myQueue.toString());
        System.out.println("aantal: " + myQueue.getSize());
        System.out.println("positie van Tokio: " + myQueue.search("Tokio"));
        System.out.println("positie van Nairobi: " + myQueue.search("Nairobi"));
        for(int i = 0; i < 4; i++) {
            System.out.println("Dequeue: " + myQueue.dequeue());
        }
        System.out.println("Size na dequeue: " + myQueue.getSize());

        //Maak een PriorityQueue met elementen van de basisklasse. Gebruik de klasse Data om elementen aan de
        //PriorityQueue toe te voegen en geef telkens als prioriteit een randomwaarde mee (1 tem 5).
        //Probeer alle functionaliteiten uit!
        var random = new Random();
        var spidermanQueue = new PriorityQueue<Spiderman>();
        for (Spiderman sp : Data.getData()) {
            spidermanQueue.enqueue(sp,random.nextInt(1,  6));
        }

        System.out.println("\nOverzicht van de PriorityQueue:");
        System.out.println(spidermanQueue);
        System.out.println("aantal: " + spidermanQueue.getSize());
        var spman = new Spiderman("Peter Porker", "Spider-Ham", 1.57, 8311, Gender.UNKNOWN, LocalDate.of(1983,11,21));
        var spman2 = new Spiderman("Peter Parker", "Spider-Noir", 1.78, 90214, Gender.MAN, LocalDate.of(2008,12,17));
        System.out.println("positie van Spider-Ham: " + spidermanQueue.search(spman));
        System.out.println("positie van Spider-Noir: " + spidermanQueue.search(spman2));
        System.out.println();
        for(int i = 1; i < spidermanQueue.getSize(); i++) {
            System.out.println("Dequeue: " + spidermanQueue.dequeue());
        }
        System.out.println("\nSize na dequeue: " + spidermanQueue.getSize());
        System.out.println(spidermanQueue);

        //vervang in de main van Demo_2 alle declaraties door het keyword var.
    }
}
