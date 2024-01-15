package be.kdg.view;

import be.kdg.exceptions.SpidermanException;
import be.kdg.model.Spiderman;
import be.kdg.service.SpidermanService;
import be.kdg.service.SpidermenServiceImp1;
import javafx.collections.FXCollections;
import javafx.scene.control.Alert;

import java.util.List;

public class SpidermanPresenter {
    //attributes
    private SpidermanService spidermenService;
    private SpidermanView spidermanView;

    //Via de constructor komen de viewklasse en de serviceklasse binnen.
    public SpidermanPresenter(SpidermanService spidermenService, SpidermanView spidermanView) {
        this.spidermenService = spidermenService;
        this.spidermanView = spidermanView;
        AddEventHandlers();
        loadSpidermen();
    }

    private void AddEventHandlers() {
        //Doe de eventhandling van de Save-button
        spidermanView.getBtnAdd().setOnAction(event -> {
            try{
                spidermenService.addSpiderman(spidermanView.getTfRealName().getText(), spidermanView.getTfEarth().getText(), spidermanView.getDpReleaseDate().getValue());
                loadSpidermen(); //Zorg dat de TableView bij elke wijziging opnieuw gerefresht wordt.
            }catch (SpidermanException e){
                //Catch de gethrowde exceptions en toon de bijhorende foutmelding in een Alert-venster.
                new Alert(Alert.AlertType.ERROR, "Failed to add spiderman:\n" + e.getMessage()).showAndWait();
            }
        });
    }

    private void loadSpidermen() {
        try{
            List<Spiderman> spidermanList = spidermenService.getAllSpidermen();
            spidermanView.getTvSpidermen().setItems(FXCollections.observableList(spidermanList));
        }catch (SpidermanException e){
            //Catch de gethrowde exceptions en toon de bijhorende foutmelding in een Alert-venster.
            new Alert(Alert.AlertType.ERROR, "Failed to load spidermen:\n" + e.getMessage()).showAndWait();
        }
    }
}
