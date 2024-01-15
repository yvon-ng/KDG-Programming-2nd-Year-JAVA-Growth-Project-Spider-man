package be.kdg.persist;

import be.kdg.model.Spidermen;

import java.io.*;

public class SpidermenSerializer {
    //attributes
    private final String FILENAME;

    //constructors
    public SpidermenSerializer(String FILENAME) {
        this.FILENAME = FILENAME;
    }

    //methodes
    public void serialize(Spidermen spidermen) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("db/"+FILENAME+".ser"));
    }

    public Spidermen deserialize() throws IOException, ClassNotFoundException{
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("db/"+FILENAME+".ser"));
        return (Spidermen)ois.readObject();
    }
}
