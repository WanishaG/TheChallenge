package com.example.thechallenge;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;

public class SettingsController {

    @FXML
    private NavbarController navbarController;

    @FXML
    private ChoiceBox<String> maxNotificationsBox;

    @FXML
    private ChoiceBox<String> residentsBox;

    @FXML
    private ChoiceBox<String> homeTypeBox;

    @FXML
    private ChoiceBox<String> goalBox;

    @FXML
    private ChoiceBox<String> displayBox;

    @FXML
    public void initialize() {
        navbarController.setActivePage("instellingen");

        maxNotificationsBox.getItems().addAll("1 per dag", "2 per dag", "5 per dag", "Onbeperkt");
        maxNotificationsBox.setValue("2 per dag");

        residentsBox.getItems().addAll("1", "2", "3", "4", "5+");
        residentsBox.setValue("2");

        homeTypeBox.getItems().addAll("Appartement", "Tussenwoning", "Hoekwoning", "Vrijstaand");
        homeTypeBox.setValue("Appartement");

        goalBox.getItems().addAll("5%", "10%", "15%", "20%");
        goalBox.setValue("10%");

        displayBox.getItems().addAll("In euro's", "In kWh");
        displayBox.setValue("In euro's");
    }

    @FXML
    private void onSave() {
        System.out.println("Wijzigingen opgeslagen (nog niet echt)");
    }
}