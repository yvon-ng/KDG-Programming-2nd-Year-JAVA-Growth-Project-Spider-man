package be.kdg.parsing;

import be.kdg.data.Data;
import be.kdg.model.Spidermen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParserTest {

    private Spidermen spidermen;

    //TODO vraag mnr fout in in de groeiproject?
    // data wordt dubbel geschreven in de files door beforeEach
    // - afhankelijk van hoeveel testen er zijn. Quick fix: beforeAll
    @BeforeEach
    public void setup(){
        spidermen = new Spidermen(Data.getData()); //TODO vraag meneer als je alles runt, is staxxml dubbel data (wss door before each)
    }

    @Test
    public void testStaxDom(){
        SpidermenStaxParser spidermenStaxParser = new SpidermenStaxParser(spidermen,"datafiles/staxSpidermen.xml");
        spidermenStaxParser.staxWriteXML();
        Spidermen spidermenFromXMLFile = SpidermenDomParser.domReadXML("datafiles/staxSpidermen.xml");
        assertEquals(spidermenFromXMLFile.getSpidermen(), spidermen.getSpidermen(), "De twee lijsten zouden dezelfde spiderman moeten bevatten in dezelfde volgorde");
    }

    @Test
    public void testJaxb(){
        SpidermenJaxbParser.JaxbWriteXml("datafiles/jaxbSpidermen.xml", spidermen);
        Spidermen spidermenFromXML = SpidermenJaxbParser.JaxbReadXml("datafiles/jaxbSpidermen.xml", spidermen.getClass());
        assertEquals(spidermenFromXML.getSpidermen(), spidermen.getSpidermen(), "De twee lijsten zouden dezelfde spiderman moeten bevatten in dezelfde volgorde");
    }

    @Test
    public void testGson(){
        SpidermenGsonParser.writeJson(spidermen, "datafiles/spidermen.json");
        Spidermen spidermenFromJson = SpidermenGsonParser.readJson("datafiles/spidermen.json");
        assertEquals(spidermenFromJson.getSpidermen(), spidermen.getSpidermen(), "De twee lijsten zouden dezelfde spiderman moeten bevatten in dezelfde volgorde");
    }
}
