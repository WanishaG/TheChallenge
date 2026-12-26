package com.example.thechallenge;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class BuurtController {

    private static final Locale NL = Locale.forLanguageTag("nl-NL");
    private static final int TOTAAL_HUISHOUDENS = 24;

    @FXML private NavbarController navbarController;
    @FXML private Button todayButton;
    @FXML private Button weekButton;
    @FXML private Button monthButton;
    @FXML private VBox rankingRows;
    @FXML private Label positionLabel;
    @FXML private Label positionTotalLabel;
    @FXML private Label positionSavingLabel;

    @FXML
    public void initialize() {
        navbarController.setActivePage("buurt");
        toonWeek();
    }

    // ---------- Periodeknoppen ----------

    @FXML
    private void toonVandaag() {
        toonPeriode(todayButton, "vandaag", vandaagData());
    }

    @FXML
    private void toonWeek() {
        toonPeriode(weekButton, "deze week", weekData());
    }

    @FXML
    private void toonMaand() {
        toonPeriode(monthButton, "deze maand", maandData());
    }

    private void toonPeriode(Button actieveKnop, String periodeTekst, List<Huishouden> data) {
        zetActieveKnop(actieveKnop);

        List<Huishouden> gesorteerd = new ArrayList<>(data);
        gesorteerd.sort(Comparator.comparingInt(Huishouden::besparingProcent).reversed());

        vulRanglijst(gesorteerd);
        vulPositie(gesorteerd, periodeTekst);
    }

    private void zetActieveKnop(Button actieveKnop) {
        for (Button knop : List.of(todayButton, weekButton, monthButton)) {
            knop.getStyleClass().setAll("period-button");
        }
        actieveKnop.getStyleClass().setAll("period-button-active");
    }

    // ---------- Ranglijst opbouwen ----------

    private void vulRanglijst(List<Huishouden> huishoudens) {
        rankingRows.getChildren().clear();

        for (int i = 0; i < huishoudens.size(); i++) {
            Huishouden h = huishoudens.get(i);

            HBox rij = new HBox(
                    cel(String.valueOf(i + 1), "col-rank"),
                    cel(h.naam(), "col-name"),
                    cel(String.format(NL, "%.1f kWh", h.verbruikKwh()), "col-usage"),
                    cel(h.besparingProcent() + "%", "col-saving", "saving-cell"),
                    cel(h.streakDagen() + " d", "col-streak"),
                    cel(h.niveau(), "col-level")
            );
            rij.getStyleClass().add("ranking-row");
            if (h.isJij()) {
                rij.getStyleClass().add("ranking-row-me");
            }
            rankingRows.getChildren().add(rij);
        }
    }

    private Label cel(String tekst, String... extraKlassen) {
        Label label = new Label(tekst);
        label.getStyleClass().add("rank-cell");
        label.getStyleClass().addAll(extraKlassen);
        return label;
    }

    private void vulPositie(List<Huishouden> gesorteerd, String periodeTekst) {
        for (int i = 0; i < gesorteerd.size(); i++) {
            Huishouden h = gesorteerd.get(i);
            if (h.isJij()) {
                positionLabel.setText((i + 1) + "e");
                positionTotalLabel.setText("van " + TOTAAL_HUISHOUDENS + " huishoudens");
                positionSavingLabel.setText(h.besparingProcent() + "% besparing " + periodeTekst);
                return;
            }
        }
    }

    // ---------- Demodata (later vervangen door echte meterdata) ----------

    private List<Huishouden> vandaagData() {
        return List.of(
                new Huishouden("Viktor K.", 8.1, 17, 14, "Kampioen", false),
                new Huishouden("Jan de W.", 8.6, 13, 11, "Meester", false),
                new Huishouden("Bert de V.", 8.7, 11, 5, "Uitdager", false),
                new Huishouden("Rens", 8.4, 16, 9, "Uitdager", false),
                new Huishouden("Jij", 8.9, 15, 6, "Meester", true),
                new Huishouden("Fly with Me", 9.2, 9, 4, "Meester", false),
                new Huishouden("Big Bob007", 9.4, 8, 3, "Beginner", false),
                new Huishouden("Sophie de J.", 9.8, 5, 1, "Beginner", false)
        );
    }

    private List<Huishouden> weekData() {
        return List.of(
                new Huishouden("Viktor K.", 58.2, 19, 14, "Kampioen", false),
                new Huishouden("Jan de W.", 60.1, 16, 11, "Meester", false),
                new Huishouden("Bert de V.", 60.5, 14, 5, "Uitdager", false),
                new Huishouden("Rens", 60.9, 13, 9, "Uitdager", false),
                new Huishouden("Jij", 61.4, 12, 6, "Meester", true),
                new Huishouden("Fly with Me", 64.0, 10, 4, "Meester", false),
                new Huishouden("Big Bob007", 65.2, 10, 3, "Beginner", false),
                new Huishouden("Sophie de J.", 68.3, 7, 1, "Beginner", false)
        );
    }

    private List<Huishouden> maandData() {
        return List.of(
                new Huishouden("Viktor K.", 248.0, 18, 14, "Kampioen", false),
                new Huishouden("Jan de W.", 255.3, 17, 11, "Meester", false),
                new Huishouden("Bert de V.", 259.1, 13, 5, "Uitdager", false),
                new Huishouden("Rens", 261.7, 10, 9, "Uitdager", false),
                new Huishouden("Jij", 263.4, 12, 6, "Meester", true),
                new Huishouden("Fly with Me", 270.2, 11, 4, "Meester", false),
                new Huishouden("Big Bob007", 274.8, 9, 3, "Beginner", false),
                new Huishouden("Sophie de J.", 289.5, 6, 1, "Beginner", false)
        );
    }
}
