package be.kdg.parsing;

import be.kdg.model.Spiderman;
import be.kdg.model.Spidermen;
import com.sun.xml.txw2.output.IndentingXMLStreamWriter;

import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class SpidermenStaxParser {
    //Voorzie hier 2 private attributen: een object van de multiklasse en een XMLStreamWriter.
    //attributes
    private Spidermen spidermen;
    private IndentingXMLStreamWriter writer; //Kan zijn dat mnr tool dit niet count (omdat het niet XMLStreamWriter)

    //constructors
    //Voorzie ook een constructor met 2 parameters: de multiklasse en een String met het pad waarnaar we de data gaan wegschrijven
    public SpidermenStaxParser(Spidermen spidermen, String path) {
        this.spidermen = spidermen;
        try {
            FileWriter fileWriter = new FileWriter(path, StandardCharsets.UTF_8);
            XMLStreamWriter streamWriter = XMLOutputFactory.newInstance().createXMLStreamWriter(fileWriter);
            this.writer = new IndentingXMLStreamWriter(streamWriter);
        } catch (IOException | XMLStreamException e) {
            throw new RuntimeException(e);
        }
    }

    //methodes
    //Voorzie een methode die het volledige multiobject via StAX wegschrijft.
    public void staxWriteXML() {
        try {
            writer.writeStartDocument();
            writer.writeStartElement("spidermen");
            for (Spiderman s : spidermen.getSpidermen()) {
                writeElement(s);
            }
            writer.writeEndElement();
            writer.writeEndDocument();
            writer.close();
        } catch (XMLStreamException e) {
            throw new RuntimeException(e);
        }
    }

    private void writeElement(Spiderman spiderman) throws XMLStreamException {
            writer.writeStartElement("spiderman");

            writer.writeAttribute("release-date", spiderman.getReleaseDate().toString()); //Eén van de attributes van het basisobject gebruik je als xml-attribute
            writeElement("real-name", spiderman.getRealName());
            writeElement("alias", spiderman.getAlias());
            writeElement("height", spiderman.getHeight() + ""); //alle waardes omzetten naar string
            writeElement("earth", spiderman.getEarth() + ""); //alle waardes omzetten naar string
            writeElement("gender", spiderman.getGender().toString()); //alle waardes omzetten naar string

            writer.writeEndElement(); //spiderman
    }

    //Vermijd redundante code: schrijf elk element weg via een afzonderlijke private methode (using method overloading)
    private void writeElement(String elementName, String value) throws XMLStreamException {
        writer.writeStartElement(elementName);
        writer.writeCharacters(value);
        writer.writeEndElement();
    }
}
