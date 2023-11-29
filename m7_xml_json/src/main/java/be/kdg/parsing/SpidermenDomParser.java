package be.kdg.parsing;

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

public class SpidermenDomParser {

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
                System.out.println(); //TODO
                System.out.println();
            }
        } catch (ParserConfigurationException | SAXException | IOException e) {
            throw new RuntimeException(e);
        }
    }
}
