package be.kdg.view;

import be.kdg.exceptions.SpidermanException;
import be.kdg.model.Spiderman;
import be.kdg.service.SpidermanService;
import be.kdg.service.SpidermenServiceImp1;
import javafx.collections.FXCollections;
import javafx.scene.control.Alert;

import java.util.List;

public class SpidermanPresenter {
    private SpidermanService spidermenService;
    private SpidermanView spidermanView;

    public SpidermanPresenter(SpidermanService spidermenService, SpidermanView spidermanView) {
        this.spidermenService = spidermenService;
        this.spidermanView = spidermanView;
        AddEventHandlers();
        loadSpidermen();
    }

    private void AddEventHandlers() {
        spidermanView.getBtnAdd().setOnAction(event -> {
            try{
                spidermenService.addSpiderman(spidermanView.getTfRealName().getText(), spidermanView.getTfEarth().getText(), spidermanView.getDpReleaseDate().getValue());
                loadSpidermen();
            }catch (SpidermanException e){
                new Alert(Alert.AlertType.ERROR, "Failed to add spiderman:\n" + e.getMessage()).showAndWait();
            }
        });
    }

    private void loadSpidermen() {
        try{
            List<Spiderman> spidermanList = spidermenService.getAllSpidermen();
            spidermanView.getTvSpidermen().setItems(FXCollections.observableList(spidermanList));
        }catch (SpidermanException e){
            new Alert(Alert.AlertType.ERROR, "Failed to load spidermen:\n" + e.getMessage()).showAndWait();
        }
    }
}
