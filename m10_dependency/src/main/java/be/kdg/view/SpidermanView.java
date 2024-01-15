package be.kdg.view;

import be.kdg.model.Spiderman;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

import java.time.LocalDate;

public class SpidermanView extends BorderPane {

    //attributes
    //Voorzie een TableView, een aantal TextFields en een DatePicker.
    private TableView tvSpidermen;
    private TextField tfRealName;
    private TextField tfEarth;
    private DatePicker dpReleaseDate;
    private Button btnAdd;

    public SpidermanView() {
        this.tvSpidermen = new TableView<>();
        this.tfRealName = new TextField();
        tfRealName.setPromptText("Real Name");
        this.tfEarth = new TextField();
        tfEarth.setPromptText("Earth Number");
        this.dpReleaseDate = new DatePicker();
        dpReleaseDate.setPromptText("Release Date");
        this.btnAdd = new Button("Add");
        this.btnAdd.setPrefWidth(65);
        super.setCenter(tvSpidermen);
        BorderPane.setMargin(tvSpidermen, new Insets(10));
        TableColumn<String, Spiderman> column1 = new TableColumn<>("Real Name");
        column1.setCellValueFactory(new PropertyValueFactory<>("realName"));
        TableColumn<Integer, Spiderman> column2 = new TableColumn<>("Earth");
        column2.setCellValueFactory(new PropertyValueFactory<>("earth"));
        TableColumn<LocalDate, Spiderman> column3 = new TableColumn<>("Release Date");
        column3.setCellValueFactory(new PropertyValueFactory<>("releaseDate"));
        tvSpidermen.getColumns().addAll(column1, column2, column3);
        HBox hbBottom = new HBox(tfRealName, tfEarth, dpReleaseDate, btnAdd);
        hbBottom.setSpacing(10);
        super.setBottom(hbBottom);
        BorderPane.setMargin(hbBottom, new Insets(10));
    }

    //Voorzie in de viewklasse ook package-private getters voor deze componenten, zodat de presenter (die in dezelfde package zit) de belangrijke componenten kan benaderen.

    TableView getTvSpidermen() {
        return tvSpidermen;
    }

    TextField getTfRealName() {
        return tfRealName;
    }

    TextField getTfEarth() {
        return tfEarth;
    }

    DatePicker getDpReleaseDate() {
        return dpReleaseDate;
    }

    Button getBtnAdd() {
        return btnAdd;
    }
}
