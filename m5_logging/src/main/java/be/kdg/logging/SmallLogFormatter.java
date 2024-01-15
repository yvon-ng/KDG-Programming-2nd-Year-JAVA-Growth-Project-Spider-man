package be.kdg.logging;

import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.logging.LogRecord;

public class SmallLogFormatter extends java.util.logging.Formatter {
    // Doe een override van de format-methode
    @Override
    public String format(LogRecord record) {
        //Haal uit het LogRecord de noodzakelijke informatie om volgende geformatteerde String op te bouwen:
        //Om uit het LogRecord een LocalDateTime te halen gebruik je
        LocalDateTime ldt = LocalDateTime.ofInstant(record.getInstant(), ZoneId.systemDefault());

        //Om uit de record de log boodschap te halen gebruik je:
        String message = MessageFormat.format(record.getMessage(), record.getParameters());

        return String.format("%s Level: %s melding: \"%s\"\n", ldt, record.getLevel(), message);
    }
}
