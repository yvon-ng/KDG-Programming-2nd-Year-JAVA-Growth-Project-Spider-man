package be.kdg.parsing;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.File;

public class SpidermenJaxbParser {
    public static void JaxbWriteXml(String file, Object root){
        try {
            JAXBContext jc = JAXBContext.newInstance(root.getClass());
            Marshaller marshaller = jc.createMarshaller(); //Van java naar xml produceren
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true); //xml file wordt naar meerdere lijnen geindenteerd anders alles op 1 lijn
            marshaller.marshal(root, new File(file));
        } catch (JAXBException e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> T JaxbReadXml(String file, Class<T> typeParameterClass){
        try {
            JAXBContext jaxbcontext = JAXBContext.newInstance(typeParameterClass);
            Unmarshaller unmarshaller = jaxbcontext.createUnmarshaller();
            T multiObjecten = (T) unmarshaller.unmarshal(new File(file));
            return multiObjecten;
        }catch (JAXBException e) {
            throw new RuntimeException(e);
        }
    }
}
