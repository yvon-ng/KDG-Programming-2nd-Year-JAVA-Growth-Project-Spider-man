package be.kdg;

import be.kdg.database.SpidermanDao;
import be.kdg.database.SpidermanDbDao;
import be.kdg.service.SpidermanService;
import be.kdg.service.SpidermenServiceImp1;
import be.kdg.view.SpidermanPresenter;
import be.kdg.view.SpidermanView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        //In de methode start instantieer je de dao, de service, de view en de presenter.
        SpidermanDao spidermanDbDao = SpidermanDbDao.getInstance();
        SpidermanView spidermanView = new SpidermanView();
        SpidermanService serviceImp1 = new SpidermenServiceImp1(spidermanDbDao);
        new SpidermanPresenter(serviceImp1, spidermanView);
        Scene scene = new Scene(spidermanView);
        primaryStage.setTitle("Spiderman");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) { //moet via graddle runnen anders werkt het niet
        launch(args);
    }

}