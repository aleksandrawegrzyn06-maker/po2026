package agh.po.symulatorgui;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SamochodApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("samochod-view.fxml"));
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Symulator samochodu");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}