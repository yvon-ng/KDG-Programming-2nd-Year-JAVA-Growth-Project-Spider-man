package be.kdg.parsing;

import be.kdg.model.Spiderman;
import be.kdg.model.Spidermen;
import com.sun.xml.txw2.output.IndentingXMLStreamWriter;

import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;

public class SpidermenStaxParser {
    private Spidermen spidermen;
    private IndentingXMLStreamWriter writer; // TODO: Kan zijn dat mnr tool dit niet count

    public SpidermenStaxParser(Spidermen spidermen, String path) {
        this.spidermen = spidermen;
        try {
            FileWriter fileWriter = new FileWriter(path, StandardCharsets.UTF_8);
            XMLStreamWriter streamWriter = XMLOutputFactory.newInstance().createXMLStreamWriter(fileWriter);
            writer = new IndentingXMLStreamWriter(streamWriter);
        } catch (IOException | XMLStreamException e) {
            throw new RuntimeException(e);
        }
    }


    public void staxWriteXML() {
        try {
            writer.writeStartDocument();
            writer.writeStartElement("spidermen");
            for (Spiderman s : spidermen.getSpidermen()) {
                writeElement(s);
            }
            writer.writeEndElement();
            writer.close();
        }catch(XMLStreamException e){
                throw new RuntimeException(e);
        }
    }

        private void writeElement (Spiderman spiderman){
            try {
                writer.writeStartElement("spiderman");

                writer.writeAttribute("ReleaseDate", spiderman.getReleaseDate().toString());
                writer.writeStartElement("realname");
                writer.writeCharacters(spiderman.getRealName());
                writer.writeEndElement(); //realname
                writer.writeStartElement("alias");
                writer.writeCharacters(spiderman.getAlias());
                writer.writeEndElement(); // alias
                writer.writeStartElement("height");
                writer.writeCharacters(spiderman.getHeight()+"");
                writer.writeEndElement(); // height
                writer.writeStartElement("earth");
                writer.writeCharacters(spiderman.getEarth()+"");
                writer.writeEndElement(); // earth
                writer.writeStartElement("gender");
                writer.writeCharacters(spiderman.getGender().toString());
                writer.writeEndElement(); // gender

                writer.writeEndElement(); //spiderman

            } catch (XMLStreamException e) {
                throw new RuntimeException(e);
            }
        }
    }
