package agh.po.symulatorgui;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import symulator.Komponent;
import symulator.Samochod;
import symulator.Silnik;
import symulator.SkrzyniaBiegow;
import symulator.Sprzeglo;

public class SamochodController {

    private static final int KROK_OBROTOW = 500;
    private static final Locale PL = Locale.forLanguageTag("pl-PL");

    private record DaneAuta(
            SamochodNaMapie samochod,
            String rejestracja,
            int wagaKg
    ) {}

    private final Map<String, DaneAuta> samochody =
            new LinkedHashMap<>();

    @FXML private ComboBox<String> carComboBox;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private Label carIconLabel;
    @FXML private Button driveButton;
    @FXML private Label statusLabel;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    @FXML private Label engineInfoLabel;
    @FXML private TextField rpmTextField;
    @FXML private Button gasUpButton;
    @FXML private Button gasDownButton;

    @FXML private Label gearInfoLabel;
    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;

    @FXML private Label clutchInfoLabel;
    @FXML private TextField clutchTextField;
    @FXML private Button clutchPressButton;
    @FXML private Button clutchReleaseButton;

    @FXML
    private void initialize() {

        // Toyota Yaris

        Silnik silnikYaris = new Silnik(
                "Benzynowy 1.3", 100, 5500, 6000);

        Sprzeglo sprzegloYaris = new Sprzeglo(
                "Jednotarczowe 190 mm", 6.5, 650);

        SkrzyniaBiegow skrzyniaYaris = new SkrzyniaBiegow(
                "Manualna 5-biegowa", 35, 2200,
                5, sprzegloYaris);

        // Volkswagen Golf

        Silnik silnikGolf = new Silnik(
                "Benzynowy 1.5", 125, 8200, 6000);

        Sprzeglo sprzegloGolf = new Sprzeglo(
                "Jednotarczowe 228 mm", 8, 950);

        SkrzyniaBiegow skrzyniaGolf = new SkrzyniaBiegow(
                "Manualna 6-biegowa", 48, 3500,
                6, sprzegloGolf);

        // Dodanie samochodów do mapy

        samochody.put("Toyota Yaris", new DaneAuta(
                new SamochodNaMapie(
                        silnikYaris, skrzyniaYaris),
                "KR 12345", 1100));

        samochody.put("Volkswagen Golf", new DaneAuta(
                new SamochodNaMapie(
                        silnikGolf, skrzyniaGolf),
                "KR 67890", 1350));

        // Pola tylko do odczytu

        for (TextField pole : List.of(
                registrationTextField,
                weightTextField,
                speedTextField,
                rpmTextField,
                gearTextField,
                clutchTextField)) {

            pole.setEditable(false);
        }

        // Lista samochodów

        carComboBox.getItems().setAll(samochody.keySet());

        if (carComboBox.getOnAction() == null) {
            carComboBox.setOnAction(
                    event -> onCarSelected());
        }

        carComboBox.getSelectionModel().selectFirst();

        refresh();
    }

    @FXML
    private void onCarSelected() {
        refresh();
    }

    // Wyświetlanie danych komponentów

    private void pokazKomponent(
            Label pole, Komponent komponent) {

        pole.setText(String.format(
                PL,
                "%s%nWaga %.1f kg   •   Cena %.2f zł",
                komponent.getNazwa(),
                komponent.getWaga(),
                komponent.getCena()
        ));
    }

    // Odświeżanie widoku

