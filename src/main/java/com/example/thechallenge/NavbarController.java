package com.example.thechallenge;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;

import java.io.IOException;

public class NavbarController {

    @FXML
    private Button usageButton;

    @FXML
    private Button neighborhoodButton;

    @FXML
    private Button notificationsButton;

    @FXML
    private Button settingsButton;

    public void setActivePage(String page) {

        usageButton.getStyleClass().setAll("nav-button");
        neighborhoodButton.getStyleClass().setAll("nav-button");
        notificationsButton.getStyleClass().setAll("nav-button");
        settingsButton.getStyleClass().setAll("nav-button");

        switch (page) {
            case "verbruik" ->
                    usageButton.getStyleClass().setAll("nav-button-active");

            case "buurt" ->
                    neighborhoodButton.getStyleClass().setAll("nav-button-active");

            case "meldingen" ->
                    notificationsButton.getStyleClass().setAll("nav-button-active");

            case "instellingen" ->
                    settingsButton.getStyleClass().setAll("nav-button-active");
        }
    }

    @FXML
    private void openDashboard(ActionEvent event) throws IOException {
        switchPage(event, "dashboard-view.fxml");
    }

    @FXML
    private void openSettings(ActionEvent event) throws IOException {
        switchPage(event, "Setting_folder/settings.fxml");
    }

    private void switchPage(ActionEvent event, String fxmlFile) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxmlFile));
        Parent newPage = loader.load();
        Node clickedButton = (Node) event.getSource();
        clickedButton.getScene().setRoot(newPage);
    }
}