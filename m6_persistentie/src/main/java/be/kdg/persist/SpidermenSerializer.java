package be.kdg.persist;

import be.kdg.model.Spidermen;

import java.io.*;

public class SpidermenSerializer {
    private final String FILENAME;

    public SpidermenSerializer(String FILENAME) {
        this.FILENAME = FILENAME;
    }

    public void serialize(Spidermen spidermen) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("db/"+FILENAME+".ser"));
    }

    public Spidermen deserialize() throws IOException, ClassNotFoundException{
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("db/"+FILENAME+".ser"));
        return (Spidermen)ois.readObject();
    }
}
