package be.kdg.pesist;

import be.kdg.data.Data;
import be.kdg.model.Spidermen;
import be.kdg.persist.SpidermenSerializer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class SpidermenSerializerTest {
    private Spidermen spidermen;
    private SpidermenSerializer serializer;


    @BeforeEach
    void setup(){
        spidermen = new Spidermen(Data.getData());
        serializer = new SpidermenSerializer("spidermen");
    }

    @Test
    public void testSerialize(){
        assertDoesNotThrow(() -> serializer.serialize(spidermen), "serializer zou IOException throwen als het de file niet vindt!");
    }

    @Test
    public void testDeserialize(){
        try{
            Spidermen spidermenGelijk = serializer.deserialize();
            assertEquals(spidermenGelijk, spidermen, "Deserialized spidermen object zou gelijk moeten zijn aan het originele object");
        }catch (IOException | ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
    }
}
