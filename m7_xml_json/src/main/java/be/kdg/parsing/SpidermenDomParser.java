package be.kdg.parsing;

import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.Spidermen;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SpidermenDomParser {
    //static attributes
    private static List<Spiderman> spidermenList = new ArrayList<>();

    //het xml-bestand met DOM-technologie in te lezen en om te zetten naar Java objecten
    public static Spidermen domReadXML(String filename){
        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(new File(filename)); //Parse the XML file into a Document
            Element rootElement = doc.getDocumentElement(); // Get the root element of the XML document
            NodeList spidermanNodes = rootElement.getChildNodes(); // Get the list of child nodes (Spiderman elements) from the root element

            // Iterate through each Spiderman element
            for (int i = 0; i < spidermanNodes.getLength(); i++) {
                if(spidermanNodes.item(i).getNodeType() != Node.ELEMENT_NODE){
                    continue;
                }
                // Convert the current element to an Element object
                Element e = (Element) spidermanNodes.item(i);

                // Extract data from XML and create a Spiderman object
                String realname = e.getElementsByTagName("real-name").item(0).getTextContent();
                String alias = e.getElementsByTagName("alias").item(0).getTextContent();
                double height = Double.parseDouble(e.getElementsByTagName("height").item(0).getTextContent()); //alle waarden komen als string binnen dus nog omzetten
                int earth = Integer.parseInt(e.getElementsByTagName("earth").item(0).getTextContent()); //idem als hierboven
                Gender gender = Gender.valueOf(e.getElementsByTagName("gender").item(0).getTextContent()); //idem als hierboven
                LocalDate realeaseDate = LocalDate.parse(e.getAttribute("release-date")); //idem als hierboven
                Spiderman spiderman = new Spiderman(realname, alias, height, earth, gender, realeaseDate);

                spidermenList.add(spiderman);
            }
        } catch (ParserConfigurationException | SAXException | IOException e) {
            throw new RuntimeException(e);
        }
        //De returnwaarde is een gevuld multiobject (Spidermen)
        return new Spidermen(spidermenList);
    }
}
