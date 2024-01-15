package be.kdg.parsing;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;

import java.time.LocalDate;

public class LocalDateXmlAdapter extends XmlAdapter<String, LocalDate> {
    //converts a string to a LocalDate
    @Override
    public LocalDate unmarshal(String v) throws Exception {
        return LocalDate.parse(v);
    }

    //converts a LocalDate to a string
    @Override
    public String marshal(LocalDate v) throws Exception {
        return v.toString();
    }
}
