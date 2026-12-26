package com.example.thechallenge;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.util.Locale;

public class MeldingenController {

    // Voorbeeldprijzen per uur (00:00 t/m 23:00), in euro per kWh
    private static final double[] PRIJZEN = {
            0.21, 0.20, 0.19, 0.19, 0.20, 0.22,   // 00 - 05: goedkoop
            0.29, 0.33, 0.32, 0.30, 0.29, 0.31,   // 06 - 11
            0.31, 0.29, 0.29, 0.30, 0.32, 0.36,   // 12 - 17
            0.46, 0.44, 0.36, 0.32, 0.30, 0.23    // 18 - 19 piek, 23 goedkoop
    };
    private static final Locale NL = Locale.forLanguageTag("nl-NL");

    @FXML private HBox navbar;
    @FXML private VBox alertCard;
    @FXML private Button herinnerButton;
    @FXML private Button negerenButton;
    @FXML private VBox historyList;
    @FXML private HBox grafiek;

    @FXML
    private void initialize() {
        // "Meldingen" in de navbar op actief zetten
        Node knop = navbar.lookup("#notificationsButton");
        if (knop != null) {
            knop.getStyleClass().add("nav-button-active");
        }

        // Alle bestaande regels bij "Eerdere meldingen" klikbaar maken
        for (Node n : historyList.getChildren()) {
            if (n instanceof HBox && n.getStyleClass().contains("history-row")) {
                maakKlikbaar((HBox) n);
            }
        }

        // Prijs tonen bij hover over de staven
        voegPrijzenToe();
    }

    @FXML
    private void herinnerMe() {
        herinnerButton.setText("Herinnering staat aan voor 23:00 ✓");
        herinnerButton.setDisable(true);
        negerenButton.setVisible(false);
        negerenButton.setManaged(false);
        voegToeAanGeschiedenis("Vandaag 17:30", "Herinnering ingesteld voor 23:00");
    }

    @FXML
    private void negeren() {
        alertCard.setVisible(false);
        alertCard.setManaged(false);
        voegToeAanGeschiedenis("Vandaag 17:30", "Piekuurmelding genegeerd");
    }

    private void voegToeAanGeschiedenis(String tijd, String tekst) {
        Label tijdLabel = new Label(tijd);
        tijdLabel.getStyleClass().add("history-time");
        Label tekstLabel = new Label(tekst);
        tekstLabel.getStyleClass().add("history-text");
        HBox rij = new HBox(6, tijdLabel, tekstLabel);
        rij.getStyleClass().add("history-row");
        maakKlikbaar(rij);
        historyList.getChildren().add(1, rij);
    }

    private void maakKlikbaar(HBox rij) {
        rij.setOnMouseClicked(event -> selecteer(rij));
    }

    private void selecteer(HBox gekozen) {
        for (Node n : historyList.getChildren()) {
            n.getStyleClass().remove("history-row-selected");
        }
        gekozen.getStyleClass().add("history-row-selected");
    }

    private void voegPrijzenToe() {
        for (int uur = 0; uur < grafiek.getChildren().size() && uur < PRIJZEN.length; uur++) {
            // Elke kolom is een VBox met eerst de staaf (Region) en dan het uur (Label)
            VBox kolom = (VBox) grafiek.getChildren().get(uur);
            Node staaf = kolom.getChildren().get(0);

            String soort;
            if (uur == 18 || uur == 19) {
                soort = "Piekuur (duurder)";
            } else if (uur >= 23 || uur <= 5) {
                soort = "Goedkoop moment";
            } else {
                soort = "Normaal tarief";
            }

            String tekst = String.format(NL, "%02d:00 - %02d:00\n€ %.2f per kWh\n%s",
                    uur, (uur + 1) % 24, PRIJZEN[uur], soort);

            Tooltip tip = new Tooltip(tekst);
            tip.setShowDelay(Duration.millis(100));
            tip.setStyle("-fx-background-color: #0e151c; -fx-text-fill: #ffffff; "
                    + "-fx-font-size: 13px; -fx-background-radius: 8; -fx-padding: 8 12 8 12;");
            Tooltip.install(staaf, tip);
        }
    }
}