package be.kdg.parsing;

import be.kdg.data.Data;
import be.kdg.model.Spidermen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParserTest {

    private Spidermen spidermen;

    @BeforeEach
    public void setup(){
        spidermen = new Spidermen(Data.getData());
    }

    @Test
    public void testStaxDom(){
        SpidermenStaxParser spidermenStaxParser = new SpidermenStaxParser(spidermen,"datafiles/staxSpidermen.xml");
        spidermenStaxParser.staxWriteXML();
    }
}
