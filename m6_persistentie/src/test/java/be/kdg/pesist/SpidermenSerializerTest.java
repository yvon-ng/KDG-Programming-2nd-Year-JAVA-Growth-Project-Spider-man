package be.kdg.pesist;

import be.kdg.data.Data;
import be.kdg.model.Spidermen;
import be.kdg.persist.SpidermenSerializer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

//Test class for SpidermanSerializer class
public class SpidermenSerializerTest {
    private Spidermen spidermen;
    private SpidermenSerializer serializer;

    //Voorzie een @BeforeEach methode die de XxxSerializer aanmaakt en het multiobject vult vanuit de dataklasse.
    @BeforeEach
    void setup(){
        spidermen = new Spidermen(Data.getData());
        serializer = new SpidermenSerializer("spidermen");
    }

    //Schrijf een testmethode testSerialize die controleert of er geen IOException optreedt bij het serialiseren
    @Test
    public void testSerialize(){
        assertDoesNotThrow(() -> serializer.serialize(spidermen), "serializer zou IOException throwen als het de file niet vindt!");
    }

    //Schrijf een testmethode die via assertEquals controleert of het gedeserialiseerd object
    //dezelfde inhoud bevat als het oorspronkelijk multiobject en er geen exception optreedt.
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
