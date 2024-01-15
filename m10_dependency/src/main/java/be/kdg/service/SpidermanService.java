package be.kdg.service;

import be.kdg.model.Spiderman;

import java.time.LocalDate;
import java.util.List;

public interface SpidermanService {
    List<Spiderman> getAllSpidermen();
    void addSpiderman(String realName, String earth, LocalDate releaseDate);
}
