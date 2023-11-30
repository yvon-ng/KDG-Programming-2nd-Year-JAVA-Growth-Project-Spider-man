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

    private static List<Spiderman> spidermenList = new ArrayList<>();
    public static Spidermen domReadXML(String filename){
        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(new File(filename));
            Element rootElement = doc.getDocumentElement();
            NodeList spidermanNodes = rootElement.getChildNodes();
            for (int i = 0; i < spidermanNodes.getLength(); i++) {
                if(spidermanNodes.item(i).getNodeType() != Node.ELEMENT_NODE){
                    continue;
                }
                Element e = (Element) spidermanNodes.item(i);
                String realname = e.getElementsByTagName("real-name").item(0).getTextContent();
                String alias = e.getElementsByTagName("alias").item(0).getTextContent();
                double height = Double.parseDouble(e.getElementsByTagName("height").item(0).getTextContent());
                int earth = Integer.parseInt(e.getElementsByTagName("earth").item(0).getTextContent());
                Gender gender = Gender.valueOf(e.getElementsByTagName("gender").item(0).getTextContent());
                LocalDate realeaseDate = LocalDate.parse(e.getAttribute("release-date"));
                Spiderman spiderman = new Spiderman(realname, alias, height, earth, gender, realeaseDate);
                spidermenList.add(spiderman);
            }
        } catch (ParserConfigurationException | SAXException | IOException e) {
            throw new RuntimeException(e);
        }
        return new Spidermen(spidermenList);
    }
}
