package agh.po.symulatorgui;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javafx.beans.binding.BooleanBinding;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import symulator.Samochod;
import symulator.Silnik;
import symulator.SkrzyniaBiegow;
import javafx.scene.control.Alert;

public class SamochodController {
    private final Map<String, Samochod> samochody = new LinkedHashMap<>();

    @FXML
    private ComboBox<String> carComboBox;
    @FXML
    private Button startButton;
    @FXML
    private Button stopButton;
    @FXML
    private Button gearUpButton;
    @FXML
    private Button gearDownButton;
    @FXML
    private Label statusLabel;

    @FXML
    private void initialize() {
        samochody.put("Toyota Yaris",
                new Samochod(new Silnik(6000), new SkrzyniaBiegow(5)));
        samochody.put("Volkswagen Golf",
                new Samochod(new Silnik(6000), new SkrzyniaBiegow(6)));

        carComboBox.getItems().setAll(samochody.keySet());

        BooleanBinding brakWyboru = carComboBox.valueProperty().isNull();
        for (Button przycisk : List.of(startButton, stopButton, gearUpButton, gearDownButton)) {
            przycisk.disableProperty().bind(brakWyboru);
        }

        carComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onCarSelected() {
        statusLabel.setText("");
    }

    @FXML
    private void onStartButton() {
        wybranySamochod().wlacz();
        statusLabel.setText("Włączono " + carComboBox.getValue() + ".");
    }

    @FXML
    private void onStopButton() {
        wybranySamochod().wylacz();
        statusLabel.setText("Wyłączono " + carComboBox.getValue() + ". Bieg: 0");
    }

    @FXML
    private void onGearUpButton() {
        pokazBiegPoZmianie(1);
    }

    @FXML
    private void onGearDownButton() {
        pokazBiegPoZmianie(-1);
    }

    private Samochod wybranySamochod() {
        return samochody.get(carComboBox.getValue());
    }

    private void pokazBiegPoZmianie(int roznica) {
        SkrzyniaBiegow skrzynia = wybranySamochod().getSkrzynia();

        try {
            skrzynia.zmienBieg(skrzynia.getBieg() + roznica);
            statusLabel.setText("Bieg: " + skrzynia.getBieg());
        } catch (IllegalStateException | IllegalArgumentException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Błąd zmiany biegu");
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
}