    private void refresh() {

        DaneAuta dane = samochody.get(
                carComboBox.getValue());

        boolean brakWyboru = dane == null;

        carIconLabel.setVisible(!brakWyboru);

        if (driveButton != null) {
            driveButton.setDisable(brakWyboru);
        }

        for (Button przycisk : List.of(
                gasUpButton,
                gasDownButton,
                gearUpButton,
                gearDownButton,
                clutchPressButton,
                clutchReleaseButton)) {

            przycisk.setDisable(brakWyboru);
        }

        if (brakWyboru) {

            startButton.setDisable(true);
            stopButton.setDisable(true);

            statusLabel.setText("Wybierz samochód");

            engineInfoLabel.setText("");
            gearInfoLabel.setText("");
            clutchInfoLabel.setText("");

            for (TextField pole : List.of(
                    registrationTextField,
                    weightTextField,
                    speedTextField,
                    rpmTextField,
                    gearTextField,
                    clutchTextField)) {

                pole.clear();
            }

            return;
        }

        SamochodNaMapie samochod = dane.samochod();

        Silnik silnik = samochod.getSilnik();

        SkrzyniaBiegow skrzynia =
                samochod.getSkrzynia();

        // Nazwa, waga i cena komponentów

        pokazKomponent(engineInfoLabel, silnik);

        pokazKomponent(gearInfoLabel, skrzynia);

        pokazKomponent(
                clutchInfoLabel,
                skrzynia.getSprzeglo()
        );

        // Rejestracja i waga samochodu

        registrationTextField.setText(
                dane.rejestracja());

        weightTextField.setText(
                dane.wagaKg() + " kg");

        // Prędkość

        speedTextField.setText(
                Math.round(samochod.getPredkosc())
                        + " km/h"
        );

        // Pozycja samochodu na mapie

        carIconLabel.setTranslateX(
                samochod.getPozycja().getX());

        carIconLabel.setTranslateY(
                samochod.getPozycja().getY());

        // Stan silnika

        boolean wlaczony = silnik.czyWlaczony();

        statusLabel.setText(
                wlaczony ? "Włączony" : "Wyłączony"
        );

        startButton.setDisable(wlaczony);
        stopButton.setDisable(!wlaczony);

        // Obroty silnika

        rpmTextField.setText(
                silnik.getObroty() + " obr./min"
        );

        // Aktualny bieg

        int bieg = skrzynia.getBieg();

        gearTextField.setText(
                bieg == 0 ? "0 (luz)" : String.valueOf(bieg)
        );

        // Stan sprzęgła

        clutchTextField.setText(
                skrzynia.czySprzegloWcisniete()
                        ? "Wciśnięte"
                        : "Zwolnione"
        );
    }

    // Wykonywanie operacji i obsługa wyjątków

    private void wykonaj(
            String tytulBledu,
            Consumer<SamochodNaMapie> akcja) {

        DaneAuta dane = samochody.get(
                carComboBox.getValue());

        if (dane == null) {
            return;
        }

        try {

            akcja.accept(dane.samochod());

        } catch (IllegalStateException |
                 IllegalArgumentException e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle(tytulBledu);
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }

        refresh();
    }

    // Jazda do celu

    @FXML
    private void onDriveButton() {

        wykonaj(
                "Jazda do celu",
                SamochodNaMapie::jedzDoCelu
        );
    }

    // Włączanie samochodu

    @FXML
    private void onStartButton() {

        wykonaj(
                "Błąd silnika",
                Samochod::wlacz
        );
    }

    // Wyłączanie samochodu

    @FXML
    private void onStopButton() {

        wykonaj(
                "Błąd silnika",
                Samochod::wylacz
        );
    }

    // Dodawanie gazu

    @FXML
    private void onGasUpButton() {

        wykonaj(
                "Błąd silnika",
                auto -> auto.getSilnik()
                        .zwiekszObroty(KROK_OBROTOW)
        );
    }

    // Ujmowanie gazu

    @FXML
    private void onGasDownButton() {

        wykonaj(
                "Błąd silnika",
                auto -> auto.getSilnik()
                        .zmniejszObroty(KROK_OBROTOW)
        );
    }

    // Wciśnięcie sprzęgła

    @FXML
    private void onClutchPressButton() {

        wykonaj(
                "Błąd sprzęgła",
                auto -> auto.getSkrzynia()
                        .wcisnijSprzeglo()
        );
    }

    // Zwolnienie sprzęgła

    @FXML
    private void onClutchReleaseButton() {

        wykonaj(
                "Błąd sprzęgła",
                auto -> auto.getSkrzynia()
                        .puscSprzeglo()
        );
    }

    // Zwiększenie biegu

    @FXML
    private void onGearUpButton() {
        pokazBiegPoZmianie(1);
    }

    // Zmniejszenie biegu

    @FXML
    private void onGearDownButton() {
        pokazBiegPoZmianie(-1);
    }

    // Zmiana biegu

    private void pokazBiegPoZmianie(int roznica) {

        wykonaj("Błąd zmiany biegu", auto -> {

            SkrzyniaBiegow skrzynia = auto.getSkrzynia();

            skrzynia.zmienBieg(
                    skrzynia.getBieg() + roznica
            );
        });
    }
}