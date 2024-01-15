package be.kdg.parsing;

import be.kdg.data.Data;
import be.kdg.model.Spidermen;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParserTest {
    //static attributes
    private static Spidermen spidermen;

    // vraag mnr of er een fout in de groeiproject zit?
    // data wordt dubbel geschreven in de files door beforeEach,
    // afhankelijk van hoeveel testen er zijn. Quick fix: beforeAll ipv BeforeEach
    @BeforeAll
    public static void setup(){
        //Schrijf een @BeforeEach-methode: vraag aan de klasse Data een gevulde List met basisobjecten en maak daarmee een multiobject
        spidermen = new Spidermen(Data.getData());
    }

    //Schrijf een testmethode testStaxDom. Creëer daar de XxxStaxParser
    @Test
    public void testStaxDom(){
        SpidermenStaxParser spidermenStaxParser = new SpidermenStaxParser(spidermen,"datafiles/staxSpidermen.xml");
        spidermenStaxParser.staxWriteXML(); //roep de methode staxWriteXML op.
        Spidermen spidermenFromXMLFile = SpidermenDomParser.domReadXML("datafiles/staxSpidermen.xml"); //Roep vervolgens de methode domReadXml en vang de returnwaarde op in een nieuw multiobject.

        //Vergelijk het oorspronkelijke en het ingelezen multiobject met elkaar.
        assertEquals(spidermenFromXMLFile.getSpidermen(), spidermen.getSpidermen(), "De twee lijsten zouden dezelfde spiderman moeten bevatten in dezelfde volgorde");
    }

    //schrijf het multiobject weg met JAXB, lees opnieuw in en vergelijk het oorspronkelijke met het ingelezen multiobject.
    @Test
    public void testJaxb(){
        SpidermenJaxbParser.JaxbWriteXml("datafiles/jaxbSpidermen.xml", spidermen);
        Spidermen spidermenFromXML = SpidermenJaxbParser.JaxbReadXml("datafiles/jaxbSpidermen.xml", spidermen.getClass());
        assertEquals(spidermenFromXML.getSpidermen(), spidermen.getSpidermen(), "De twee lijsten zouden dezelfde spiderman moeten bevatten in dezelfde volgorde");
    }

    //Voeg een testmethode testGson toe in ParserTest en controleer de correcte werking
    @Test
    public void testGson(){
        // "[]" zie je een voorbeeld waarbij een List van basisobjecten werd weggeschreven
        // "{}" zie je een voorbeeld waarbij het multiobject werd weggeschreven
        // zie SpidermenGsonParser class en groeiproject
        SpidermenGsonParser.writeJson(spidermen, "datafiles/spidermen.json");
        Spidermen spidermenFromJson = SpidermenGsonParser.readJson("datafiles/spidermen.json");
        assertEquals(spidermenFromJson.getSpidermen(), spidermen.getSpidermen(), "De twee lijsten zouden dezelfde spiderman moeten bevatten in dezelfde volgorde");
    }
}
